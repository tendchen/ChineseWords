package com.tendchen.chinesewords.data.repository

import android.content.Context
import android.content.SharedPreferences
import androidx.core.content.edit
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

data class UsageStatsSnapshot(
    val todayDate: String = currentDateKey(),
    val webToday: Int = 0,
    val webTotal: Int = 0,
    val mobileToday: Int = 0,
    val mobileTotal: Int = 0,
    val syncServerUrl: String = UsageStatsRepository.DEFAULT_SYNC_URL,
    val isSyncedWithServer: Boolean = false
) {
    val combinedToday: Int get() = webToday + mobileToday
    val combinedTotal: Int get() = webTotal + mobileTotal
}

private fun currentDateKey(): String =
    SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Date())

class UsageStatsRepository(context: Context) {

    private val prefs: SharedPreferences =
        context.applicationContext.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    private val _stats = MutableStateFlow(loadLocal())
    val stats: StateFlow<UsageStatsSnapshot> = _stats.asStateFlow()

    suspend fun recordMobileLaunch() {
        val today = currentDateKey()
        val current = normalizeDate(_stats.value, today)
        val localUpdated = current.copy(
            todayDate = today,
            mobileToday = current.mobileToday + 1,
            mobileTotal = current.mobileTotal + 1
        )
        saveAndEmit(localUpdated)

        // Try syncing this mobile visit to the shared server (LAN or Cloud)
        val remote = fetchRemoteStats(
            baseUrl = localUpdated.syncServerUrl,
            method = "POST",
            path = "/api/stats/hit?platform=mobile"
        )
        if (remote != null) {
            mergeAndSaveRemote(remote, localUpdated)
        }
    }

    suspend fun refreshFromServer(): Boolean {
        val current = normalizeDate(_stats.value, currentDateKey())
        saveAndEmit(current)
        val remote = fetchRemoteStats(
            baseUrl = current.syncServerUrl,
            method = "GET",
            path = "/api/stats"
        )
        return if (remote != null) {
            mergeAndSaveRemote(remote, current)
            true
        } else {
            saveAndEmit(current.copy(isSyncedWithServer = false))
            false
        }
    }

    fun updateSyncServerUrl(newUrl: String) {
        val cleaned = newUrl.trim().trimEnd('/')
        if (cleaned.isEmpty()) return
        val updated = _stats.value.copy(syncServerUrl = cleaned, isSyncedWithServer = false)
        saveAndEmit(updated)
    }

    private fun mergeAndSaveRemote(remote: JSONObject, fallback: UsageStatsSnapshot) {
        val today = currentDateKey()
        val remoteDate = remote.optString("todayDate", today)
        val sameDay = remoteDate == today

        val merged = fallback.copy(
            todayDate = today,
            webToday = if (sameDay) remote.optInt("webToday", fallback.webToday) else 0,
            webTotal = remote.optInt("webTotal", fallback.webTotal),
            mobileToday = if (sameDay) remote.optInt("mobileToday", fallback.mobileToday) else 0,
            mobileTotal = remote.optInt("mobileTotal", fallback.mobileTotal),
            isSyncedWithServer = true
        )
        saveAndEmit(merged)
    }

    private suspend fun fetchRemoteStats(
        baseUrl: String,
        method: String,
        path: String
    ): JSONObject? = withContext(Dispatchers.IO) {
        val cleaned = baseUrl.trim().trimEnd('/')
        if (cleaned.isEmpty()) return@withContext null
        var conn: HttpURLConnection? = null
        try {
            val url = URL("$cleaned$path")
            conn = (url.openConnection() as HttpURLConnection).apply {
                requestMethod = method
                connectTimeout = 5000
                readTimeout = 5000
                setRequestProperty("Accept", "application/json")
                if (method == "POST") {
                    doOutput = true
                    outputStream.use { it.write(ByteArray(0)) }
                }
            }
            if (conn.responseCode in 200..299) {
                val body = conn.inputStream.bufferedReader().use { it.readText() }
                JSONObject(body)
            } else {
                null
            }
        } catch (_: Exception) {
            null
        } finally {
            conn?.disconnect()
        }
    }

    private fun normalizeDate(snapshot: UsageStatsSnapshot, today: String): UsageStatsSnapshot {
        return if (snapshot.todayDate == today) {
            snapshot
        } else {
            snapshot.copy(
                todayDate = today,
                webToday = 0,
                mobileToday = 0
            )
        }
    }

    private fun loadLocal(): UsageStatsSnapshot {
        val today = currentDateKey()
        val savedDate = prefs.getString(KEY_DATE, today) ?: today
        val sameDay = savedDate == today
        val savedUrl = prefs.getString(KEY_SYNC_URL, null)?.trim().orEmpty()
        val resolvedUrl = if (
            savedUrl.isBlank() ||
            savedUrl.startsWith("http://192.168.") ||
            savedUrl.startsWith("http://127.") ||
            savedUrl.startsWith("http://10.")
        ) {
            DEFAULT_SYNC_URL
        } else {
            savedUrl
        }
        return UsageStatsSnapshot(
            todayDate = today,
            webToday = if (sameDay) prefs.getInt(KEY_WEB_TODAY, 0) else 0,
            webTotal = prefs.getInt(KEY_WEB_TOTAL, 0),
            mobileToday = if (sameDay) prefs.getInt(KEY_MOBILE_TODAY, 0) else 0,
            mobileTotal = prefs.getInt(KEY_MOBILE_TOTAL, 0),
            syncServerUrl = resolvedUrl,
            isSyncedWithServer = false
        )
    }

    private fun saveAndEmit(s: UsageStatsSnapshot) {
        _stats.value = s
        prefs.edit {
            putString(KEY_DATE, s.todayDate)
            putInt(KEY_WEB_TODAY, s.webToday)
            putInt(KEY_WEB_TOTAL, s.webTotal)
            putInt(KEY_MOBILE_TODAY, s.mobileToday)
            putInt(KEY_MOBILE_TOTAL, s.mobileTotal)
            putString(KEY_SYNC_URL, s.syncServerUrl)
        }
    }

    companion object {
        // Cloudflare Workers 雲端跨平台計數 API
        const val DEFAULT_SYNC_URL = "https://chinesewords.tend-chen.workers.dev"
        private const val PREFS_NAME = "chinese_words_usage_stats_v1"
        private const val KEY_DATE = "today_date"
        private const val KEY_WEB_TODAY = "web_today"
        private const val KEY_WEB_TOTAL = "web_total"
        private const val KEY_MOBILE_TODAY = "mobile_today"
        private const val KEY_MOBILE_TOTAL = "mobile_total"
        private const val KEY_SYNC_URL = "sync_url"
    }
}

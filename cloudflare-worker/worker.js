/**
 * 國字小達人（ChineseWords）跨平台使用次數統計 API（Cloudflare Workers + KV）
 *
 * 支援端點：
 *   GET  /api/stats                    -> 取得當天與累積統計（網頁版 / 手機版 / 合計）
 *   POST /api/stats/hit?platform=web   -> 網頁版（iPhone / 瀏覽器）開啟次數 +1
 *   POST /api/stats/hit?platform=mobile -> 手機版（Android App）開啟次數 +1
 *
 * Cloudflare Dashboard 設定提醒：
 *   1. 建立一個 KV Namespace（例如取名 CHINESE_WORDS_STATS）
 *   2. 在 Worker 的「Settings → Bindings」新增 KV Namespace 繫結：
 *      Variable name 必須填寫：STATS_KV
 */

const STATS_KEY = "usage_stats_v1";

function getTaiwanToday() {
  // 以台灣時間（UTC+8）作為「當天」換日基準
  const now = new Date(Date.now() + 8 * 60 * 60 * 1000);
  return now.toISOString().slice(0, 10);
}

function corsHeaders() {
  return {
    "Access-Control-Allow-Origin": "*",
    "Access-Control-Allow-Methods": "GET, POST, OPTIONS",
    "Access-Control-Allow-Headers": "Content-Type, Accept",
    "Cache-Control": "no-store"
  };
}

function jsonResponse(data, status = 200) {
  return new Response(JSON.stringify(data, null, 2), {
    status,
    headers: {
      "Content-Type": "application/json; charset=utf-8",
      ...corsHeaders()
    }
  });
}

function normalizeStats(raw, today) {
  const base = raw && typeof raw === "object" ? raw : {};
  const sameDay = base.todayDate === today;
  const webToday = sameDay ? Number(base.webToday || 0) : 0;
  const mobileToday = sameDay ? Number(base.mobileToday || 0) : 0;
  const webTotal = Number(base.webTotal || 0);
  const mobileTotal = Number(base.mobileTotal || 0);
  return {
    todayDate: today,
    webToday,
    webTotal,
    mobileToday,
    mobileTotal,
    combinedToday: webToday + mobileToday,
    combinedTotal: webTotal + mobileTotal
  };
}

export default {
  async fetch(request, env) {
    if (request.method === "OPTIONS") {
      return new Response(null, { status: 204, headers: corsHeaders() });
    }

    if (!env.STATS_KV) {
      return jsonResponse(
        {
          error: "尚未綁定 KV Namespace！請在 Cloudflare Worker Settings → Bindings 新增名稱為 STATS_KV 的 KV 繫結。"
        },
        500
      );
    }

    const url = new URL(request.url);
    const path = url.pathname.replace(/\/+$/, "") || "/";
    const today = getTaiwanToday();

    if (path === "/" || path === "/api/stats") {
      const saved = await env.STATS_KV.get(STATS_KEY, { type: "json" });
      const stats = normalizeStats(saved, today);
      if (saved && saved.todayDate !== today) {
        await env.STATS_KV.put(STATS_KEY, JSON.stringify(stats));
      }
      return jsonResponse(stats, 200);
    }

    if (path === "/api/stats/hit" && (request.method === "POST" || request.method === "GET")) {
      const platform = (url.searchParams.get("platform") || "").toLowerCase();
      const saved = await env.STATS_KV.get(STATS_KEY, { type: "json" });
      const stats = normalizeStats(saved, today);

      if (platform === "web") {
        stats.webToday += 1;
        stats.webTotal += 1;
      } else if (platform === "mobile") {
        stats.mobileToday += 1;
        stats.mobileTotal += 1;
      } else {
        return jsonResponse({ error: "platform 參數須為 web 或 mobile" }, 400);
      }

      stats.combinedToday = stats.webToday + stats.mobileToday;
      stats.combinedTotal = stats.webTotal + stats.mobileTotal;

      await env.STATS_KV.put(STATS_KEY, JSON.stringify(stats));
      return jsonResponse(stats, 200);
    }

    return jsonResponse({ error: "Not Found" }, 404);
  }
};

package com.mangacopy.app.data

/**
 * 全域設定 — 1:1 移植自桌面版 cm/config.py。
 * 所有數值同桌面版一致，確保站點行為（WAF、lazy-load、限速）嘅應對策略完全相同。
 */
object AppConfig {
    /** App 版本 — title bar「KIECOMIC vX.Y.Z」顯示用；改版本時同 build.gradle.kts 一起改。 */
    const val VERSION_NAME = "0.3.10"
    const val BASE_URL = "https://www.mangacopy.com"

    /**
     * 域名組別（v0.3.10「連線來源」，用戶：「在中國用不到，核實一下是否有國內和國外源」）。
     * 2026-12-12 核實結論：站點家族確有**兩套基建**——
     *  ・海外組（Cloudflare，104.21.x/172.67.x）：.fun / copy4000.com / manga2026.online /
     *    manga2026.xyz / mangacopy.com — 海外視角全部活（有列表 marker；姊妹域名由 .fun 首頁外鏈洩露）
     *  ・大陸組（非 Cloudflare）：copymanga.site（162.4.84.239，中國面向基建）—
     *    2026-11-17 大陸實測唯一活
     * AliDNS DoH＋大陸 ECS 實測：全部域名喺大陸視角 DNS 正常解析（冇污染）—
     * 大陸問題喺**連接層**（Cloudflare 喺大陸唔穩），所以要畀用戶手動揀組別。
     * 運行時 CopyMangaSource.probeBases() 按 candidatesFor(srcMode) 順序逐個探測，
     * 揀第一個返回有效列表頁嘅；探測失敗自動 fallback 另一組。
     */
    val DOMAINS_OVERSEAS = listOf(
        "https://www.copymanga.fun",
        "https://www.copy4000.com",
        "https://www.manga2026.online",
        "https://www.manga2026.xyz",
        "https://www.mangacopy.com",
    )
    val DOMAINS_CN = listOf(
        "https://www.copymanga.site",
        "https://www.mangacopy.com",
    )
    /** 全集＝auto 模式默認順序：大陸組排前（.site 海外探測會快速失敗，海外用戶只多等一兩秒；
     *  相反 Cloudflare 全組喺大陸可能每個食 6 秒超時）＋海外組其餘 fallback。
     *  .io 已移除（2026-12-12 實測 NXDOMAIN）。 */
    val DOMAIN_CANDIDATES = DOMAINS_CN + (DOMAINS_OVERSEAS - DOMAINS_CN.toSet())

    // 同桌面版共用同一個瀏覽器 UA：站點 WAF 認呢個 UA（Playwright 都係用佢）
    const val USER_AGENT =
        "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0 Safari/537.36"

    // --- 列表爬取（純 HTTP，無 WAF）---
    const val LIST_LIMIT = 50
    const val LIST_ORDERING = "-popular"
    const val LIST_DELAY_MS = 2_000L

    /**
     * CopyManga 站點題材分類（用戶 2026-11-18：「加一個題材分類，COPYMANGA 本來就有」）。
     * 2026-11-18 PC 實測：清單由 /comics 頁導航欄抽出（`?theme=<slug>` 服務端過濾有效，
     * 實測 theme=maoxian → total 7014）；站上限 return 50 條/頁，同 LIST_LIMIT 一致。
     */
    val TOPICS: List<Pair<String, String>> = listOf(
        "aiqing" to "愛情", "huanlexiang" to "歡樂向", "maoxian" to "冒險", "qihuan" to "奇幻",
        "baihe" to "百合", "xiaoyuan" to "校園", "kehuan" to "科幻", "dongfang" to "東方",
        "danmei" to "耽美", "gedou" to "格鬥", "teenslove" to "TL", "shenghuo" to "生活",
        "qingxiaoshuo" to "輕小說", "qita" to "其他", "xuanyi" to "懸疑", "mengxi" to "萌系",
        "shengui" to "神鬼", "zhichang" to "職場", "zhiyu" to "治癒", "jiecao" to "節操",
        "sige" to "四格", "gaoxiao" to "搞笑", "changtiao" to "長條", "jingji" to "競技",
        "mohuan" to "魔幻", "jianniang" to "艦娘", "weiniang" to "偽娘", "rexue" to "熱血",
        "jingsong" to "驚悚", "meishi" to "美食", "xingzhuanhuan" to "性轉換", "lizhi" to "勵志",
        "hougong" to "後宮", "yinyuewudao" to "音樂舞蹈", "zhentan" to "偵探", "aa" to "AA",
        "yishijie" to "異世界", "lishi" to "歷史", "chuanyue" to "穿越", "jizhan" to "機戰",
        "zhanzheng" to "戰爭", "dushi" to "都市", "chongsheng" to "重生", "kongbu" to "恐怖",
        "shengcun" to "生存", "wuxia" to "武俠", "zhaixi" to "宅系", "zhuansheng" to "轉生",
        "fate" to "FATE", "xianxia" to "仙俠", "love" to "LoveLive",
        "comiket95" to "C95", "comiket96" to "C96", "comiket97" to "C97", "comiket99" to "C99",
        "comiket100" to "C100", "comiket101" to "C101", "comiket102" to "C102",
        "comiket103" to "C103", "comiket104" to "C104", "comiket105" to "C105",
        "comiket106" to "C106", "comiket107" to "C107", "comiket108" to "C108",
        "zazhifuzengxiezhenji" to "雜誌附贈寫真集",
    )

    // --- WebView 渲染 ---
    const val NAV_TIMEOUT_MS = 60_000L
    const val RENDER_SETTLE_MS = 3_000L
    const val CHAPTER_SCROLL_DELAY_MS = 400L
    const val CHAPTER_RENDER_DELAY_MS = 1_500L

    // --- 圖片下載（圖片域名無 WAF）---
    const val IMAGE_SIZE_SUFFIX = ".c1500x.webp"
    const val DOWNLOAD_RETRIES = 3
    const val IMAGE_FETCH_DELAY_MS = 200L

    // 站點 status int -> 標籤（同桌面版實測一致：0=連載中 1=已完結 2=短篇）
    val STATUS_LABELS = mapOf(0 to "連載中", 1 to "已完結", 2 to "短篇")
    const val STATUS_UNKNOWN = "未分類"

    fun statusLabel(status: Int?): String? = STATUS_LABELS[status]
}

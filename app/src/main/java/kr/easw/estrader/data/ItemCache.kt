package kr.easw.estrader.data

class ItemCache(private val items: MutableMap<String, ItemData> = mutableMapOf()) {


    private val testItem = ItemData(
        "https://media.tenor.com/CHc0B6gKHqUAAAAi/deadserver.gif",
        "2023타경30459",
        "수원지방법원 여주지원\n경기도 양평군 서종면 노문리 474-71,외 11필지, 최저입찰가 : (24%) 310,280,000원",
        mapOf(
            "위치" to "경기도 양평군 서종면 노문리 474-71",
            "종류" to "빌라",
            "최저입찰가" to "310,280,000원 (3억 1천만원)",
            "사건 번호" to "2023타경30459",
            "관할 법원" to "수원지방법원 여주지원",
            "매각 기일" to "2023-10-26 10:00",
            "비고" to "퇴거하지 않은 세입자가 남아있으며, 낙찰시 관련 조율이 필요함.",
        )
    )

    init {
        for (x in 0..10) {
            items["test${x}"] = testItem
        }
    }

    fun getItemKeys() = items.keys

    fun getItem(key: String) = items[key]
}
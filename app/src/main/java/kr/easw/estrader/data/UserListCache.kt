package kr.easw.estrader.data

class UserListCache(private val userlist: MutableMap<String, UserListData> = mutableMapOf()) {

    private val testList = UserListData(
        "https://media.tenor.com/CHc0B6gKHqUAAAAi/deadserver.gif",
        "2023타경30459",
        "입찰한공인중개사 \n 제시수수료 : (24%) 310,280,000원",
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
            userlist["test${x}"] = testList
        }
    }

    fun getUserListKeys() = userlist.keys

    fun getUserList(key: String) = userlist[key]
}

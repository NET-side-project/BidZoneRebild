package kr.easw.bidzone.data

data class ItemData(
    val imageUrl: String,
    val itemTitle: String,
    val description: String,
    val metadata: Map<String, String>
)

data class ItemSearchData(
    val caseNumber: String = "",
    val caseHandler: String = "",
    val auctionDate: String = "",
    val minimumPrice: String = "",
    val appraisalValue: String = "",
    val propertyType: String = "",
    val propertyNote: String = "",
    val images: List<String> = emptyList()
)
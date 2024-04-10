package kr.easw.estrader.data

data class ItemData(
    val imageUrl: String,
    val itemTitle: String,
    val description: String,
    val metadata: Map<String, String>
)
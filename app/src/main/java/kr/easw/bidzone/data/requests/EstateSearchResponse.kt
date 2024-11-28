package kr.easw.bidzone.data.requests

import kotlinx.serialization.Serializable

@Serializable
data class EstateSearchResponse(val isSuccess: Boolean) : Response
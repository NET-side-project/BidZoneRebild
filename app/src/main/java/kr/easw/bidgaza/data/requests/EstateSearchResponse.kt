package kr.easw.bidgaza.data.requests

import kotlinx.serialization.Serializable

@Serializable
data class EstateSearchResponse(val isSuccess: Boolean) : Response
package kr.easw.bidzone.data.requests

import kotlinx.serialization.Serializable

@Serializable
class EstateSearchRequest(val estate: EstateDetail) : Request<EstateSearchResponse>
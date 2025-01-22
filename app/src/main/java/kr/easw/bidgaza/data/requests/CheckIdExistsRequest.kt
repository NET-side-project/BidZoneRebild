package kr.easw.bidgaza.data.requests

import kotlinx.serialization.Serializable

@Serializable
class CheckIdExistsRequest(val userId: String) : Request<GenericStatusResponse>
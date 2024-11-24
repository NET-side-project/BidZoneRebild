package kr.easw.bidzone.data.requests

import kotlinx.serialization.Serializable

@Serializable
class CheckIdExistsRequest(val userId: String) : Request<GenericStatusResponse>
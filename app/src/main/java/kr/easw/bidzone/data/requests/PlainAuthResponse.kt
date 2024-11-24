package kr.easw.bidzone.data.requests

import kotlinx.serialization.Serializable

@Serializable
class PlainAuthResponse(
    val token: String,
    val refreshToken: String,
    val isRealtor: Boolean
) : SuccessfulResponse
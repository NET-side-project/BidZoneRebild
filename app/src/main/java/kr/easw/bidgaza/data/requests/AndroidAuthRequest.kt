package kr.easw.bidgaza.data.requests

import kotlinx.serialization.Serializable
import kr.easw.estrader.common.annotations.Hashed

@Serializable
data class AndroidAuthRequest(
    @Hashed
    val userId: String,
    @Hashed
    val password: String,

    val deviceId: String,

    val fcmToken: String
) : Request<PlainAuthResponse>
package kr.easw.bidzone.util

import io.ktor.http.HttpStatusCode
import kr.easw.bidzone.data.enumeration.NetworkCommunicationState

fun HttpStatusCode.wrapHttpStatus() = when (this) {
    HttpStatusCode.ServiceUnavailable -> NetworkCommunicationState.NETWORK_FAILURE
    HttpStatusCode.Unauthorized -> NetworkCommunicationState.AUTHORIZATION_FAILED
    HttpStatusCode.BadRequest, HttpStatusCode.Forbidden -> NetworkCommunicationState.BAD_REQUEST
    else -> NetworkCommunicationState.UNKNOWN_ERROR
}
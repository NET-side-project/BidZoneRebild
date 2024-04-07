package kr.easw.estrader.util

import io.ktor.http.HttpStatusCode
import kr.easw.estrader.data.enumeration.NetworkCommunicationState

fun HttpStatusCode.wrapHttpStatus() = when (this) {
    HttpStatusCode.ServiceUnavailable -> NetworkCommunicationState.NETWORK_FAILURE
    HttpStatusCode.Unauthorized -> NetworkCommunicationState.AUTHORIZATION_FAILED
    HttpStatusCode.BadRequest, HttpStatusCode.Forbidden -> NetworkCommunicationState.BAD_REQUEST
    else -> NetworkCommunicationState.UNKNOWN_ERROR
}
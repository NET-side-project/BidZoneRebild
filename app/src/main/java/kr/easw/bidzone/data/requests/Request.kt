package kr.easw.bidzone.data.requests

import kotlinx.serialization.Serializable

@Serializable
sealed interface Request<T : Response> {
    fun validate(response: T): T {
        return response
    }
}
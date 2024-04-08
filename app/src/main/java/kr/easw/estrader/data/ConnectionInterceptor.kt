package kr.easw.estrader.data

import arrow.core.Either
import io.ktor.http.HttpStatusCode

interface ConnectionInterceptor {
    fun intercept(header: MutableMap<String, String>, body: Any): Map<String, String>

    fun handleFailure(code: HttpStatusCode,  retryRequester: suspend () -> Either<HttpStatusCode, Any>) : Either<HttpStatusCode, Any>
}
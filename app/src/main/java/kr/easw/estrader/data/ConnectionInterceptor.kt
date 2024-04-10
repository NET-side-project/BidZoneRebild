package kr.easw.estrader.data

import android.content.Context
import arrow.core.Either
import io.ktor.http.HttpStatusCode

interface ConnectionInterceptor {
    suspend fun intercept(context: Context, body: Any, header: MutableMap<String, String>)

    suspend fun handleFailure(
        code: HttpStatusCode,
        retryRequester: suspend () -> Either<HttpStatusCode, Any>
    ): Either<HttpStatusCode, Any>
}
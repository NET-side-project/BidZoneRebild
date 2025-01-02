package kr.easw.bidzone.data

import android.content.Context
import arrow.core.Either
import arrow.core.left
import arrow.core.right
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.engine.cio.CIO
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.headers
import io.ktor.client.request.request
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.HttpMethod
import io.ktor.http.HttpStatusCode
import io.ktor.http.contentType
import io.ktor.http.isSuccess
import io.ktor.serialization.kotlinx.json.json
import io.sentry.Sentry
import kotlinx.serialization.json.Json
import kr.easw.bidzone.data.requests.Request
import kr.easw.bidzone.data.requests.Response

class Requester(
    val baseUrl: String, val client: HttpClient = HttpClient(CIO) {
        install(ContentNegotiation) {
            json(Json {
                ignoreUnknownKeys = true
            })
        }
    }
) {

    // TODO - Fix not work after handling failure once
    suspend inline fun <reified T : Response> request(
        context: Context,
        target: HttpMethod,
        path: String,
        body: Request<T>,
        interceptor: ConnectionInterceptor? = null,
        headers: Map<String, String> = emptyMap()
    ): Either<HttpStatusCode, T> {
        val realHeader = headers.toMutableMap()
        interceptor?.intercept(context, body, realHeader)
        val result = _requestInternal(target, path, body, realHeader).map { it as T }
        if (result.isLeft() && interceptor != null) {
            interceptor.intercept(context, body, realHeader)
            return interceptor.handleFailure(result.leftOrNull()!!) {
                _requestInternal(
                    target,
                    path,
                    body,
                    realHeader
                )
            }.map { it as T }
        }
        return result
    }

    suspend inline fun <reified T : Response> _requestInternal(
        target: HttpMethod,
        path: String,
        body: Request<T>,
        headers: Map<String, String> = emptyMap()
    ): Either<HttpStatusCode, Any> {
        return runCatching {
            client.request(mixUrl(baseUrl, path)) {
                method = target
                contentType(ContentType.Application.Json)
                headers {
                    headers.forEach { (key, value) ->
                        append(key, value)
                    }
                }
                setBody(body)
            }.let {
                if (!it.status.isSuccess()) {
                    it.status.left()
                } else {
                    (it.body() as T).right()
                }
            }
        }.getOrElse {
            Sentry.captureException(it)
            it.printStackTrace()
            HttpStatusCode.ServiceUnavailable.left()
        }
    }

    fun mixUrl(prefix: String, suffix: String): String {
        if (prefix.endsWith("/") && suffix.startsWith("/")) {
            return prefix + suffix.substring(1)
        }
        return prefix + suffix
    }
}
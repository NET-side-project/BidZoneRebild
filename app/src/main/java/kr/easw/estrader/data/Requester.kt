package kr.easw.estrader.data

import arrow.core.Either
import arrow.core.left
import arrow.core.right
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.engine.cio.CIO
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.get
import io.ktor.client.request.headers
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.HttpMethod
import io.ktor.http.HttpStatusCode
import io.ktor.http.contentType
import io.ktor.http.isSuccess
import io.ktor.serialization.kotlinx.json.json
import kr.easw.estrader.common.requests.Request
import kr.easw.estrader.common.requests.Response

class Requester(
    val baseUrl: String, val client: HttpClient = HttpClient(CIO) {
        install(ContentNegotiation) { json() }
    }
) {

    suspend fun <T : Response> request(
        target: HttpMethod,
        path: String,
        body: Request<T>,
        headers: Map<String, String> = emptyMap(),
        interceptor: ConnectionInterceptor? = null
    ): Either<HttpStatusCode, Any> {
        val lastHeader = headers.toMutableMap()
        return runCatching {
            interceptor?.intercept(lastHeader, body)
            client.get(mixUrl(baseUrl, path)) {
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
                    interceptor?.handleFailure(it.status) {
                        request(target, path, body, headers, interceptor)
                    } ?: it.status.left()
                } else {
                    (it.body() as Any).right()
                }
            }
        }.getOrElse { HttpStatusCode.ServiceUnavailable.left() }
    }

    suspend inline fun <reified T : Response> castRequest(
        target: HttpMethod,
        path: String,
        body: Request<T>,
        interceptor: ConnectionInterceptor? = null,
        headers: Map<String, String> = emptyMap()
    ): Either<HttpStatusCode, T> {
        return request(target, path, body, headers, interceptor).map { it as T }
    }


    fun mixUrl(prefix: String, suffix: String): String {
        if (prefix.endsWith("/") && suffix.startsWith("/")) {
            return prefix + suffix.substring(1)
        }
        return prefix + suffix
    }
}
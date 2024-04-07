package kr.easw.estrader.data

import arrow.core.Either
import arrow.core.left
import arrow.core.right
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.engine.cio.CIO
import io.ktor.client.plugins.contentnegotiation.ContentNegotiation
import io.ktor.client.request.delete
import io.ktor.client.request.get
import io.ktor.client.request.headers
import io.ktor.client.request.patch
import io.ktor.client.request.post
import io.ktor.client.request.put
import io.ktor.client.request.setBody
import io.ktor.http.ContentType
import io.ktor.http.HttpStatusCode
import io.ktor.http.contentType
import io.ktor.http.isSuccess
import io.ktor.serialization.kotlinx.json.json
import kr.easw.estrader.common.requests.Request
import kr.easw.estrader.common.requests.Response

class Requester(val baseUrl: String, val client: HttpClient = HttpClient(CIO){
    install(ContentNegotiation) { json() }
}) {

    suspend inline fun <reified T : Response> get(
        path: String, body: Request<T>, headers: Map<String, String> = emptyMap()
    ): Either<HttpStatusCode, T> {
        return runCatching {
            client.get(mixUrl(baseUrl, path)) {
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
        }.getOrElse { HttpStatusCode.ServiceUnavailable.left() }
    }

    suspend inline fun <reified T : Response> post(
        path: String, body: Request<T>, headers: Map<String, String> = emptyMap()
    ): Either<HttpStatusCode, T> {
        return runCatching {
            client.post(mixUrl(baseUrl, path)) {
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
        }.getOrElse { HttpStatusCode.ServiceUnavailable.left() }
    }


    suspend inline fun <reified T : Response> delete(
        path: String, body: Request<T>, headers: Map<String, String> = emptyMap()
    ): Either<HttpStatusCode, T> {
        return runCatching {
            client.delete(mixUrl(baseUrl, path)) {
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
        }.getOrElse { HttpStatusCode.ServiceUnavailable.left() }
    }


    suspend inline fun <reified T : Response> put(
        path: String, body: Request<T>, headers: Map<String, String> = emptyMap()
    ): Either<HttpStatusCode, T> {
        return runCatching {
            client.put(mixUrl(baseUrl, path)) {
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
        }.getOrElse { HttpStatusCode.ServiceUnavailable.left() }
    }


    suspend inline fun <reified T : Response> patch(
        path: String, body: Request<T>, headers: Map<String, String> = emptyMap()
    ): Either<HttpStatusCode, T> {
        return runCatching {
            client.patch(mixUrl(baseUrl, path)) {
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
        }.getOrElse { HttpStatusCode.ServiceUnavailable.left() }
    }

    fun mixUrl(prefix: String, suffix: String) : String {
        if(prefix.endsWith("/") && suffix.startsWith("/")) {
            return prefix + suffix.substring(1)
        }
        return prefix + suffix
    }
}
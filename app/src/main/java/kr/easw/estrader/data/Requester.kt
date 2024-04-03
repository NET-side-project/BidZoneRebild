package kr.easw.estrader.data

import arrow.core.Either
import arrow.core.left
import arrow.core.right
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.engine.cio.CIO
import io.ktor.client.request.get
import io.ktor.client.request.headers
import io.ktor.client.request.post
import io.ktor.client.request.setBody
import io.ktor.client.statement.HttpResponse
import io.ktor.client.utils.EmptyContent.headers
import io.ktor.http.isSuccess
import kr.easw.estrader.common.Request
import kr.easw.estrader.common.Response

class Requester(val baseUrl: String, val client: HttpClient = HttpClient(CIO)) {

    suspend inline fun <reified T : Response> get(
        path: String, body: Request<T>, headers: Map<String, String> = emptyMap()
    ): Either<Int, T> {
        return client.get("$baseUrl/$path") {
            headers {
                headers.forEach { (key, value) ->
                    append(key, value)
                }
            }
            setBody(body)
        }.let {
            if (!it.status.isSuccess()) {
                it.status.value.left()
            } else {
                (it.body() as T).right()
            }
        }
    }

    suspend inline fun <reified T : Response> post(
        path: String, body: Request<T>, headers: Map<String, String> = emptyMap()
    ): Either<Int, T> {
        return client.post("$baseUrl/$path") {
            headers {
                headers.forEach { (key, value) ->
                    append(key, value)
                }
            }
            setBody(body)
        }.let {
            if (!it.status.isSuccess()) {
                it.status.value.left()
            } else {
                (it.body() as T).right()
            }
        }
    }
}
package kr.easw.estrader.data

import arrow.core.Either
import kr.easw.estrader.common.requests.CheckIdExistsRequest
import kr.easw.estrader.common.requests.GenericStatusResponse
import kr.easw.estrader.common.requests.GenericSuccessResponse
import kr.easw.estrader.common.requests.RegisterRequest

class Registrar(private val requester: Requester) {
    suspend fun register(registerRequest: RegisterRequest): Either<Int, GenericSuccessResponse> {
        return requester.post<GenericSuccessResponse>("/api/v1/auth/register", registerRequest)
    }

    suspend fun checkDuplication(id: String): Either<Int, Boolean> {
        return requester.get<GenericStatusResponse>("/api/v1/auth/exists", CheckIdExistsRequest(id))
            .map { it.result }
    }
}
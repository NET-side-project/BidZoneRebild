package kr.easw.estrader.data

import arrow.core.Either
import kr.easw.estrader.common.auth.RegisterRequest
import kr.easw.estrader.common.auth.RegisterResponse

class Registrar(private val requester: Requester) {
    suspend fun register(registerRequest: RegisterRequest): Either<Int, RegisterResponse> {
        return requester.post<RegisterResponse>("/api/v1/auth/register", registerRequest)
    }
}
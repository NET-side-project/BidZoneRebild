package kr.easw.estrader.data.requester

import android.content.Context
import arrow.core.left
import arrow.core.right
import io.ktor.http.HttpMethod
import kr.easw.estrader.common.requests.CompleteContractRequest
import kr.easw.estrader.common.requests.JoinRecruitmentRequest
import kr.easw.estrader.common.requests.MemberHeartbeatRequest
import kr.easw.estrader.common.requests.RecruitmentDataRequest
import kr.easw.estrader.common.requests.RecruitmentDataResponse
import kr.easw.estrader.data.Authenticator
import kr.easw.estrader.data.Requester
import kr.easw.estrader.util.ScopeTaskManager
import kr.easw.estrader.util.WrappedNetworkResult
import kr.easw.estrader.util.wrapHttpStatus


class BackendRequester(
    private val requester: Requester,
    private val authenticator: Authenticator,
    private val taskManager: ScopeTaskManager
) {
    val shared = SharedBackendRequester(requester, authenticator, taskManager)

    val client = ClientBackendRequester(requester, authenticator, taskManager)

    val realtor = RealtorBackendRequester(requester, authenticator, taskManager)

    val opened = OpenedBackendRequester(taskManager, requester)





}
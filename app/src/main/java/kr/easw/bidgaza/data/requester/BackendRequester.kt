package kr.easw.bidgaza.data.requester

import kr.easw.bidgaza.data.Authenticator
import kr.easw.bidgaza.data.Requester
import kr.easw.bidgaza.util.ScopeTaskManager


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
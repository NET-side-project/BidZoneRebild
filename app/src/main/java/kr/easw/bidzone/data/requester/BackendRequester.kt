package kr.easw.bidzone.data.requester

import kr.easw.bidzone.data.Authenticator
import kr.easw.bidzone.data.Requester
import kr.easw.bidzone.util.ScopeTaskManager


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
package kr.easw.bidzone.data.requests

import kotlinx.serialization.Serializable

@Serializable
class CompleteContractRequest(val recruitmentId: Long, val applicantId: Long) :
    Request<GenericStatusResponse>
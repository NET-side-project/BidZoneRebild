package kr.easw.bidgaza.data.requests

import kotlinx.serialization.Serializable

@Serializable
class CompleteContractRequest(val recruitmentId: Long, val applicantId: Long) :
    Request<GenericStatusResponse>
package kr.easw.bidzone.data.requests

import kotlinx.serialization.Serializable

@Serializable
class JoinRecruitmentRequest(val recruitmentId: Long, val offeringPrice: Long) :
    Request<GenericStatusResponse>
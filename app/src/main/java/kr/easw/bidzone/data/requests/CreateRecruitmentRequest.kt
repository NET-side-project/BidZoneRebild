package kr.easw.bidzone.data.requests

import kotlinx.serialization.Serializable

@Serializable
class CreateRecruitmentRequest(val itemId: Long, val offeringPrice: Long) :
    Request<CreateRecruitmentResponse>
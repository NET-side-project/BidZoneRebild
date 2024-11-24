package kr.easw.bidzone.data.requests

import kotlinx.serialization.Serializable

@Serializable
data class CreateRecruitmentResponse(
    val isSuccess: Boolean,
    val recruitmentId: Long
) : Response
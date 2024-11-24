package kr.easw.bidzone.data.requests

import kotlinx.serialization.Serializable

@Serializable
data class RecruitmentDataResponse(val detail: RecruitmentDetail) : Response

@Serializable
data class RecruitmentDetail(
    val recruitmentId: Long,
    val itemId: Long,
    val offeringPrice: Long,
    val member: List<RecruitmentMemberData>
)

@Serializable
data class RecruitmentMemberData(
    val applicantId: Long,
    val userId: String,
    val offeringPrice: Long,
    val photo: String
)
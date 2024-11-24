package kr.easw.bidzone.data.requests

import kotlinx.serialization.Serializable

@Serializable
data object MemberHeartbeatRequest : Request<GenericSuccessResponse>
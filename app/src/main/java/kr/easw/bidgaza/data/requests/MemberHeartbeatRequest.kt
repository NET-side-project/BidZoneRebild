package kr.easw.bidgaza.data.requests

import kotlinx.serialization.Serializable

@Serializable
data object MemberHeartbeatRequest : Request<GenericSuccessResponse>
package kr.easw.bidgaza.data.requests

import kotlinx.serialization.Serializable

@Serializable
class GenericStatusResponse(val result: Boolean) : SuccessfulResponse
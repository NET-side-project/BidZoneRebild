package kr.easw.bidgaza.data.requests

import kotlinx.serialization.Serializable

@Serializable
sealed interface Response

inline fun <reified T : Any> Response.expect(unit: (T) -> Unit): ExpectationChain {
    if (this is T) {
        unit(this)
    }
    return ExpectationChain(this)
}

class ExpectationChain(val data: Response) {
    inline fun <reified T : Any> expect(unit: (T) -> Unit): ExpectationChain {
        if (data is T) {
            unit(data)
        }
        return this
    }
}
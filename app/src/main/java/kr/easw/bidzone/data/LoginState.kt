package kr.easw.bidzone.data

import androidx.annotation.Keep

@Keep
data class LoginState(val token: String, val refreshToken: String, val isLoggedIn: Boolean)
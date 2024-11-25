package kr.easw.bidzone.data

data class LoginState(val token: String, val refreshToken: String, val isLoggedIn: Boolean)
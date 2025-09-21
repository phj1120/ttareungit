package com.ttareungit.mobile.data.model

import kotlinx.serialization.Serializable

@Serializable
data class User(
    val id: Long,
    val email: String,
    val nickname: String
)

@Serializable
data class UserRegisterRequest(
    val email: String,
    val password: String,
    val nickname: String
)

@Serializable
data class UserLoginRequest(
    val email: String,
    val password: String
)
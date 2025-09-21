package com.ttareungit.mobile.data.repository

import com.ttareungit.mobile.data.api.ApiClient
import com.ttareungit.mobile.data.model.User
import com.ttareungit.mobile.data.model.UserLoginRequest
import com.ttareungit.mobile.data.model.UserRegisterRequest

class UserRepository(
    private val apiClient: ApiClient
) {
    suspend fun register(email: String, password: String, nickname: String): Result<User> {
        return apiClient.register(
            UserRegisterRequest(
                email = email,
                password = password,
                nickname = nickname
            )
        )
    }

    suspend fun login(email: String, password: String): Result<User> {
        return apiClient.login(
            UserLoginRequest(
                email = email,
                password = password
            )
        )
    }
}
package com.ttareungit.server.service

import com.ttareungit.server.dto.UserLoginRequest
import com.ttareungit.server.dto.UserRegisterRequest
import com.ttareungit.server.dto.UserResponse
import com.ttareungit.server.entity.User
import com.ttareungit.server.repository.UserRepository
import org.springframework.security.crypto.password.PasswordEncoder
import org.springframework.stereotype.Service
import org.springframework.transaction.annotation.Transactional

@Service
@Transactional
class UserService(
    private val userRepository: UserRepository,
    private val passwordEncoder: PasswordEncoder
) {

    fun register(request: UserRegisterRequest): UserResponse {
        if (userRepository.existsByEmail(request.email)) {
            throw IllegalArgumentException("이미 존재하는 이메일입니다")
        }

        val user = User(
            email = request.email,
            password = passwordEncoder.encode(request.password),
            nickname = request.nickname
        )

        val savedUser = userRepository.save(user)
        return UserResponse(
            id = savedUser.id,
            email = savedUser.email,
            nickname = savedUser.nickname
        )
    }

    fun login(request: UserLoginRequest): UserResponse {
        val user = userRepository.findByEmail(request.email)
            .orElseThrow { IllegalArgumentException("존재하지 않는 사용자입니다") }

        if (!passwordEncoder.matches(request.password, user.password)) {
            throw IllegalArgumentException("비밀번호가 일치하지 않습니다")
        }

        return UserResponse(
            id = user.id,
            email = user.email,
            nickname = user.nickname
        )
    }

    @Transactional(readOnly = true)
    fun findById(id: Long): UserResponse {
        val user = userRepository.findById(id)
            .orElseThrow { IllegalArgumentException("존재하지 않는 사용자입니다") }

        return UserResponse(
            id = user.id,
            email = user.email,
            nickname = user.nickname
        )
    }
}
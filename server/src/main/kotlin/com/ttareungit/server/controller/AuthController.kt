package com.ttareungit.server.controller

import com.ttareungit.server.dto.UserLoginRequest
import com.ttareungit.server.dto.UserRegisterRequest
import com.ttareungit.server.dto.UserResponse
import com.ttareungit.server.service.UserService
import jakarta.validation.Valid
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/api/auth")
class AuthController(
    private val userService: UserService
) {

    @PostMapping("/register")
    fun register(@Valid @RequestBody request: UserRegisterRequest): ResponseEntity<UserResponse> {
        return try {
            val userResponse = userService.register(request)
            ResponseEntity.status(HttpStatus.CREATED).body(userResponse)
        } catch (e: IllegalArgumentException) {
            ResponseEntity.badRequest().build()
        }
    }

    @PostMapping("/login")
    fun login(@Valid @RequestBody request: UserLoginRequest): ResponseEntity<UserResponse> {
        return try {
            val userResponse = userService.login(request)
            ResponseEntity.ok(userResponse)
        } catch (e: IllegalArgumentException) {
            ResponseEntity.status(HttpStatus.UNAUTHORIZED).build()
        }
    }
}
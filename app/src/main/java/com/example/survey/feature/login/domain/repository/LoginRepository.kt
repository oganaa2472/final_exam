package com.example.survey.feature.login.domain.repository

import com.example.survey.feature.login.data.remote.dto.request.LoginRequestDto
import com.example.survey.feature.login.data.remote.dto.response.LoginResponseDto
import com.example.survey.feature.login.domain.model.User
import kotlinx.coroutines.flow.Flow

interface LoginRepository {
    suspend fun saveUser(user: User)
    fun getUser(): Flow<User?>
}

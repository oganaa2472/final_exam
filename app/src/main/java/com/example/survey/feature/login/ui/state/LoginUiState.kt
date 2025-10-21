package com.example.survey.feature.login.ui.state

import com.example.survey.feature.login.data.remote.dto.response.LoginResponseDto

data class LoginUiState(
    val isLoading: Boolean = false,
    val username: String = "",
    val password: String = "",
    val success: Boolean = false
)
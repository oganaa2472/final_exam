package com.example.survey.feature.login.data.repository


import com.example.survey.feature.login.data.local.PreferencesDataSource
import com.example.survey.feature.login.domain.model.User
import com.example.survey.feature.login.domain.repository.LoginRepository
import kotlinx.coroutines.flow.Flow

class LoginRepositoryImpl(
    private val preferencesDataSource: PreferencesDataSource
): LoginRepository {
    override suspend fun saveUser(user: User) = preferencesDataSource.saveUser(user)

    override fun getUser(): Flow<User?> = preferencesDataSource.getUser()

}
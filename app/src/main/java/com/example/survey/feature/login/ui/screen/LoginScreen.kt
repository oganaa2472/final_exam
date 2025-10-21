package com.example.survey.feature.login.ui.screen

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.survey.feature.login.data.local.PreferencesDataSource
import com.example.survey.feature.login.data.repository.LoginRepositoryImpl
import com.example.survey.feature.login.ui.viewmodel.LoginViewModel

@Composable
fun LoginScreen(
    modifier: Modifier = Modifier,
    onLoginSuccess: () -> Unit,
) {

    Scaffold {innerPadding->
        Column(
            modifier = modifier
                .padding(innerPadding)
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            val context = LocalContext.current
            val loginViewModel: LoginViewModel = viewModel {
                LoginViewModel(LoginRepositoryImpl(PreferencesDataSource(context)))
            }
            val loginUiState by loginViewModel.loginUIState.collectAsStateWithLifecycle()
            LaunchedEffect(loginUiState.success) {
                if (loginUiState.success) {
                    onLoginSuccess() // TODO: Trigger navigation to the home screen
                    // For now, we'll just clear the focus
//                    loginUiState.clearFocus()
                }
            }
            OutlinedTextField(
                value = loginUiState.username,
                onValueChange = { loginViewModel.updateUserName(it) },
                label = { Text("Username") },
            )
            OutlinedTextField(
                value = loginUiState.password,
                onValueChange = { loginViewModel.updatePassword(it) },
                label = { Text("Password") },
                visualTransformation = PasswordVisualTransformation()
            )
            TextButton(
                onClick = { loginViewModel.login() },
            ) {
                Text("Login")
            }
        }
    }
}

//@SuppressLint("ViewModelConstructorInComposable")
//@Preview(
//    showSystemUi = true
//)
//@Composable
//fun LoginScreenPreview() {
//    val context = LocalContext.current
//    val loginViewModel = LoginViewModel(LoginRepositoryImpl(PreferencesDataSource(context)))
//    LoginScreen(loginViewModel = loginViewModel)
//}
package com.example.foodshop.viewmodel

import androidx.lifecycle.ViewModel
import com.example.foodshop.data.AuthState
import com.example.foodshop.data.DataRepository
import com.example.foodshop.data.User
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class AuthViewModel : ViewModel() {
    private val _authState = MutableStateFlow(AuthState())
    val authState: StateFlow<AuthState> = _authState.asStateFlow()

    private val _email = MutableStateFlow("")
    val email: StateFlow<String> = _email.asStateFlow()

    private val _password = MutableStateFlow("")
    val password: StateFlow<String> = _password.asStateFlow()

    private val _name = MutableStateFlow("")
    val name: StateFlow<String> = _name.asStateFlow()

    private val _phoneNumber = MutableStateFlow("")
    val phoneNumber: StateFlow<String> = _phoneNumber.asStateFlow()

    private val _confirmPassword = MutableStateFlow("")
    val confirmPassword: StateFlow<String> = _confirmPassword.asStateFlow()

    init {
        // Check if user is already logged in
        val currentUser = DataRepository.getCurrentUser()
        if (currentUser != null) {
            _authState.value = AuthState(
                isAuthenticated = true,
                currentUser = currentUser
            )
        }
    }

    fun setEmail(email: String) {
        _email.value = email
        clearError()
    }

    fun setPassword(password: String) {
        _password.value = password
        clearError()
    }

    fun setName(name: String) {
        _name.value = name
        clearError()
    }

    fun setPhoneNumber(phoneNumber: String) {
        _phoneNumber.value = phoneNumber
        clearError()
    }

    fun setConfirmPassword(confirmPassword: String) {
        _confirmPassword.value = confirmPassword
        clearError()
    }

    fun login() {
        if (!validateLoginInput()) return

        _authState.value = _authState.value.copy(isLoading = true)

        val user = DataRepository.loginUser(_email.value, _password.value)

        if (user != null) {
            _authState.value = AuthState(
                isAuthenticated = true,
                currentUser = user,
                isLoading = false
            )
            clearInputs()
        } else {
            _authState.value = _authState.value.copy(
                isLoading = false,
                errorMessage = "Invalid email or password"
            )
        }
    }

    fun register() {
        if (!validateRegisterInput()) return

        _authState.value = _authState.value.copy(isLoading = true)

        val user = DataRepository.registerUser(
            name = _name.value,
            email = _email.value,
            password = _password.value,
            phoneNumber = _phoneNumber.value
        )

        if (user != null) {
            _authState.value = AuthState(
                isAuthenticated = true,
                currentUser = user,
                isLoading = false
            )
            clearInputs()
        } else {
            _authState.value = _authState.value.copy(
                isLoading = false,
                errorMessage = "Email already exists"
            )
        }
    }

    fun logout() {
        DataRepository.logoutUser()
        _authState.value = AuthState(
            isAuthenticated = false,
            currentUser = null
        )
        clearInputs()
    }

    private fun validateLoginInput(): Boolean {
        when {
            _email.value.isBlank() -> {
                _authState.value = _authState.value.copy(
                    errorMessage = "Please enter your email"
                )
                return false
            }
            !isValidEmail(_email.value) -> {
                _authState.value = _authState.value.copy(
                    errorMessage = "Please enter a valid email address"
                )
                return false
            }
            _password.value.isBlank() -> {
                _authState.value = _authState.value.copy(
                    errorMessage = "Please enter your password"
                )
                return false
            }
            _password.value.length < 6 -> {
                _authState.value = _authState.value.copy(
                    errorMessage = "Password must be at least 6 characters"
                )
                return false
            }
        }
        return true
    }

    private fun validateRegisterInput(): Boolean {
        when {
            _name.value.isBlank() -> {
                _authState.value = _authState.value.copy(
                    errorMessage = "Please enter your name"
                )
                return false
            }
            _email.value.isBlank() -> {
                _authState.value = _authState.value.copy(
                    errorMessage = "Please enter your email"
                )
                return false
            }
            !isValidEmail(_email.value) -> {
                _authState.value = _authState.value.copy(
                    errorMessage = "Please enter a valid email address"
                )
                return false
            }
            _phoneNumber.value.isBlank() -> {
                _authState.value = _authState.value.copy(
                    errorMessage = "Please enter your phone number"
                )
                return false
            }
            _password.value.isBlank() -> {
                _authState.value = _authState.value.copy(
                    errorMessage = "Please enter a password"
                )
                return false
            }
            _password.value.length < 6 -> {
                _authState.value = _authState.value.copy(
                    errorMessage = "Password must be at least 6 characters"
                )
                return false
            }
            _confirmPassword.value.isBlank() -> {
                _authState.value = _authState.value.copy(
                    errorMessage = "Please confirm your password"
                )
                return false
            }
            _password.value != _confirmPassword.value -> {
                _authState.value = _authState.value.copy(
                    errorMessage = "Passwords do not match"
                )
                return false
            }
        }
        return true
    }

    private fun isValidEmail(email: String): Boolean {
        return android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()
    }

    private fun clearInputs() {
        _email.value = ""
        _password.value = ""
        _name.value = ""
        _phoneNumber.value = ""
        _confirmPassword.value = ""
    }

    private fun clearError() {
        if (_authState.value.errorMessage != null) {
            _authState.value = _authState.value.copy(errorMessage = null)
        }
    }
}

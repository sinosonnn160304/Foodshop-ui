package com.example.foodshop.viewmodel

import androidx.lifecycle.ViewModel
import com.example.foodshop.data.DataRepository
import com.example.foodshop.data.Review
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

class ReviewViewModel : ViewModel() {
    private val _reviews = MutableStateFlow<List<Review>>(emptyList())
    val reviews: StateFlow<List<Review>> = _reviews.asStateFlow()

    private val _rating = MutableStateFlow(0)
    val rating: StateFlow<Int> = _rating.asStateFlow()

    private val _title = MutableStateFlow("")
    val title: StateFlow<String> = _title.asStateFlow()

    private val _comment = MutableStateFlow("")
    val comment: StateFlow<String> = _comment.asStateFlow()

    private val _isSubmitting = MutableStateFlow(false)
    val isSubmitting: StateFlow<Boolean> = _isSubmitting.asStateFlow()

    private val _submitSuccess = MutableStateFlow(false)
    val submitSuccess: StateFlow<Boolean> = _submitSuccess.asStateFlow()

    fun loadReviews(productId: Int) {
        _reviews.value = DataRepository.getReviews(productId)
    }

    fun setRating(rating: Int) {
        _rating.value = rating
    }

    fun setTitle(title: String) {
        _title.value = title
    }

    fun setComment(comment: String) {
        _comment.value = comment
    }

    fun submitReview(productId: Int, userName: String) {
        if (_rating.value == 0 || _title.value.isBlank() || _comment.value.isBlank()) {
            return
        }

        _isSubmitting.value = true

        val newReview = Review(
            id = System.currentTimeMillis().toString(),
            productId = productId,
            rating = _rating.value,
            title = _title.value,
            comment = _comment.value,
            userName = userName,
            date = getCurrentDate(),
            verified = true
        )

        DataRepository.addReview(newReview)
        _isSubmitting.value = false
        _submitSuccess.value = true

        resetForm()
    }

    private fun resetForm() {
        _rating.value = 0
        _title.value = ""
        _comment.value = ""
    }

    fun resetSubmitSuccess() {
        _submitSuccess.value = false
    }

    private fun getCurrentDate(): String {
        val calendar = java.util.Calendar.getInstance()
        val month = when (calendar.get(java.util.Calendar.MONTH)) {
            0 -> "Jan"
            1 -> "Feb"
            2 -> "Mar"
            3 -> "Apr"
            4 -> "May"
            5 -> "Jun"
            6 -> "Jul"
            7 -> "Aug"
            8 -> "Sep"
            9 -> "Oct"
            10 -> "Nov"
            else -> "Dec"
        }
        val day = calendar.get(java.util.Calendar.DAY_OF_MONTH)
        val year = calendar.get(java.util.Calendar.YEAR)
        return "$month $day, $year"
    }
}

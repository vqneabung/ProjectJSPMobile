package com.vqn.projectjspmobile.domain.state

import java.util.Objects

open class ResponseState<out T> {
    data object Loading : ResponseState<Nothing>()
    data class Error(val error : String) : ResponseState<Nothing>()
    data class Success<T>(val item: T) : ResponseState<T>()
}
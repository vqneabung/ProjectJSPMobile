package com.vqn.projectjspmobile.data.domain.response

data class BaseResponse<T>(
    val success: Boolean,
    val message: String? = "Something went wrong.",
    val data: T?
)

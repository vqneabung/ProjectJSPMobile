package com.vqn.projectjspmobile.utils.datastore.auth

import android.content.Context
import androidx.datastore.preferences.core.edit
import com.vqn.projectjspmobile.utils.DataStoreUtils

object AuthKeys {
    const val ACCESS_TOKEN = "access_token"
    const val REFRESH_TOKEN = "refresh_token"
}

class AuthStore(override val context: Context) : DataStoreUtils(context) {

    suspend fun saveToken(accessToken: String, refreshToken: String) {
       saveString(AuthKeys.ACCESS_TOKEN, accessToken)
       saveString(AuthKeys.REFRESH_TOKEN, refreshToken)
    }

}


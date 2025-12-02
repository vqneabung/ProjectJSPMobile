package com.vqn.projectjspmobile.utils

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.PreferenceDataStoreFactory
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import okio.Path.Companion.toPath

open class DataStoreUtils(open val context: Context) {

    val dataStoreFileName = "project_jsp_mobile_datastore"

    val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = dataStoreFileName)

    suspend fun saveString(
        key: String,
        value: String
    ) {
        context.dataStore.edit {
            it[stringPreferencesKey(key)] = value
        }
    }

    suspend fun getString(
        key: String
    ): String? {
        return context.dataStore.data.map {
            it[stringPreferencesKey(key)]
        }.first()
    }


}
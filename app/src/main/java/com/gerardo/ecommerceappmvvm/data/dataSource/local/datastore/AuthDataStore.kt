package com.gerardo.ecommerceappmvvm.data.dataSource.local.datastore

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import com.gerardo.ecommerceappmvvm.core.Config.AUTH_KEY
import com.gerardo.ecommerceappmvvm.domain.model.User
import com.google.gson.Gson
import javax.inject.Inject
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map

class AuthDataStore
@Inject
constructor(
    private val dataStore: DataStore<Preferences>,
    private val gson: Gson
) {
    companion object {
        val dataStoreKey = stringPreferencesKey(AUTH_KEY) // es el nombre con el que se va a guardar la preferencia
    }

    suspend fun saveUser(authResponse: User) {
        dataStore.edit { pref ->
            pref[dataStoreKey] = gson.toJson(authResponse) // lo convierte a json en un string y lo guarda en la preferencia
        }
    }

    suspend fun updateUser(user: User) {
        val authResponse = getData().first()
        val updatedAuthResponse =
            authResponse.copy(
                // user = authResponse.user?.let { currentUser ->
                // currentUser.copy(
                name = user.name,
                lastname = user.lastname,
                phone = user.phone,
                image = if (!authResponse.image.isNullOrEmpty()) user.image else authResponse.image
                // )
                // }
            )
        dataStore.edit { pref ->
            pref[dataStoreKey] = gson.toJson(updatedAuthResponse) // lo convierte a json en un string y lo guarda en la preferencia
        }
    }

    suspend fun delete() {
        dataStore.edit { pref ->
            pref.clear()
        }
    }

    fun getData(): Flow<User> {
        return dataStore.data.map { pref ->
            if (pref[dataStoreKey] != null) {
                gson.fromJson(pref[dataStoreKey], User::class.java) // lo convierte a objeto a User
            } else {
                User()
            }
        }
    }
}

package com.gerardo.ecommerceappmvvm.data.dataSource.local.datastore

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import com.gerardo.ecommerceappmvvm.core.Config.AUTH_KEY
import com.gerardo.ecommerceappmvvm.domain.model.AuthResponse
import com.gerardo.ecommerceappmvvm.domain.model.User
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map

class AuthDataStore constructor(private  val dataStore: DataStore<Preferences>) {

    companion object{
        val dataStoreKey = stringPreferencesKey(AUTH_KEY) // es el nombre con el que se va a guardar la preferencia
    }
    suspend fun saveUser(authResponse: AuthResponse){
        dataStore.edit { pref ->
            pref[dataStoreKey] = authResponse.toJson() // lo convierte a json en un string y lo guarda en la preferencia
        }
    }

    suspend fun updateUser(user: User){

        val authResponse = getData().first()
        val updatedAuthResponse = authResponse.copy(
            user = authResponse.user?.let { currentUser ->
                currentUser.copy(
                    name = user.name,
                    lastname = user.lastname,
                    phone = user.phone,
                    image = if (!currentUser.image.isNullOrEmpty()) user.image else currentUser.image
                )
            }

        )
        dataStore.edit { pref ->
            pref[dataStoreKey] = updatedAuthResponse.toJson() // lo convierte a json en un string y lo guarda en la preferencia
        }
    }

    suspend fun delete(){
        dataStore.edit { pref ->
            pref.remove(dataStoreKey)
        }
    }

    fun getData(): Flow<AuthResponse> {
        return dataStore.data.map { pref ->
            if(pref[dataStoreKey] != null) {
                AuthResponse.fromJson(pref[dataStoreKey]!!) // lo convierte a objeto AuthResponse
            }else{
                AuthResponse()
            }
        }
    }
}
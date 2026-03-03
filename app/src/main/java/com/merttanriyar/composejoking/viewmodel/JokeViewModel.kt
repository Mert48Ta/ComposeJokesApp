package com.merttanriyar.composejoking.viewmodel

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.merttanriyar.composejoking.model.JokeModel
import com.merttanriyar.composejoking.retrofit.GetData
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class JokeViewModel(application: Application) : AndroidViewModel(application) {

    var jokesList by mutableStateOf<List<JokeModel>>(emptyList())
        private set

    var selectedJoke by mutableStateOf<JokeModel?>(null)
        private set

    private val BASE_URL = "https://raw.githubusercontent.com/"

    private val api = Retrofit.Builder()
        .baseUrl(BASE_URL)
        .addConverterFactory(GsonConverterFactory.create())
        .build()
        .create(GetData::class.java)

    init {
        getDataList()
    }

    fun getDataList() {
        if (jokesList.isNotEmpty()) return

        viewModelScope.launch(Dispatchers.IO) {
            try {
                val response = api.getData()
                jokesList = response
            } catch (e: Exception) {
                e.printStackTrace()
            }
        }
    }
}

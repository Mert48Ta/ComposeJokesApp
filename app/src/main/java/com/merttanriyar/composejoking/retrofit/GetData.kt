package com.merttanriyar.composejoking.retrofit

import com.merttanriyar.composejoking.model.JokeModel
import retrofit2.http.GET

interface GetData {

    @GET("atilsamancioglu/ProgrammingJokesJSON/refs/heads/main/jokes.json")
    suspend fun getData() : List<JokeModel>



}
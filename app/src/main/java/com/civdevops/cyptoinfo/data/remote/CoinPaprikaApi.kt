package com.civdevops.cyptoinfo.data.remote

import com.civdevops.cyptoinfo.data.remote.dto.CoinDto
import retrofit2.http.GET

interface CoinPaprikaApi {

    @GET("coins")
    suspend fun getCoinList(): List<CoinDto>
}
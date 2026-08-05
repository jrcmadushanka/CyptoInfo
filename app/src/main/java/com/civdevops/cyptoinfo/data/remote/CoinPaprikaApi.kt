package com.civdevops.cyptoinfo.data.remote

import com.civdevops.cyptoinfo.data.remote.dto.CoinDetailDto
import com.civdevops.cyptoinfo.data.remote.dto.CoinDto
import retrofit2.http.GET
import retrofit2.http.Path

interface CoinPaprikaApi {

    @GET("/v1/coins")
    suspend fun getCoinList(): List<CoinDto>

    @GET("/v1/coins/{coinId}")
    suspend fun getCoin(@Path("coinId")coinId: String): CoinDetailDto
}
package com.civdevops.cyptoinfo.domain.repository

import com.civdevops.cyptoinfo.data.remote.dto.CoinDetailDto
import com.civdevops.cyptoinfo.data.remote.dto.CoinDto

interface CoinRepository {

    suspend fun getCoins(): List<CoinDto>

    suspend fun getCoin(id: String): CoinDetailDto
}
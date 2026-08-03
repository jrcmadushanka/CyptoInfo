package com.civdevops.cyptoinfo.domain.repository

import com.civdevops.cyptoinfo.data.remote.dto.CoinDto
import com.civdevops.cyptoinfo.domain.models.CoinModel
import kotlinx.coroutines.flow.Flow

interface CoinRepository {

    suspend fun getCoins(): List<CoinDto>
}
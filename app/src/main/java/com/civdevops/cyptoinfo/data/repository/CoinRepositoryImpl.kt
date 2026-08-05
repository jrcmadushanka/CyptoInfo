package com.civdevops.cyptoinfo.data.repository

import com.civdevops.cyptoinfo.data.remote.CoinPaprikaApi
import com.civdevops.cyptoinfo.data.remote.dto.CoinDetailDto
import com.civdevops.cyptoinfo.data.remote.dto.CoinDto
import com.civdevops.cyptoinfo.domain.repository.CoinRepository
import javax.inject.Inject

class CoinRepositoryImpl @Inject constructor(
    private val api: CoinPaprikaApi
) : CoinRepository {

    override suspend fun getCoins(): List<CoinDto> {
        return api.getCoinList()
    }

    override suspend fun getCoin(id: String): CoinDetailDto {
        return api.getCoin(id)
    }
}
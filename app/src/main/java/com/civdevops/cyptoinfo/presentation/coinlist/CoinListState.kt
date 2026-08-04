package com.civdevops.cyptoinfo.presentation.coinlist

import com.civdevops.cyptoinfo.domain.models.CoinModel

data class CoinListState(
    val isLoading: Boolean = false,
    val coins: List<CoinModel> = emptyList(),
    val error: String? = null
)

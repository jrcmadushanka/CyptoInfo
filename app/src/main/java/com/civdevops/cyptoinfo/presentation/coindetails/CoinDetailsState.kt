package com.civdevops.cyptoinfo.presentation.coindetails

import com.civdevops.cyptoinfo.domain.models.CoinDetail

data class CoinDetailsState(
    val isLoading: Boolean = false,
    val data: CoinDetail? = null,
    val error: String? = null
)
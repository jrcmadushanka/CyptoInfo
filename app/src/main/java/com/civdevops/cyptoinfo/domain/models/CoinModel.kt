package com.civdevops.cyptoinfo.domain.models

import kotlinx.serialization.Serializable

@Serializable
data class CoinModel(
    val id: String,
    val isActive: Boolean,
    val isNew: Boolean,
    val name: String,
    val rank: Int,
    val symbol: String
)
package com.civdevops.cyptoinfo.domain.models


import kotlinx.serialization.Serializable

@Serializable
data class Contract(
    val contract: String,
    val platform: String,
    val type: String
)
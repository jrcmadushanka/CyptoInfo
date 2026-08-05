package com.civdevops.cyptoinfo.data.remote.dto


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class StatsDto(
    @SerialName("contributors")
    val contributors: Int,
    @SerialName("stars")
    val stars: Int,
    @SerialName("subscribers")
    val subscribers: Int
)
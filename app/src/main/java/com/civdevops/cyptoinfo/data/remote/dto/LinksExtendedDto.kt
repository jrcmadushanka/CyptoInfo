package com.civdevops.cyptoinfo.data.remote.dto


import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class LinksExtendedDto(
    @SerialName("stats")
    val statsDto: StatsDto,
    @SerialName("type")
    val type: String,
    @SerialName("url")
    val url: String
)
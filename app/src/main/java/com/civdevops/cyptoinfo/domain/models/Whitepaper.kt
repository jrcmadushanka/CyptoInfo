package com.civdevops.cyptoinfo.domain.models


import kotlinx.serialization.Serializable

@Serializable
data class Whitepaper(
    val link: String?,
    val thumbnail: String?
)
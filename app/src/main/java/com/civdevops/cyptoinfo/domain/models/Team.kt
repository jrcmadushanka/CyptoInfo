package com.civdevops.cyptoinfo.domain.models


import kotlinx.serialization.Serializable

@Serializable
data class Team(
    val id: String,
    val name: String,
    val position: String
)
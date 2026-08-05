package com.civdevops.cyptoinfo.data.remote.dto


import com.civdevops.cyptoinfo.domain.models.Team
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class TeamDto(
    @SerialName("id")
    val id: String,
    @SerialName("name")
    val name: String,
    @SerialName("position")
    val position: String
)

fun TeamDto.toTeam(): Team = Team(
    id = id,
    name = name,
    position = position
)
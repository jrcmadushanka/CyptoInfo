package com.civdevops.cyptoinfo.data.remote.dto


import com.civdevops.cyptoinfo.domain.models.Contract

data class ContractDto(
    val contract: String,
    val platform: String,
    val type: String
)

fun ContractDto.toContract(): Contract =
    Contract(
        contract = contract,
        platform = platform,
        type = type
    )
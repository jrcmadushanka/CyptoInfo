package com.civdevops.cyptoinfo.data.remote.dto


import com.civdevops.cyptoinfo.domain.models.Whitepaper
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class WhitepaperDto(
    @SerialName("link")
    val link: String?,
    @SerialName("thumbnail")
    val thumbnail: String?
)

fun WhitepaperDto.toWhitePaper(): Whitepaper = Whitepaper(
    link = link,
    thumbnail = thumbnail
)
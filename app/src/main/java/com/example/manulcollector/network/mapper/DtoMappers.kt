package com.example.manulcollector.network.mapper

import com.example.manulcollector.data.entity.ManulPostEntity
import com.example.manulcollector.data.entity.UserProfileEntity
import com.example.manulcollector.network.dto.ManulPostDto
import com.example.manulcollector.network.dto.UserProfileDto

fun ManulPostDto.toEntity(): ManulPostEntity {
    return ManulPostEntity(
        id = 0,
        remoteId = id,
        title = title,
        description = description,
        imageUrl = imageUrl,
        rating = rating,
        syncStatus = "SYNCED",
        isDeleted = false,
        createdAt = createdAt
    )
}

fun ManulPostEntity.toDto(): ManulPostDto {
    return ManulPostDto(
        id = remoteId,
        title = title,
        description = description,
        imageUrl = imageUrl,
        rating = rating,
        createdAt = createdAt
    )
}

fun UserProfileDto.toEntity(): UserProfileEntity {
    return UserProfileEntity(
        id = id ?: 0,
        nickname = nickname,
        avatarUrl = avatarUrl
    )
}

fun UserProfileEntity.toDto(): UserProfileDto {
    return UserProfileDto(
        id = id,
        nickname = nickname,
        avatarUrl = avatarUrl
    )
}

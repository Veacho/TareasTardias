package com.example.logronocityguide.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

data class Album(
    val collectionId: Long,
    val collectionName: String,
    val artistName: String,
    val artworkUrl: String,
    val releaseYear: String,
    val genre: String,
    val trackCount: Int,
)

@Serializable
data class AlbumSearchResponse(
    @SerialName("resultCount") val resultCount: Int = 0,
    @SerialName("results") val results: List<AlbumDto> = emptyList(),
) {
    @Serializable
    data class AlbumDto(
        @SerialName("collectionId") val collectionId: Long = 0,
        @SerialName("collectionName") val collectionName: String = "",
        @SerialName("artistName") val artistName: String = "",
        @SerialName("artworkUrl100") val artworkUrl100: String = "",
        @SerialName("releaseDate") val releaseDate: String = "",
        @SerialName("primaryGenreName") val primaryGenreName: String = "",
        @SerialName("trackCount") val trackCount: Int = 0,
    )
}

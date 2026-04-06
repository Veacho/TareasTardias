package com.example.logronocityguide.data

import com.example.logronocityguide.model.Album
import com.example.logronocityguide.model.AlbumSearchResponse

class AlbumRepository {
    suspend fun searchAlbums(term: String): List<Album> {
        val response = ItunesApi.retrofitService.searchAlbums(term = term.trim())
        return response.results.map { it.toAlbum() }
    }
}

private fun AlbumSearchResponse.AlbumDto.toAlbum(): Album = Album(
    collectionId = collectionId,
    collectionName = collectionName,
    artistName = artistName,
    artworkUrl = artworkUrl100,
    releaseYear = releaseDate.take(4).ifBlank { "Sin fecha" },
    genre = primaryGenreName.ifBlank { "Genero no disponible" },
    trackCount = trackCount,
)

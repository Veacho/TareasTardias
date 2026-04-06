package com.example.logronocityguide.model

enum class LogronoCategory(
    val id: String,
    val title: String,
    val tagline: String,
) {
    PINCHOS(
        id = "pinchos",
        title = "Pinchos y tapas",
        tagline = "Bares clasicos para moverse por Laurel y alrededores.",
    ),
    CULTURA(
        id = "cultura",
        title = "Cultura e historia",
        tagline = "Museos, plazas y edificios para entender la ciudad.",
    ),
    PARQUES(
        id = "parques",
        title = "Parques y paseos",
        tagline = "Zonas tranquilas para caminar o desconectar.",
    ),
    FAMILIA(
        id = "familia",
        title = "Planes en familia",
        tagline = "Sitios comodos para una tarde con ninos o visitas.",
    );

    companion object {
        fun fromId(id: String): LogronoCategory = entries.firstOrNull { it.id == id } ?: PINCHOS
    }
}

data class Recommendation(
    val id: String,
    val categoryId: String,
    val name: String,
    val shortDescription: String,
    val longDescription: String,
    val address: String,
    val bestMoment: String,
    val tip: String,
)

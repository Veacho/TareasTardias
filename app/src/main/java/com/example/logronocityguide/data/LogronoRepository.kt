package com.example.logronocityguide.data

import com.example.logronocityguide.model.LogronoCategory
import com.example.logronocityguide.model.Recommendation

object LogronoRepository {
    val categories = LogronoCategory.entries.toList()

    private val recommendations = listOf(
        Recommendation(
            id = "jubera",
            categoryId = LogronoCategory.PINCHOS.id,
            name = "Bar Jubera",
            shortDescription = "Setas a la plancha y ambiente clasico en la calle Laurel.",
            longDescription = "Es una de las paradas mas faciles de recomendar si quieres una ruta de pinchos sin complicarte. El local es pequeno, suele estar animado y la especialidad de setas con gamba funciona casi como una firma de la casa.",
            address = "Calle Laurel, 18",
            bestMoment = "Mediodia o de 20:30 a 22:30",
            tip = "Ve pronto si quieres sitio dentro; la barra se llena rapido.",
        ),
        Recommendation(
            id = "soriano",
            categoryId = LogronoCategory.PINCHOS.id,
            name = "Bar Soriano",
            shortDescription = "El clasico de champinones que casi todo visitante prueba.",
            longDescription = "Soriano es uno de los iconos mas conocidos de Logrono. Su propuesta es directa: pocas referencias, mucha rotacion y un pincho de champinon que sale a ritmo constante.",
            address = "Travesia del Laurel, 2",
            bestMoment = "Antes de la hora punta nocturna",
            tip = "Pide rapido y sigue la ruta; suele haber cola corta pero continua.",
        ),
        Recommendation(
            id = "torrecilla",
            categoryId = LogronoCategory.PINCHOS.id,
            name = "Torrecilla",
            shortDescription = "Bocadito de brasa y barra muy dinamica en la zona vieja.",
            longDescription = "Muy buena opcion si te apetece alternar tapas frias con algo mas potente. Tiene ese perfil de bar de ronda rapida, perfecto para combinar con otros locales cercanos.",
            address = "Calle Laurel, 14",
            bestMoment = "Cena informal entre semana",
            tip = "Ideal como segunda o tercera parada de la ruta.",
        ),
        Recommendation(
            id = "revellin",
            categoryId = LogronoCategory.CULTURA.id,
            name = "Muralla del Revellin",
            shortDescription = "Uno de los restos defensivos mas reconocibles de la ciudad.",
            longDescription = "La puerta del Revellin resume muy bien la parte historica de Logrono. La visita es corta, pero encaja genial si quieres pasear por el centro y mezclar patrimonio con zonas comerciales y gastronomia.",
            address = "Calle Once de Junio, 6",
            bestMoment = "Manana de fin de semana",
            tip = "Combinalo con un paseo por el casco antiguo y la concatedral.",
        ),
        Recommendation(
            id = "museo-rioja",
            categoryId = LogronoCategory.CULTURA.id,
            name = "Museo de La Rioja",
            shortDescription = "Buena introduccion a la historia regional sin salir del centro.",
            longDescription = "Es una visita muy equilibrada para entender el contexto de La Rioja: arqueologia, bellas artes y piezas ligadas a la identidad de la region. El edificio tambien merece la pena por si mismo.",
            address = "Calle San Agustin, 23",
            bestMoment = "Tarde tranquila",
            tip = "Revisa el horario antes de ir; es una visita corta y facil de encajar.",
        ),
        Recommendation(
            id = "santa-maria",
            categoryId = LogronoCategory.CULTURA.id,
            name = "Concatedral de Santa Maria de la Redonda",
            shortDescription = "Fachada monumental y plaza principal con mucho ambiente.",
            longDescription = "Es uno de los puntos mas faciles para orientarse en el centro. La plaza funciona como nodo urbano, y la concatedral aporta ese perfil monumental que muchos visitantes buscan en una primera toma de contacto.",
            address = "Plaza del Mercado",
            bestMoment = "Atardecer",
            tip = "El entorno cambia mucho entre manana y noche; merece dos pasadas.",
        ),
        Recommendation(
            id = "espolon",
            categoryId = LogronoCategory.PARQUES.id,
            name = "Paseo del Espolon",
            shortDescription = "El salon urbano de Logrono, muy centrico y facil de recorrer.",
            longDescription = "Si quieres empezar la visita con calma, el Espolon funciona perfecto. Tiene sombra, bancos, esculturas y una posicion muy comoda para enlazar con la zona comercial o el casco historico.",
            address = "Paseo del Espolon",
            bestMoment = "Primeras horas de la tarde",
            tip = "Buena opcion para sentarte un rato antes de seguir la ruta.",
        ),
        Recommendation(
            id = "ebro",
            categoryId = LogronoCategory.PARQUES.id,
            name = "Parque del Ebro",
            shortDescription = "Zona verde junto al rio para caminar sin prisa.",
            longDescription = "Es probablemente el paseo mas agradecido si te apetece bajar el ritmo. El recorrido junto al rio aporta vistas abiertas, zonas ajardinadas y un ambiente muy distinto al de la calle Laurel.",
            address = "Margen del rio Ebro",
            bestMoment = "Manana o ultima hora",
            tip = "Lleva calzado comodo si quieres alargar el paseo hasta los puentes.",
        ),
        Recommendation(
            id = "grajera",
            categoryId = LogronoCategory.PARQUES.id,
            name = "Parque de La Grajera",
            shortDescription = "Embalse, naturaleza y una escapada muy comoda desde la ciudad.",
            longDescription = "Si buscas algo mas amplio que un parque urbano, La Grajera es una opcion muy solida. Tiene itinerarios sencillos, zonas de descanso y un entorno que cambia bastante segun la estacion.",
            address = "Carretera de Burgos, salida hacia La Grajera",
            bestMoment = "Manana de sabado o domingo",
            tip = "Mejor ir con algo de tiempo; no es una parada de diez minutos.",
        ),
        Recommendation(
            id = "casa-ciencias",
            categoryId = LogronoCategory.FAMILIA.id,
            name = "Casa de las Ciencias",
            shortDescription = "Exposiciones divulgativas y un espacio amable para ir con ninos.",
            longDescription = "Es uno de los planes familiares mas faciles de defender porque mezcla aprendizaje, curiosidad y una visita manejable. Ademas, su ubicacion junto al rio permite completar la salida con un paseo exterior.",
            address = "Calle del Ebro, 1",
            bestMoment = "Tarde entre semana o sabado por la manana",
            tip = "Consulta la exposicion temporal; suele marcar mucho la experiencia.",
        ),
        Recommendation(
            id = "enamorados",
            categoryId = LogronoCategory.FAMILIA.id,
            name = "Parque de los Enamorados",
            shortDescription = "Area amplia con espacio para correr y parar sin agobios.",
            longDescription = "No es el parque mas turistico, pero funciona muy bien para familias que necesitan un tramo de juego libre. Suele ser una alternativa comoda si el centro esta muy cargado.",
            address = "Zona norte de Logrono",
            bestMoment = "Final de la tarde",
            tip = "Muy practico para una parada relajada antes de volver al centro.",
        ),
        Recommendation(
            id = "mercado",
            categoryId = LogronoCategory.FAMILIA.id,
            name = "Mercado de San Blas",
            shortDescription = "Puestos tradicionales y buen sitio para una visita corta.",
            longDescription = "Es una forma sencilla de ensenar producto local sin meterse en un museo o en una visita larga. Tiene ritmo, color y una duracion muy facil de adaptar a familias o grupos.",
            address = "Plaza de Abastos",
            bestMoment = "Manana",
            tip = "Encaja muy bien con un paseo por el centro historico.",
        ),
    )

    fun recommendationsFor(categoryId: String): List<Recommendation> =
        recommendations.filter { it.categoryId == categoryId }

    fun recommendation(categoryId: String, recommendationId: String): Recommendation =
        recommendationsFor(categoryId).firstOrNull { it.id == recommendationId }
            ?: recommendationsFor(categoryId).first()
}

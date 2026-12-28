package com.auratv.cinema.data.model

data class MediaItem(
    val id: String,
    val title: String,
    val overview: String,
    val posterUrl: String,
    val backdropUrl: String,
    val releaseDate: String,
    val voteAverage: Double,
    val category: String, // "CINEMA", "SERIES", "SPORTS", "LIVE"
    val videoUrl: String,
    val logoUrl: String = ""
)

object CinemaCatalog {
    val movies = listOf(
        MediaItem(
            id = "m1",
            title = "Avatar: Fuego y Cenizas",
            overview = "La epopeya de James Cameron continúa explorando nuevos biomas y clanes en Pandora con tecnología de vanguardia y calidad visual sin precedentes.",
            posterUrl = "https://image.tmdb.org/t/p/w780/tEcy1quZJ8p6h9bH8.jpg",
            backdropUrl = "https://image.tmdb.org/t/p/original/jZIYaISP3GBSrJDXfrpXXdPSdLd.jpg",
            releaseDate = "2026-12-18",
            voteAverage = 8.8,
            category = "CINEMA",
            videoUrl = "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/TearsOfSteel.mp4"
        ),
        MediaItem(
            id = "m2",
            title = "Avengers: Doomsday",
            overview = "El universo cinematográfico de Marvel se sacude con el regreso de los héroes más poderosos frente a una amenaza multiversal definitiva.",
            posterUrl = "https://image.tmdb.org/t/p/w780/gKkl37BQuKTanygYQG1pyYgLVgf.jpg",
            backdropUrl = "https://image.tmdb.org/t/p/original/8cdWjvZQUExUUTzyp4t6EDMubfO.jpg",
            releaseDate = "2026-05-01",
            voteAverage = 9.1,
            category = "CINEMA",
            videoUrl = "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/BigBuckBunny.mp4"
        ),
        MediaItem(
            id = "m3",
            title = "The Batman - Parte II",
            overview = "El caballero de la noche profundiza en los bajos fondos de Gotham enfrentando una conspiración que amenaza los cimientos de la ciudad.",
            posterUrl = "https://image.tmdb.org/t/p/w780/74xTEgt7R36Fpooo50r9T25onhq.jpg",
            backdropUrl = "https://image.tmdb.org/t/p/original/b0PlSFdDwbyK0cf5RxwDpaOJQvQ.jpg",
            releaseDate = "2026-10-02",
            voteAverage = 8.9,
            category = "CINEMA",
            videoUrl = "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/ElephantsDream.mp4"
        )
    )

    val liveChannels = listOf(
        MediaItem(
            id = "ch_espn",
            title = "ESPN Premium",
            overview = "Fútbol argentino en vivo, Copa Libertadores y eventos deportivos internacionales 24/7 sin cortes.",
            posterUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/c/ce/ESPN_wordmark.svg/800px-ESPN_wordmark.svg.png",
            backdropUrl = "https://images.unsplash.com/photo-1508098682722-e99c43a406b2?q=80&w=1200&auto=format&fit=crop",
            releaseDate = "2026",
            voteAverage = 9.5,
            category = "SPORTS",
            videoUrl = "https://test-streams.mux.dev/x36xhzz/x36xhzz.m3u8"
        ),
        MediaItem(
            id = "ch_tyc",
            title = "TyC Sports",
            overview = "Toda la pasión del deporte nacional, selección argentina y partidos en alta definición.",
            posterUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/4/4e/TyC_Sports_logo.svg/800px-TyC_Sports_logo.svg.png",
            backdropUrl = "https://images.unsplash.com/photo-1518091043644-c1d4457512c6?q=80&w=1200&auto=format&fit=crop",
            releaseDate = "2026",
            voteAverage = 9.4,
            category = "SPORTS",
            videoUrl = "https://cph-p2p-msl.akamaized.net/hls/live/2000341/test/master.m3u8"
        ),
        MediaItem(
            id = "ch_hbo",
            title = "HBO Premium",
            overview = "Estrenos de cine de taquilla y series originales sin cortes comerciales.",
            posterUrl = "https://upload.wikimedia.org/wikipedia/commons/thumb/2/23/HBO_logo.svg/800px-HBO_logo.svg.png",
            backdropUrl = "https://images.unsplash.com/photo-1489599849927-2ee91cede3ba?q=80&w=1200&auto=format&fit=crop",
            releaseDate = "2026",
            voteAverage = 9.6,
            category = "LIVE",
            videoUrl = "https://commondatastorage.googleapis.com/gtv-videos-bucket/sample/Sintel.mp4"
        )
    )
}

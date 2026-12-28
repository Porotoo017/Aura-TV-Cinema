package com.vision.tv.data

import android.content.Context
import org.json.JSONArray
import org.json.JSONObject
import timber.log.Timber

data class TmdbTitle(
    val id: Int,
    val mediaType: String,
    val category: String,
    val title: String,
    val originalTitle: String,
    val overview: String,
    val posterUrl: String,
    val backdropUrl: String,
    val rating: Double,
    val year: String,
    val releaseDate: String,
    val genres: List<String>,
    val trailerKey: String,
    val providers: List<String>
)

data class TmdbCatalogData(
    val updatedAt: String = "",
    val featured: List<TmdbTitle> = emptyList(),
    val movies: List<TmdbTitle> = emptyList(),
    val series: List<TmdbTitle> = emptyList()
) {
    val isEmpty: Boolean
        get() = featured.isEmpty() && movies.isEmpty() && series.isEmpty()
}

object TmdbCatalogLoader {
    @Volatile
    private var cached: TmdbCatalogData? = null

    fun load(context: Context): TmdbCatalogData {
        cached?.let { return it }
        return try {
            val raw = context.assets.open("tmdb_catalog.json")
                .bufferedReader(Charsets.UTF_8)
                .use { it.readText() }
            val root = JSONObject(raw)
            val parsed = TmdbCatalogData(
                updatedAt = root.optString("updatedAt", ""),
                featured = parseList(root.optJSONArray("featured")),
                movies = parseList(root.optJSONArray("movies")),
                series = parseList(root.optJSONArray("series"))
            )
            cached = parsed
            parsed
        } catch (e: Exception) {
            Timber.e(e, "No se pudo leer tmdb_catalog.json")
            TmdbCatalogData()
        }
    }

    private fun parseList(arr: JSONArray?): List<TmdbTitle> {
        if (arr == null) return emptyList()
        val out = ArrayList<TmdbTitle>(arr.length())
        for (i in 0 until arr.length()) {
            val obj = arr.optJSONObject(i) ?: continue
            val title = obj.optString("title", "").trim()
            val poster = obj.optString("posterUrl", "").trim()
            if (title.isEmpty() || poster.isEmpty()) continue
            val genresArr = obj.optJSONArray("genres")
            val genres = mutableListOf<String>()
            if (genresArr != null) {
                for (g in 0 until genresArr.length()) {
                    val v = genresArr.optString(g, "").trim()
                    if (v.isNotEmpty()) genres.add(v)
                }
            }
            val provArr = obj.optJSONArray("providers")
            val providers = mutableListOf<String>()
            if (provArr != null) {
                for (p in 0 until provArr.length()) {
                    val v = provArr.optString(p, "").trim()
                    if (v.isNotEmpty()) providers.add(v)
                }
            }
            out.add(
                TmdbTitle(
                    id = obj.optInt("id", i),
                    mediaType = obj.optString("mediaType", "movie"),
                    category = obj.optString("category", ""),
                    title = title,
                    originalTitle = obj.optString("originalTitle", title),
                    overview = obj.optString("overview", "Sinopsis disponible próximamente."),
                    posterUrl = poster,
                    backdropUrl = obj.optString("backdropUrl", poster),
                    rating = obj.optDouble("rating", 0.0),
                    year = obj.optString("year", ""),
                    releaseDate = obj.optString("releaseDate", ""),
                    genres = genres,
                    trailerKey = obj.optString("trailerKey", ""),
                    providers = providers
                )
            )
        }
        return out
    }
}

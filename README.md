# Aura TV Cinema

Aplicación nativa para **Android TV, Google TV y dispositivos Android** desarrollada con Jetpack Compose for TV, Hilt, Room y Media3 (ExoPlayer).

## Novedades principales
- Branding **Aura TV Cinema** completo (sin referencias residuales a Velo TV).
- **Cartelera real de cine y series (TMDB es-AR)**: 71 estrenos y tendencias con pósters `w500`, fondos cinematográficos `w1280`, sinopsis en español, calificación, géneros, plataformas disponibles en Argentina y acceso directo a tráiler oficial en YouTube.
- **Reproductor Media3 anti-congelamiento y liviano**: watchdog periódico que detecta buffering trabado (>9 s) o imagen congelada (>11 s) y reconecta automáticamente, buffer optimizado para señales en vivo (1.5 s arranque / 10–28 s colchón) y `OkHttp` más ágil con logging desactivado en producción.
- **Descarga directa del APK:** [Aura-TV-Premium.apk](https://github.com/Porotoo017/Aura-TV-Cinema/releases/download/latest/Aura-TV-Premium.apk)

## Seguridad de claves
- La clave de TMDB **no** se guarda en el repositorio público. El catálogo `app/src/main/assets/tmdb_catalog.json` se incluye ya pre-generado sin credenciales expuestas.
- Para actualizar el catálogo automáticamente desde GitHub Actions, cargá tu secreto `TMDB_API_KEY` en **Settings → Secrets and variables → Actions**.

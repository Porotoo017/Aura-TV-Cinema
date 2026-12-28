package com.vision.tv.ui

import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.compose.animation.Crossfade
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Info
import androidx.compose.material.icons.rounded.LiveTv
import androidx.compose.material.icons.rounded.PlayArrow
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import coil.compose.AsyncImage
import coil.request.ImageRequest
import com.vision.tv.data.TmdbTitle
import com.vision.tv.ui.theme.VisionColors
import kotlinx.coroutines.delay
import java.util.Locale

internal fun openYouTubeTrailer(context: Context, trailerKey: String) {
    if (trailerKey.isBlank()) return
    runCatching {
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse("https://www.youtube.com/watch?v=$trailerKey"))
            .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        context.startActivity(intent)
    }
}

@Composable
internal fun TmdbHeroCarousel(
    items: List<TmdbTitle>,
    isCompact: Boolean,
    onSelectDetails: (TmdbTitle) -> Unit,
    onGoLiveTv: () -> Unit
) {
    if (items.isEmpty()) return
    val context = LocalContext.current
    var activeIdx by remember { mutableIntStateOf(0) }
    LaunchedEffect(items.size) {
        while (true) {
            delay(8000)
            activeIdx = (activeIdx + 1) % items.size
        }
    }
    val item = items[activeIdx.coerceIn(0, items.lastIndex)]
    val bannerHeight = if (isCompact) 290.dp else 360.dp

    Box(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = if (isCompact) 14.dp else 24.dp, vertical = 6.dp)
            .height(bannerHeight)
            .clip(RoundedCornerShape(20.dp))
            .background(VisionColors.SurfaceElevated)
    ) {
        Crossfade(
            targetState = item,
            animationSpec = tween(750),
            label = "tmdb_hero_bg"
        ) { current ->
            AsyncImage(
                model = ImageRequest.Builder(context)
                    .data(current.backdropUrl)
                    .crossfade(true)
                    .build(),
                contentDescription = current.title,
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
        }

        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.horizontalGradient(
                        colorStops = arrayOf(
                            0.0f to VisionColors.Background.copy(alpha = 0.97f),
                            0.42f to VisionColors.Background.copy(alpha = 0.82f),
                            0.74f to VisionColors.Background.copy(alpha = 0.28f),
                            1.0f to Color.Transparent
                        )
                    )
                )
        )
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colorStops = arrayOf(
                            0.0f to Color.Transparent,
                            0.55f to VisionColors.Background.copy(alpha = 0.28f),
                            1.0f to VisionColors.Background.copy(alpha = 0.94f)
                        )
                    )
                )
        )

        Column(
            modifier = Modifier
                .align(Alignment.BottomStart)
                .fillMaxWidth(if (isCompact) 0.96f else 0.60f)
                .padding(horizontal = if (isCompact) 18.dp else 32.dp, vertical = if (isCompact) 18.dp else 28.dp),
            verticalArrangement = Arrangement.spacedBy(if (isCompact) 7.dp else 10.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Surface(
                    color = VisionColors.Gold.copy(alpha = 0.18f),
                    shape = RoundedCornerShape(6.dp),
                    border = BorderStroke(0.8.dp, VisionColors.Gold.copy(alpha = 0.55f))
                ) {
                    Text(
                        text = if (item.mediaType == "tv") "SERIE DESTACADA" else "ESTRENO CINE",
                        color = VisionColors.Gold,
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = 10.sp,
                        letterSpacing = 1.2.sp,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                    )
                }
                if (item.rating > 0.0) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.spacedBy(3.dp)
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Star,
                            contentDescription = null,
                            tint = VisionColors.Gold,
                            modifier = Modifier.size(14.dp)
                        )
                        Text(
                            text = String.format(Locale.US, "%.1f", item.rating),
                            color = Color.White,
                            fontWeight = FontWeight.Bold,
                            fontSize = 12.sp
                        )
                    }
                }
                if (item.year.isNotBlank()) {
                    Text(
                        text = item.year,
                        color = VisionColors.TextSecondary,
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 12.sp
                    )
                }
            }

            Text(
                text = item.title,
                color = VisionColors.TextPrimary,
                fontWeight = FontWeight.Black,
                fontSize = if (isCompact) 22.sp else 33.sp,
                lineHeight = if (isCompact) 25.sp else 36.sp,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )

            Text(
                text = item.overview,
                color = VisionColors.TextSecondary,
                fontSize = if (isCompact) 12.sp else 13.5.sp,
                lineHeight = if (isCompact) 16.sp else 19.sp,
                maxLines = if (isCompact) 2 else 3,
                overflow = TextOverflow.Ellipsis
            )

            if (item.genres.isNotEmpty()) {
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    item.genres.take(3).forEach { genre ->
                        Surface(
                            color = Color.White.copy(alpha = 0.09f),
                            shape = RoundedCornerShape(6.dp),
                            border = BorderStroke(0.5.dp, Color.White.copy(alpha = 0.18f))
                        ) {
                            Text(
                                text = genre,
                                color = VisionColors.TextPrimary,
                                fontSize = 10.sp,
                                fontWeight = FontWeight.SemiBold,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(2.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                Button(
                    onClick = {
                        if (item.trailerKey.isNotBlank()) {
                            openYouTubeTrailer(context, item.trailerKey)
                        } else {
                            onSelectDetails(item)
                        }
                    },
                    shape = RoundedCornerShape(10.dp),
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 9.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = VisionColors.Primary,
                        contentColor = Color.White
                    )
                ) {
                    Icon(Icons.Rounded.PlayArrow, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(4.dp))
                    Text(
                        text = if (item.trailerKey.isNotBlank()) "Ver tráiler" else "Ver detalles",
                        fontWeight = FontWeight.Bold,
                        fontSize = 13.sp
                    )
                }
                OutlinedButton(
                    onClick = { onSelectDetails(item) },
                    shape = RoundedCornerShape(10.dp),
                    border = BorderStroke(1.dp, VisionColors.Gold.copy(alpha = 0.6f)),
                    contentPadding = PaddingValues(horizontal = 14.dp, vertical = 9.dp),
                    colors = ButtonDefaults.outlinedButtonColors(
                        containerColor = Color.Black.copy(alpha = 0.45f),
                        contentColor = VisionColors.Gold
                    )
                ) {
                    Icon(Icons.Rounded.Info, contentDescription = null, modifier = Modifier.size(16.dp))
                    Spacer(Modifier.width(5.dp))
                    Text("Sinopsis", fontWeight = FontWeight.SemiBold, fontSize = 13.sp)
                }
                if (!isCompact) {
                    OutlinedButton(
                        onClick = onGoLiveTv,
                        shape = RoundedCornerShape(10.dp),
                        border = BorderStroke(1.dp, Color.White.copy(alpha = 0.28f)),
                        contentPadding = PaddingValues(horizontal = 14.dp, vertical = 9.dp),
                        colors = ButtonDefaults.outlinedButtonColors(
                            containerColor = Color.Black.copy(alpha = 0.4f),
                            contentColor = Color.White
                        )
                    ) {
                        Icon(Icons.Rounded.LiveTv, contentDescription = null, modifier = Modifier.size(16.dp))
                        Spacer(Modifier.width(5.dp))
                        Text("TV en Vivo", fontWeight = FontWeight.SemiBold, fontSize = 13.sp)
                    }
                }
            }
        }

        Row(
            modifier = Modifier
                .align(Alignment.BottomEnd)
                .padding(horizontal = 20.dp, vertical = 18.dp),
            horizontalArrangement = Arrangement.spacedBy(6.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            items.forEachIndexed { i, _ ->
                val selected = i == activeIdx
                Box(
                    modifier = Modifier
                        .height(5.dp)
                        .width(if (selected) 24.dp else 7.dp)
                        .clip(CircleShape)
                        .background(if (selected) VisionColors.Gold else Color.White.copy(alpha = 0.35f))
                        .clickable { activeIdx = i }
                )
            }
        }
    }
}

@Composable
internal fun TmdbPosterRowSection(
    title: String,
    subtitle: String,
    items: List<TmdbTitle>,
    isCompact: Boolean,
    horizontalPad: Dp,
    onSelect: (TmdbTitle) -> Unit
) {
    if (items.isEmpty()) return
    val cardWidth = if (isCompact) 132.dp else 166.dp

    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = horizontalPad),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Box(
                    modifier = Modifier
                        .width(4.dp)
                        .height(20.dp)
                        .clip(RoundedCornerShape(2.dp))
                        .background(VisionColors.Gold)
                )
                Column {
                    Text(
                        text = title,
                        color = VisionColors.TextPrimary,
                        fontWeight = FontWeight.ExtraBold,
                        fontSize = if (isCompact) 16.sp else 19.sp
                    )
                    Text(
                        text = subtitle,
                        color = VisionColors.TextTertiary,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Medium
                    )
                }
            }
        }

        LazyRow(
            contentPadding = PaddingValues(horizontal = horizontalPad),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(items, key = { "${it.mediaType}_${it.id}" }) { item ->
                TmdbPosterCard(
                    item = item,
                    modifier = Modifier.width(cardWidth),
                    onClick = { onSelect(item) }
                )
            }
        }
    }
}

@Composable
private fun TmdbPosterCard(
    item: TmdbTitle,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    val context = LocalContext.current
    val interactionSource = remember { MutableInteractionSource() }
    val isFocused by interactionSource.collectIsFocusedAsState()
    val scale by animateFloatAsState(
        targetValue = if (isFocused) 1.06f else 1f,
        animationSpec = tween(140),
        label = "tmdb_card_scale"
    )

    Column(
        modifier = modifier
            .graphicsLayer {
                scaleX = scale
                scaleY = scale
            }
            .clickable(
                interactionSource = interactionSource,
                indication = null,
                onClick = onClick
            ),
        verticalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        Surface(
            shape = RoundedCornerShape(14.dp),
            color = VisionColors.SurfaceCard,
            border = BorderStroke(
                width = if (isFocused) 2.2.dp else 0.8.dp,
                color = if (isFocused) VisionColors.Gold else VisionColors.Border
            ),
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(2f / 3f)
        ) {
            Box(modifier = Modifier.fillMaxSize()) {
                AsyncImage(
                    model = ImageRequest.Builder(context)
                        .data(item.posterUrl)
                        .crossfade(true)
                        .build(),
                    contentDescription = item.title,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                colorStops = arrayOf(
                                    0.0f to Color.Transparent,
                                    0.68f to Color.Transparent,
                                    1.0f to Color.Black.copy(alpha = 0.72f)
                                )
                            )
                        )
                )
                if (item.rating > 0.0) {
                    Surface(
                        color = Color.Black.copy(alpha = 0.78f),
                        shape = RoundedCornerShape(6.dp),
                        border = BorderStroke(0.5.dp, VisionColors.Gold.copy(alpha = 0.5f)),
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .padding(8.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(3.dp),
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                        ) {
                            Icon(
                                imageVector = Icons.Rounded.Star,
                                contentDescription = null,
                                tint = VisionColors.Gold,
                                modifier = Modifier.size(11.dp)
                            )
                            Text(
                                text = String.format(Locale.US, "%.1f", item.rating),
                                color = Color.White,
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
                if (item.year.isNotBlank()) {
                    Text(
                        text = item.year,
                        color = Color.White.copy(alpha = 0.9f),
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier
                            .align(Alignment.BottomStart)
                            .padding(8.dp)
                    )
                }
            }
        }
        Text(
            text = item.title,
            color = if (isFocused) VisionColors.Gold else VisionColors.TextPrimary,
            fontWeight = FontWeight.SemiBold,
            fontSize = 12.5.sp,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis
        )
        if (item.genres.isNotEmpty()) {
            Text(
                text = item.genres.take(2).joinToString(" · "),
                color = VisionColors.TextTertiary,
                fontSize = 10.5.sp,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
internal fun TmdbDetailsDialog(
    item: TmdbTitle,
    onDismiss: () -> Unit
) {
    val context = LocalContext.current
    Dialog(
        onDismissRequest = onDismiss,
        properties = DialogProperties(usePlatformDefaultWidth = false)
    ) {
        Surface(
            shape = RoundedCornerShape(20.dp),
            color = VisionColors.SurfaceElevated,
            border = BorderStroke(1.dp, VisionColors.Gold.copy(alpha = 0.35f)),
            modifier = Modifier
                .fillMaxWidth(0.92f)
                .widthIn(max = 680.dp)
        ) {
            Column(modifier = Modifier.verticalScroll(rememberScrollState())) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(250.dp)
                        .background(VisionColors.Background)
                ) {
                    AsyncImage(
                        model = ImageRequest.Builder(context)
                            .data(item.backdropUrl)
                            .crossfade(true)
                            .build(),
                        contentDescription = item.title,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(
                                Brush.verticalGradient(
                                    colors = listOf(Color.Transparent, VisionColors.SurfaceElevated)
                                )
                            )
                    )
                    IconButton(
                        onClick = onDismiss,
                        modifier = Modifier
                            .align(Alignment.TopEnd)
                            .padding(12.dp)
                            .background(Color.Black.copy(alpha = 0.65f), CircleShape)
                    ) {
                        Icon(Icons.Rounded.Close, contentDescription = "Cerrar", tint = Color.White)
                    }
                    Row(
                        modifier = Modifier
                            .align(Alignment.BottomStart)
                            .padding(horizontal = 22.dp, vertical = 10.dp),
                        verticalAlignment = Alignment.Bottom,
                        horizontalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        AsyncImage(
                            model = item.posterUrl,
                            contentDescription = item.title,
                            contentScale = ContentScale.Crop,
                            modifier = Modifier
                                .width(86.dp)
                                .aspectRatio(2f / 3f)
                                .clip(RoundedCornerShape(10.dp))
                        )
                        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Text(
                                text = item.title,
                                color = Color.White,
                                style = MaterialTheme.typography.headlineSmall,
                                fontWeight = FontWeight.Black,
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis
                            )
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                if (item.rating > 0.0) {
                                    Row(verticalAlignment = Alignment.CenterVertically) {
                                        Icon(
                                            Icons.Rounded.Star,
                                            contentDescription = null,
                                            tint = VisionColors.Gold,
                                            modifier = Modifier.size(15.dp)
                                        )
                                        Spacer(Modifier.width(3.dp))
                                        Text(
                                            text = String.format(Locale.US, "%.1f / 10", item.rating),
                                            color = VisionColors.Gold,
                                            fontWeight = FontWeight.Bold,
                                            fontSize = 12.sp
                                        )
                                    }
                                }
                                if (item.year.isNotBlank()) {
                                    Text(
                                        text = item.year,
                                        color = VisionColors.TextSecondary,
                                        fontWeight = FontWeight.SemiBold,
                                        fontSize = 12.sp
                                    )
                                }
                            }
                        }
                    }
                }

                Column(
                    modifier = Modifier.padding(horizontal = 22.dp, vertical = 18.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    if (item.genres.isNotEmpty()) {
                        Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                            item.genres.forEach { genre ->
                                Surface(
                                    color = VisionColors.SurfaceCard,
                                    shape = RoundedCornerShape(6.dp),
                                    border = BorderStroke(0.6.dp, VisionColors.Border)
                                ) {
                                    Text(
                                        text = genre,
                                        color = VisionColors.TextPrimary,
                                        fontSize = 11.sp,
                                        fontWeight = FontWeight.SemiBold,
                                        modifier = Modifier.padding(horizontal = 9.dp, vertical = 4.dp)
                                    )
                                }
                            }
                        }
                    }

                    Text(
                        text = "SINOPSIS",
                        color = VisionColors.Gold,
                        fontSize = 10.5.sp,
                        fontWeight = FontWeight.ExtraBold,
                        letterSpacing = 1.4.sp
                    )
                    Text(
                        text = item.overview,
                        color = VisionColors.TextPrimary,
                        fontSize = 14.sp,
                        lineHeight = 20.sp
                    )

                    if (item.providers.isNotEmpty()) {
                        Surface(
                            color = VisionColors.SurfaceCard,
                            shape = RoundedCornerShape(10.dp),
                            border = BorderStroke(0.6.dp, VisionColors.Border),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(12.dp),
                                verticalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Text(
                                    text = "Disponible oficialmente en Argentina:",
                                    color = VisionColors.TextSecondary,
                                    fontSize = 11.sp,
                                    fontWeight = FontWeight.SemiBold
                                )
                                Text(
                                    text = item.providers.joinToString(" · "),
                                    color = VisionColors.Gold,
                                    fontSize = 13.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }

                    Row(
                        horizontalArrangement = Arrangement.spacedBy(10.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        if (item.trailerKey.isNotBlank()) {
                            Button(
                                onClick = { openYouTubeTrailer(context, item.trailerKey) },
                                shape = RoundedCornerShape(10.dp),
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = VisionColors.Primary,
                                    contentColor = Color.White
                                ),
                                modifier = Modifier.weight(1f)
                            ) {
                                Icon(Icons.Rounded.PlayArrow, contentDescription = null, modifier = Modifier.size(18.dp))
                                Spacer(Modifier.width(6.dp))
                                Text("Ver tráiler oficial", fontWeight = FontWeight.Bold)
                            }
                        }
                        OutlinedButton(
                            onClick = onDismiss,
                            shape = RoundedCornerShape(10.dp),
                            border = BorderStroke(1.dp, VisionColors.Border),
                            modifier = if (item.trailerKey.isBlank()) Modifier.fillMaxWidth() else Modifier
                        ) {
                            Text("Volver", color = VisionColors.TextPrimary, fontWeight = FontWeight.SemiBold)
                        }
                    }
                }
            }
        }
    }
}

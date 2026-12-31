package com.maxrave.simpmusic.ui.component

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.maxrave.simpmusic.Platform
import com.maxrave.simpmusic.extension.shimmer
import com.maxrave.simpmusic.getPlatform
import com.maxrave.simpmusic.ui.theme.LocalAppColors
import com.maxrave.simpmusic.ui.theme.SoiShapes

@Composable
fun HomeItemShimmer() {
    val isAndroid = getPlatform() == Platform.Android
    val headerShape = if (isAndroid) SoiShapes.small else RoundedCornerShape(10)
    Column {
        Box(
            Modifier
                .padding(vertical = 8.dp)
                .width(150.dp)
                .height(20.dp)
                .clip(headerShape)
                .background(color = LocalAppColors.current.shimmerBackground)
                .shimmer(),
        )
        LazyRow(userScrollEnabled = false) {
            items(10) {
                PlaylistShimmer()
            }
        }
    }
}

@Composable
fun PlaylistShimmer() {
    val sleeveShape = if (getPlatform() == Platform.Android) SoiShapes.default else RoundedCornerShape(10)
    val lineShape = if (getPlatform() == Platform.Android) SoiShapes.small else RoundedCornerShape(10)
    Column(
        Modifier
            .height(270.dp)
            .padding(10.dp),
    ) {
        Box(
            Modifier
                .size(160.dp)
                .clip(sleeveShape)
                .background(
                    color = LocalAppColors.current.shimmerBackground,
                ).shimmer(),
        )
        Spacer(modifier = Modifier.size(10.dp))
        Box(
            Modifier
                .width(130.dp)
                .height(18.dp)
                .clip(lineShape)
                .background(
                    color = LocalAppColors.current.shimmerBackground,
                ).shimmer(),
        )
        Spacer(modifier = Modifier.size(10.dp))
        Box(
            Modifier
                .width(130.dp)
                .height(18.dp)
                .clip(lineShape)
                .background(
                    color = LocalAppColors.current.shimmerBackground,
                ).shimmer(),
        )
    }
}

@Composable
fun QuickPicksShimmerItem() {
    val isAndroid = getPlatform() == Platform.Android
    val thumbShape = if (isAndroid) SoiShapes.small else RoundedCornerShape(10)
    val lineShape = if (isAndroid) SoiShapes.small else RoundedCornerShape(10)
    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier =
            Modifier
                .fillMaxWidth()
                .height(if (isAndroid) 56.dp else 70.dp)
                .padding(
                    horizontal = if (isAndroid) 8.dp else 10.dp,
                    vertical = if (isAndroid) 6.dp else 10.dp,
                ),
    ) {
        Box(
            Modifier
                .size(if (isAndroid) 44.dp else 50.dp)
                .clip(thumbShape)
                .background(LocalAppColors.current.shimmerBackground)
                .shimmer(),
        )
        Column(
            Modifier
                .weight(1f)
                .padding(start = if (isAndroid) 12.dp else 10.dp)
                .wrapContentHeight(align = Alignment.CenterVertically)
                .align(Alignment.CenterVertically),
        ) {
            Box(
                Modifier
                    .then(if (isAndroid) Modifier.fillMaxWidth(0.72f) else Modifier.width(300.dp))
                    .height(if (isAndroid) 16.dp else 21.dp)
                    .clip(lineShape)
                    .background(LocalAppColors.current.shimmerBackground)
                    .shimmer(),
            )
            Spacer(modifier = Modifier.height(if (isAndroid) 6.dp else 3.dp))
            Box(
                Modifier
                    .then(if (isAndroid) Modifier.fillMaxWidth(0.50f) else Modifier.width(260.dp))
                    .height(if (isAndroid) 13.dp else 21.dp)
                    .clip(lineShape)
                    .background(LocalAppColors.current.shimmerBackground)
                    .shimmer(),
            )
        }
    }
}

@Composable
fun QuickPicksShimmer() {
    val isAndroid = getPlatform() == Platform.Android
    val headerShape = if (isAndroid) SoiShapes.small else RoundedCornerShape(10)
    Column {
        Box(
            Modifier
                .padding(vertical = 8.dp)
                .width(150.dp)
                .height(20.dp)
                .clip(headerShape)
                .background(color = LocalAppColors.current.shimmerBackground)
                .shimmer(),
        )
        LazyColumn(userScrollEnabled = false) {
            items(4) {
                QuickPicksShimmerItem()
            }
        }
    }
}

@Composable
fun HomeShimmer() {
    val isAndroid = getPlatform() == Platform.Android
    val shimmerColor = LocalAppColors.current.shimmerBackground
    Column(
        Modifier.padding(horizontal = 15.dp),
    ) {
        if (isAndroid) {
            // Subtle editorial header skeleton matching HomeEditorialHeader to avoid jump on load.
            Column(
                modifier =
                    Modifier
                        .fillMaxWidth()
                        .padding(top = 4.dp, bottom = 12.dp),
            ) {
                Box(
                    Modifier
                        .fillMaxWidth(0.56f)
                        .height(26.dp)
                        .clip(SoiShapes.small)
                        .background(shimmerColor)
                        .shimmer(),
                )
                Spacer(modifier = Modifier.height(6.dp))
                Box(
                    Modifier
                        .fillMaxWidth(0.72f)
                        .height(14.dp)
                        .clip(SoiShapes.small)
                        .background(shimmerColor)
                        .shimmer(),
                )
                Spacer(modifier = Modifier.height(12.dp))
                Box(
                    Modifier
                        .fillMaxWidth()
                        .height(44.dp)
                        .clip(SoiShapes.full)
                        .background(shimmerColor)
                        .shimmer(),
                )
            }
        }
        QuickPicksShimmer()
        LazyColumn(userScrollEnabled = false) {
            items(10) {
                HomeItemShimmer()
            }
        }
    }
}

@Composable
fun ShimmerSearchItem() {
    Row(
        modifier = Modifier
            .padding(vertical = 8.dp, horizontal = 16.dp)
            .wrapContentHeight(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Thumbnail shimmer
        Box(
            modifier = Modifier
                .size(56.dp)
                .clip(RoundedCornerShape(4.dp))
                .background(LocalAppColors.current.shimmerBackground)
                .shimmer()
        )

        Spacer(modifier = Modifier.width(12.dp))

        // Text content shimmer
        Column {
            Box(
                modifier = Modifier
                    .width(200.dp)
                    .height(16.dp)
                    .clip(RoundedCornerShape(4.dp))
                    .background(LocalAppColors.current.shimmerBackground)
                    .shimmer()
            )

            Spacer(modifier = Modifier.height(8.dp))

            Box(
                modifier = Modifier
                    .width(150.dp)
                    .height(14.dp)
                    .clip(RoundedCornerShape(4.dp))
                    .background(LocalAppColors.current.shimmerBackground)
                    .shimmer()
            )

            Spacer(modifier = Modifier.height(8.dp))

            Box(
                modifier = Modifier
                    .width(80.dp)
                    .height(12.dp)
                    .clip(RoundedCornerShape(4.dp))
                    .background(LocalAppColors.current.shimmerBackground)
                    .shimmer()
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun ShimmerSearchItemPreview() {
    ShimmerSearchItem()
}

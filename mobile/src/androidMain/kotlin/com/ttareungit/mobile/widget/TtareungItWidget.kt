package com.ttareungit.mobile.widget

import android.content.Context
import android.content.Intent
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.glance.GlanceId
import androidx.glance.GlanceModifier
import androidx.glance.GlanceTheme
import androidx.glance.action.actionStartActivity
import androidx.glance.action.clickable
import androidx.glance.appwidget.GlanceAppWidget
import androidx.glance.appwidget.provideContent
import androidx.glance.background
import androidx.glance.layout.*
import androidx.glance.text.Text
import androidx.glance.text.TextAlign
import androidx.glance.text.TextStyle
import androidx.glance.unit.ColorProvider
import com.ttareungit.mobile.MainActivity
import com.ttareungit.mobile.data.api.ApiClient
import com.ttareungit.mobile.data.repository.BikeStationRepository

class TtareungItWidget : GlanceAppWidget() {

    override suspend fun provideGlance(context: Context, id: GlanceId) {
        val repository = BikeStationRepository(ApiClient())

        provideContent {
            GlanceTheme {
                TtareungItWidgetContent(repository = repository)
            }
        }
    }
}

@Composable
private fun TtareungItWidgetContent(repository: BikeStationRepository) {
    Column(
        modifier = GlanceModifier
            .fillMaxSize()
            .background(ColorProvider(Color.White))
            .padding(16.dp)
            .clickable(actionStartActivity<MainActivity>()),
        verticalAlignment = Alignment.Top,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "🚲 따릉이 위젯",
            style = TextStyle(
                fontSize = 16.sp,
                color = ColorProvider(Color.Black)
            ),
            modifier = GlanceModifier.fillMaxWidth(),
        )

        Spacer(modifier = GlanceModifier.height(8.dp))

        // 실제 구현에서는 repository를 사용해서 데이터를 가져와야 합니다
        // 지금은 샘플 데이터로 표시
        BikeStationItem(
            stationName = "종로3가역 3번출구 앞",
            bikeCount = 5
        )

        Spacer(modifier = GlanceModifier.height(4.dp))

        BikeStationItem(
            stationName = "을지로3가역 1번출구 앞",
            bikeCount = 0
        )

        Spacer(modifier = GlanceModifier.height(4.dp))

        BikeStationItem(
            stationName = "명동역 5번출구 앞",
            bikeCount = 12
        )

        Spacer(modifier = GlanceModifier.height(8.dp))

        Text(
            text = "터치해서 새로고침",
            style = TextStyle(
                fontSize = 12.sp,
                color = ColorProvider(Color.Gray)
            )
        )
    }
}

@Composable
private fun BikeStationItem(
    stationName: String,
    bikeCount: Int
) {
    Row(
        modifier = GlanceModifier
            .fillMaxWidth()
            .background(
                ColorProvider(
                    if (bikeCount > 0) Color(0xFFE3F2FD) else Color(0xFFFFEBEE)
                )
            )
            .padding(8.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = stationName,
            style = TextStyle(
                fontSize = 12.sp,
                color = ColorProvider(Color.Black)
            ),
            modifier = GlanceModifier.defaultWeight()
        )

        Text(
            text = "${bikeCount}대",
            style = TextStyle(
                fontSize = 14.sp,
                color = ColorProvider(
                    if (bikeCount > 0) Color(0xFF1976D2) else Color(0xFFD32F2F)
                )
            )
        )
    }
}
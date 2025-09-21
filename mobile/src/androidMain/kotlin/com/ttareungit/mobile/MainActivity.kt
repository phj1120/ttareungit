package com.ttareungit.mobile

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.ttareungit.mobile.data.api.ApiClient
import com.ttareungit.mobile.data.model.FavoriteStation
import com.ttareungit.mobile.data.repository.BikeStationRepository
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme {
                TtareungItApp()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TtareungItApp() {
    val repository = remember { BikeStationRepository(ApiClient()) }
    var favoriteStations by remember { mutableStateOf<List<FavoriteStation>>(emptyList()) }
    var isLoading by remember { mutableStateOf(false) }
    var errorMessage by remember { mutableStateOf<String?>(null) }
    val scope = rememberCoroutineScope()

    fun loadFavoriteStations(userId: Long = 1) {
        scope.launch {
            isLoading = true
            repository.getCurrentTimeFavoriteStations(userId)
                .onSuccess { stations ->
                    favoriteStations = stations
                    errorMessage = null
                }
                .onFailure { error ->
                    errorMessage = error.message
                }
            isLoading = false
        }
    }

    LaunchedEffect(Unit) {
        loadFavoriteStations()
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("따릉이 위젯") },
                actions = {
                    IconButton(onClick = { loadFavoriteStations() }) {
                        Text("🔄")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {
            when {
                isLoading -> {
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator()
                    }
                }

                errorMessage != null -> {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.errorContainer)
                    ) {
                        Text(
                            text = "오류: $errorMessage",
                            modifier = Modifier.padding(16.dp),
                            color = MaterialTheme.colorScheme.onErrorContainer
                        )
                    }
                }

                favoriteStations.isEmpty() -> {
                    Card(modifier = Modifier.fillMaxWidth()) {
                        Text(
                            text = "즐겨찾기한 보관소가 없습니다.",
                            modifier = Modifier.padding(16.dp)
                        )
                    }
                }

                else -> {
                    LazyColumn(
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        items(favoriteStations) { station ->
                            FavoriteStationCard(station = station)
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun FavoriteStationCard(station: FavoriteStation) {
    Card(
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = station.stationName,
                    style = MaterialTheme.typography.titleMedium
                )

                station.bikeCount?.let { count ->
                    Card(
                        colors = CardDefaults.cardColors(
                            containerColor = if (count > 0)
                                MaterialTheme.colorScheme.primaryContainer
                            else
                                MaterialTheme.colorScheme.errorContainer
                        )
                    ) {
                        Text(
                            text = "${count}대",
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 4.dp),
                            style = MaterialTheme.typography.labelLarge
                        )
                    }
                }
            }

            if (station.startTime != null && station.endTime != null) {
                Text(
                    text = "표시 시간: ${station.startTime} - ${station.endTime}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}
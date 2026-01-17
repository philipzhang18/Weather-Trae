package com.example.weatherapp.ui.screen

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.weatherapp.R
import com.example.weatherapp.data.model.City
import com.example.weatherapp.data.model.WeatherResponse
import com.example.weatherapp.ui.utils.WeatherUtils
import com.example.weatherapp.ui.viewmodel.WeatherViewModel
import com.example.weatherapp.ui.viewmodel.WeatherState
import com.google.accompanist.swiperefresh.SwipeRefresh
import com.google.accompanist.swiperefresh.rememberSwipeRefreshState

@OptIn(ExperimentalMaterialApi::class)
@Composable
fun MainScreen(viewModel: WeatherViewModel) {
    val weatherState by viewModel.weatherState.collectAsState()
    val selectedCity by viewModel.selectedCity.collectAsState()
    val isRefreshing by viewModel.isRefreshing.collectAsState()
    val searchQuery by viewModel.searchQuery.collectAsState()
    val searchResults by viewModel.searchResults.collectAsState()
    
    var showCitySearch by remember { mutableStateOf(false) }
    var selectedDayIndex by remember { mutableStateOf<Int?>(null) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.clickable { showCitySearch = true }
                    ) {
                        Text(text = selectedCity.name)
                        Icon(Icons.Default.ArrowDropDown, contentDescription = null)
                    }
                },
                actions = {
                    IconButton(onClick = { viewModel.refresh() }) {
                        Icon(Icons.Default.Refresh, contentDescription = "刷新")
                    }
                }
            )
        }
    ) { paddingValues ->
        Box(modifier = Modifier.fillMaxSize().padding(paddingValues)) {
            SwipeRefresh(
                state = rememberSwipeRefreshState(isRefreshing),
                onRefresh = { viewModel.refresh() }
            ) {
                when (val state = weatherState) {
                    is WeatherState.Loading -> LoadingView()
                    is WeatherState.Error -> ErrorView(state.message) { viewModel.loadWeather() }
                    is WeatherState.Success -> {
                        val data = state.weatherResponse
                        WeatherContentView(
                            data = data,
                            onDayClick = { selectedDayIndex = it }
                        )
                    }
                }
            }

            if (showCitySearch) {
                CitySearchOverlay(
                    query = searchQuery,
                    results = searchResults,
                    onQueryChange = { viewModel.onSearchQueryChange(it) },
                    onCitySelect = {
                        viewModel.selectCity(it)
                        showCitySearch = false
                    },
                    onClose = { showCitySearch = false }
                )
            }

            selectedDayIndex?.let { index ->
                val state = weatherState
                if (state is WeatherState.Success) {
                    HourlyDetailDialog(
                        data = state.weatherResponse,
                        dayIndex = index,
                        onClose = { selectedDayIndex = null }
                    )
                }
            }
        }
    }
}

@Composable
fun WeatherContentView(data: WeatherResponse, onDayClick: (Int) -> Unit) {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        // 预警信息
        val alert = WeatherUtils.getAlertLevel(data.current_weather.weathercode)
        if (alert.isNotEmpty()) {
            item {
                AlertCard(alert, data.current_weather.time)
            }
        }

        // 当前天气
        item { CurrentWeatherCard(data) }

        // 24小时预报 (横向列表)
        item {
            Text("24小时预报", style = MaterialTheme.typography.h6)
            Spacer(Modifier.height(8.dp))
            HourlyForecastRow(data)
        }

        // 7天预报
        item {
            Text("7天预报", style = MaterialTheme.typography.h6)
        }
        items(data.daily.time.indices.toList()) { index ->
            DailyForecastItem(data, index) { onDayClick(index) }
        }
    }
}

@Composable
fun AlertCard(level: String, time: String) {
    Card(
        backgroundColor = Color(0xFFFFEBEE),
        shape = RoundedCornerShape(8.dp),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(Icons.Default.Warning, contentDescription = null, tint = Color.Red)
            Spacer(Modifier.width(8.dp))
            Column {
                Text(level, color = Color.Red, fontWeight = FontWeight.Bold)
                Text("发布时间: ${WeatherUtils.formatTime(time)}", fontSize = 12.sp)
            }
        }
    }
}

@Composable
fun CurrentWeatherCard(data: WeatherResponse) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        elevation = 4.dp
    ) {
        Column(Modifier.padding(24.dp), horizontalAlignment = Alignment.CenterHorizontally) {
            WeatherUtils.WeatherIcon(data.current_weather.weathercode, Modifier.size(64.dp))
            Text(
                text = "${data.current_weather.temperature.toInt()}°C",
                style = MaterialTheme.typography.h2
            )
            Text(
                text = WeatherUtils.getWeatherDescription(data.current_weather.weathercode),
                style = MaterialTheme.typography.h6
            )
            Spacer(Modifier.height(16.dp))
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceEvenly) {
                WeatherInfoItem("体感", "${data.hourly.apparent_temperature.first().toInt()}°")
                WeatherInfoItem("风速", "${data.current_weather.windspeed}km/h")
                WeatherInfoItem("湿度", "${data.hourly.relativehumidity_2m.first().toInt()}%")
            }
        }
    }
}

@Composable
fun HourlyForecastRow(data: WeatherResponse) {
    LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
        items(24) { i ->
            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                Text(WeatherUtils.formatTime(data.hourly.time[i]), fontSize = 12.sp)
                WeatherUtils.WeatherIcon(data.current_weather.weathercode, Modifier.size(32.dp))
                Text("${data.hourly.temperature_2m[i].toInt()}°")
            }
        }
    }
}

@Composable
fun DailyForecastItem(data: WeatherResponse, index: Int, onClick: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth().clickable { onClick() },
        shape = RoundedCornerShape(8.dp),
        elevation = 2.dp
    ) {
        Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Text(data.daily.time[index].substring(5), Modifier.weight(1f))
            WeatherUtils.WeatherIcon(data.daily.weathercode[index], Modifier.size(32.dp))
            Spacer(Modifier.width(8.dp))
            Text("${data.daily.temperature_2m_max[index].toInt()}° / ${data.daily.temperature_2m_min[index].toInt()}°")
            Spacer(Modifier.width(8.dp))
            Icon(Icons.Default.ChevronRight, contentDescription = null)
        }
    }
}

@OptIn(ExperimentalMaterialApi::class)
@Composable
fun CitySearchOverlay(
    query: String,
    results: List<City>,
    onQueryChange: (String) -> Unit,
    onCitySelect: (City) -> Unit,
    onClose: () -> Unit
) {
    Surface(Modifier.fillMaxSize(), color = MaterialTheme.colors.background) {
        Column(Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                IconButton(onClick = onClose) { Icon(Icons.Default.Close, null) }
                TextField(
                    value = query,
                    onValueChange = onQueryChange,
                    modifier = Modifier.fillMaxWidth(),
                    placeholder = { Text("搜索城市...") },
                    leadingIcon = { Icon(Icons.Default.Search, null) }
                )
            }
            LazyColumn {
                items(results) { city ->
                    ListItem(
                        modifier = Modifier.clickable { onCitySelect(city) },
                        text = { Text(city.name) },
                        secondaryText = { Text("经度: ${city.latitude}, 纬度: ${city.longitude}") }
                    )
                }
            }
        }
    }
}

@Composable
fun HourlyDetailDialog(data: WeatherResponse, dayIndex: Int, onClose: () -> Unit) {
    AlertDialog(
        onDismissRequest = onClose,
        title = { Text("${data.daily.time[dayIndex]} 详情") },
        text = {
            Column {
                Text("降水概率: ${data.daily.precipitation_probability_max[dayIndex]}%")
            }
        },
        confirmButton = { TextButton(onClick = onClose) { Text("确定") } }
    )
}

@Composable
fun WeatherInfoItem(label: String, value: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(label, fontSize = 12.sp, color = Color.Gray)
        Text(value, fontWeight = FontWeight.Bold)
    }
}

@Composable
fun LoadingView() {
    Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
        CircularProgressIndicator()
    }
}

@Composable
fun ErrorView(message: String, onRetry: () -> Unit) {
    Column(Modifier.fillMaxSize(), verticalArrangement = Arrangement.Center, horizontalAlignment = Alignment.CenterHorizontally) {
        Text(message, color = Color.Red)
        Button(onClick = onRetry) { Text("重试") }
    }
}

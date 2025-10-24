package com.example.map

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// --- 실제 UI를 그리는 부분 ---
@Composable
fun MapScreen(modifier: Modifier = Modifier) {
    // Scaffold를 사용해 상단바와 본문(content)을 명확하게 분리합니다.
    Scaffold(
        topBar = { MapTopAppBar() }, // 상단바 UI
        modifier = modifier.fillMaxSize()
    ) { innerPadding ->
        // 본문 내용 (지도, 정보창 등)
        // it.calculateTopPadding() 만큼 상단바 높이를 제외하고 아래에 배치됩니다.
        Box(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .background(Color(0xFFE8F5F4)) // 지도 대신 임시 배경색
        ) {
            // "현재 위치 기준" 칩
            CurrentLocationChip(
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .padding(16.dp)
            )

            // 지도 위의 약국 정보 아이템 (예시 1개)
            MapPharmacyItem(
                modifier = Modifier.align(Alignment.Center) // 중앙에 배치 (위치는 나중에 실제 좌표로 계산)
            )

            // TODO: 여기에 실제 지도와 다른 위치 아이템들을 추가해야 합니다.
            // 예시: GoogleMap(), 다른 MapPharmacyItem() 등
        }
    }
}

// --- 상단바 UI ---
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MapTopAppBar() {
    // CenterAlignedTopAppBar를 사용하면 제목("지도")을 쉽게 가운데 정렬할 수 있습니다.
    CenterAlignedTopAppBar(
        title = {
            Text(
                "지도",
                fontWeight = FontWeight.Bold,
                fontSize = 18.sp
            )
        },
        // 뒤로가기 버튼 등 (피그마 디자인에는 화살표가 있습니다)
        navigationIcon = {
            IconButton(onClick = { /* TODO: 뒤로가기 동작 */ }) {
                Icon(
                    painter = painterResource(id = R.drawable.ic_arrow_back), // 뒤로가기 아이콘 필요
                    contentDescription = "뒤로가기"
                )
            }
        },
        // 병원, 약국 선택 칩
        actions = {
            var selectedChip by remember { mutableStateOf("병원") }
            Row {
                FilterChip(
                    selected = selectedChip == "병원",
                    onClick = { selectedChip = "병원" },
                    label = { Text("병원") },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = Color(0xFF6AE0D9),
                        selectedLabelColor = Color.White
                    ),
                    modifier = Modifier.padding(end = 8.dp)
                )
                FilterChip(
                    selected = selectedChip == "약국",
                    onClick = { selectedChip = "약국" },
                    label = { Text("약국") },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = Color(0xFF6AE0D9),
                        selectedLabelColor = Color.White
                    )
                )
            }
        },
        // 상단바 배경색
        colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
            containerColor = Color(0xFFB5E5E1).copy(alpha = 0.36f)
        )
    )
}

// --- "현재 위치 기준" 칩 UI ---
@Composable
fun CurrentLocationChip(modifier: Modifier = Modifier) {
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(50), // 둥근 모서리
        color = Color.White,
        shadowElevation = 4.dp // 그림자 효과
    ) {
        Text(
            text = "현재 위치 기준",
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
            fontSize = 14.sp,
            color = Color(0xFF4A5565)
        )
    }
}

// --- 지도 위의 약국 정보 아이템 UI ---
@Composable
fun MapPharmacyItem(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // 위치 아이콘
        Box(
            modifier = Modifier
                .size(56.dp)
                .clip(RoundedCornerShape(50))
                .background(Color.White),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                painter = painterResource(id = R.drawable.icon),
                contentDescription = "위치 아이콘",
                modifier = Modifier.size(32.dp),
                tint = Color(0xFF6AE0D9)
            )
        }
        Spacer(modifier = Modifier.height(4.dp))
        // 약국 정보 컨테이너
        Surface(
            shape = RoundedCornerShape(50),
            color = Color.White,
            shadowElevation = 4.dp
        ) {
            Column(
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "ㅇㅇㅇ 병원", // 실제로는 파라미터로 받아야 함
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF3B566E)
                )
                Text(
                    text = "내기준 111m", // 실제로는 파라미터로 받아야 함
                    fontSize = 12.sp,
                    color = Color(0xFF6F8BA4)
                )
            }
        }
    }
}



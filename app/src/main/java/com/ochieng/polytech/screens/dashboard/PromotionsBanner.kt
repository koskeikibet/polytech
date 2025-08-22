package com.ochieng.polytech.screens.dashboard

import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.snapping.rememberSnapFlingBehavior
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay

@Composable
fun PromotionsBanner() {
    val promotions = listOf(
        "Enjoy discounted transaction fees this month!",
        "Refer a member and get amazing bonus!",
        "Enjoy discounted transaction when you pay loan on time!"
    )

    var scrollIndex by remember { mutableIntStateOf(0) }
    val pagerState = rememberLazyListState()

    LaunchedEffect(Unit) {
        while (true) {
            delay(5000)
            scrollIndex = (scrollIndex + 1) % promotions.size
            pagerState.animateScrollToItem(scrollIndex)
        }
    }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .height(160.dp)
    ) {
        LazyRow(
            state = pagerState,
            modifier = Modifier
                .fillMaxWidth()
                .height(160.dp),
            userScrollEnabled = true,
            flingBehavior = rememberSnapFlingBehavior(lazyListState = pagerState)
        ) {
            items(promotions.size) { index ->
                if (index == scrollIndex) {
                    PromotionCard(promotions[index])
                }
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center
        ) {
            promotions.indices.forEach { index ->
                Box(
                    modifier = Modifier
                        .size(if (index == scrollIndex) 12.dp else 8.dp)
                        .padding(4.dp)
                        .background(
                            if (index == scrollIndex) Color.Black else Color.Gray,
                            shape = RoundedCornerShape(50)
                        )
                )
            }
        }
    }
}

@Composable
fun PromotionCard(promotionText: String) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(120.dp)
            .padding(start = 16.dp, end = 16.dp),
        colors = CardDefaults.cardColors(containerColor = Color(0xFFF4DFFF)),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = promotionText,
                color = Color.Black,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(6.dp))
            Button(
                onClick = { },
                modifier = Modifier.height(40.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Color.White)
            ) {
                Text("Learn More", color = Color.Black, fontSize = 14.sp)
            }
        }
    }
}

package com.example.activitypractice

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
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
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            // 아래에 만든 함수를 여기서 불러오면 실제 실행 화면도 똑같이 나옵니다
            ProfileScreen()
        }
    }
}

// class MainActivity 바깥쪽(닫는 중괄호 '}' 아래)에 작성해야 합니다!
@Preview(showBackground = true)
@Composable
fun ProfileScreen() {

    Column(
        modifier = Modifier.fillMaxWidth().padding(16.dp)
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(180.dp)
                .background(Color.LightGray),
            contentAlignment = Alignment.Center
        ) {
            Text("썸네일")
            Text("12:34", modifier = Modifier.align(Alignment.BottomEnd).padding(8.dp))
        }
        Spacer(Modifier.height(12.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
            //horizontalArrangement = Arrangement.Center
        ) {
            Box(
                modifier = Modifier
                    .size(40.dp)
                    .background(Color.Gray),
                contentAlignment = Alignment.Center
            ) {
                Text("채널")
            }
            Spacer(Modifier.width(12.dp))

            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text("Compose 기초 완전 정복")
                Spacer(Modifier.height(4.dp))

                Text("코틀린 개발자 · 조회수 1.2만회")

            }
            Text(":")
        }
    }
}

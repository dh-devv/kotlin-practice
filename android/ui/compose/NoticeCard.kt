package com.example.activitypractice

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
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
        modifier = Modifier
            .fillMaxWidth()
            .padding(20.dp)
            .shadow(6.dp, RoundedCornerShape(16.dp))
            .clip(RoundedCornerShape(16.dp))
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text("오늘의 공지")
        Text("내일은 오전 9시에 시작합니다.")
    }
}

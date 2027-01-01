package com.example.activitypractice

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            // 아래에 만든 함수를 여기서 불러오면 실제 실행 화면도 똑같이 나옵니다
            Hello()
        }
    }
}

// class MainActivity 바깥쪽(닫는 중괄호 '}' 아래)에 작성해야 합니다!
@Preview(showBackground = true)
@Composable
fun Hello() {
    Column(
        modifier = Modifier.fillMaxSize(), // Column을 전체 화면으로 키우기
        // verticalArrangement = Arrangement.spacedBy(12.dp) // 세로 공백을 12dp로 지정한다.

        verticalArrangement = Arrangement.Center, // Column을 세로 중앙에 위치한다.
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text("Hello Kotlin")
        Text("column")

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("test")
            Text("row")
        }
    }

}

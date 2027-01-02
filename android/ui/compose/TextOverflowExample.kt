package com.example.activitypractice

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            // 아래에 만든 함수를 여기서 불러오면 실제 실행 화면도 똑같이 나옵니다
            TextOverflowExample()
        }
    }
}

// class MainActivity 바깥쪽(닫는 중괄호 '}' 아래)에 작성해야 합니다!
@Preview(showBackground = true)
@Composable
fun TextOverflowExample() {

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp)
    ) {
        Text(
            text = "아주 아주 길어서 한 줄에 다 들어가지 않는 공지사항",
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold    // 글자 굵기
        )

        Spacer(Modifier.height(12.dp))

        Text(
            text = "아주 아주 길어서 한 줄에 다 들어가지 않는 공지사항, 아주 아주 길어서 한 줄에 다 들어가지 않는 공지사항",
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            maxLines = 1,       // 최대 라인 수 = 1
            overflow = TextOverflow.Ellipsis    // 한 줄을 넘으면 '...' 으로 표시
        )
    }
}

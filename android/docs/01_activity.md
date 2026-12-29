# Activity
- User Interface, UI 를 담당하는 핵심 컨포넌트
- 앱 화면을 구성하고 관리하는 기본 단위이다.

## 예시
- 로그인 화면, 메인 화면, 설정 화면 등이 각각 별도의 액티비티일 수 있다.

## 구조
- AndroidManifest.xml 파일의 <activity> 태그를 통해 선언되어야 한다.

## 주요 메서드
- onCreate() : 액티비티 처음 생성, UI 초기화 및 변수 설정
- onStart() : 사용자에게 보이기 시작할 때 호출
- onResume() : 사용자와 상호작용할 준비가 되었을 때 호출
- onPause() : 다른 액티비티가 앞에 나타나거나 포커스가 이동할 때 호출
- onStop() : 더 이상 사용자에게 보이지않을 때 호출
- onDestroy() : 액티비티 종료 및 제거될 때 호출

```kotlin
class MainActivity: AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        Log.d("ActivityLifecycle", "onCreate called")
    }
}
```
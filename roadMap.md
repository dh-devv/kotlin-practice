# Kotlin & Android 대회 준비 학습 목록

> 목표: 2027년 모바일 앱 개발 기능경기대회 입상
>
> 개발 환경: Kotlin + Android Studio + Jetpack Compose
>
> 교재: 안드로이드 앱 프로그래밍 with 코틀린
>
> 학습 원칙: 모든 문법을 암기하는 것이 아니라, 필수 개념을 직접 활용할 수 있고 응용 개념을 이해할 수 있는 수준을 목표로 한다.

---

## A. 필수 학습 개념

**목표: 원리를 이해하고 직접 코드를 작성할 수 있는 수준**

### 1. 변수 및 데이터 타입

- [✔] 변수 선언 (`val`, `var`)
- [✔] 불변 변수와 가변 변수의 차이
- [✔] 기본 데이터 타입 (Int, Long, Double, Float, Boolean, Char)
- [✔] 문자열 (String)
- [ ] 문자열 템플릿
- [ ] Nullable 타입 (`?`)
- [ ] Null 처리 기초 (`?.`, `?:`, `!!`)

### 2. 연산자 및 제어

- [✔] 산술 연산자
- [✔] 비교 연산자
- [✔] 논리 연산자
- [✔] 할당 연산자
- [✔] 증감 연산자
- [✔] 조건문 (`if`, `else`)
- [✔] `when`
- [✔] 반복문 (`for`, `while`)
- [✔] 반복문 제어 (`break`, `continue`)

### 3. 컬렉션

- [ ] Array 기본 사용
- [✔] List와 MutableList의 차이
- [✔] 데이터 추가, 조회, 수정, 삭제 (CRUD)
- [ ] Map과 MutableMap
- [ ] Key와 Value의 관계
- [ ] Set의 기본 개념과 중복 제거

### 4. 함수

- [✔] 기본 함수 선언
- [✔] 함수 호출
- [✔] 매개변수
- [✔] 반환값
- [✔] 반환 타입
- [ ] 단일 표현식 함수
- [ ] 기본값 매개변수
- [ ] 이름 지정 인자
- [ ] 함수 오버로딩 기초

### 5. 클래스와 객체지향

- [✔] 클래스와 객체의 개념
- [ ] 프로퍼티와 메서드
- [ ] 생성자 기초
- [ ] `this` 키워드
- [ ] `data class`
- [ ] `object`
- [ ] `enum class`
- [ ] `interface`
- [ ] `override`
- [ ] 캡슐화 기초
- [ ] 상속과 다형성의 기본 개념

### 6. Android 프로젝트 구성

- [ ] Android Studio 프로젝트 생성
- [ ] 프로젝트 기본 디렉터리 구조
- [ ] Kotlin 파일과 패키지 구조
- [ ] Gradle의 기본 역할
- [ ] `build.gradle.kts`의 기본 구조
- [ ] 앱 실행 및 빌드 과정 이해

### 7. Jetpack Compose 기초

- [ ] `@Composable`
- [ ] 컴포저블 함수 작성
- [ ] 컴포저블 함수의 역할
- [ ] UI 구성 방식 이해
- [ ] 선언형 UI의 기본 개념

### 8. 상태 관리

- [ ] `remember`
- [ ] `mutableStateOf`
- [ ] `MutableState`
- [ ] 상태 변경에 따른 UI 갱신
- [ ] `State Hoisting` (상태 호이스팅)
- [ ] UI 상태와 이벤트의 관계

### 9. Compose 컴포넌트

- [ ] `Text`
- [ ] `Button`
- [ ] `TextField`
- [ ] `OutlinedTextField`
- [ ] `Image`
- [ ] `Icon`
- [ ] `Checkbox`
- [ ] `RadioButton`
- [ ] `Switch`
- [ ] `AlertDialog`

### 10. Modifier

- [ ] `Modifier`
- [ ] `fillMaxSize()`
- [ ] `fillMaxWidth()`
- [ ] `wrapContentSize()`
- [ ] `size()`
- [ ] `padding()`
- [ ] `background()`
- [ ] `border()`
- [ ] `aspectRatio()`
- [ ] `align()`

### 11. 레이아웃

- [ ] `Column`
- [ ] `Row`
- [ ] `Box`
- [ ] `LazyColumn`
- [ ] `LazyRow`
- [ ] 정렬과 배치
- [ ] 간격과 여백
- [ ] 스크롤 가능한 UI 구현

### 12. 화면 전환

- [ ] 화면 이동의 기본 개념
- [ ] Navigation Compose 기초
- [ ] 화면 간 데이터 전달
- [ ] 뒤로 가기 처리

### 13. 데이터 처리

- [ ] UI와 데이터의 관계
- [ ] 입력값 처리
- [ ] 데이터 추가, 조회, 수정, 삭제
- [ ] 기본적인 데이터 저장 방식 이해
- [ ] 간단한 로컬 데이터 저장 구현

### 14. 테스트

- [ ] 테스트의 목적
- [ ] 요구사항 기반 테스트
- [ ] 정상 입력 테스트
- [ ] 잘못된 입력 테스트
- [ ] 경계값 테스트
- [ ] 기능별 테스트 케이스 작성
- [ ] UI 테스트 기초
- [ ] 오류 수정 및 재검증

---

## B. 중요 개념

**목표: 개념을 이해하고 코드를 읽을 수 있으며, 간단한 활용이 가능한 수준**

### 1. Kotlin 문법 응용

- [ ] `lateinit`
- [ ] 범위 연산자 (`..`, `until`, `downTo`)
- [ ] 멤버 연산자 (`in`)
- [ ] 타입 검사 (`is`)
- [ ] 안전한 타입 캐스팅 (`as?`)
- [ ] `Sequence`의 기본 개념
- [ ] 람다 함수 기본 문법
- [ ] 트레일링 람다
- [ ] 확장 함수
- [ ] 고차 함수
- [ ] 지역 함수
- [ ] 스코프 함수 (`let`, `run`, `with`, `apply`, `also`)
- [ ] 제네릭 함수의 기본 개념

### 2. 클래스 응용

- [ ] 초기화 블록 (`init`)
- [ ] 보조 생성자
- [ ] `companion object`
- [ ] 중첩 클래스 (`nested class`)
- [ ] `sealed class`
- [ ] 추상 클래스 (`abstract`)
- [ ] 상속 구조의 기본 이해
- [ ] 인터페이스와 추상 클래스의 차이

### 3. Android 구성 요소

- [ ] Activity의 역할
- [ ] Service의 역할
- [ ] Broadcast Receiver의 역할
- [ ] Content Provider의 역할
- [ ] Android 앱의 기본 생명주기 개념

### 4. Compose 상태 관리 응용

- [ ] `rememberSaveable`
- [ ] `ViewModel`
- [ ] `DerivedState`
- [ ] `LaunchedEffect`
- [ ] UI 상태와 비즈니스 로직 분리
- [ ] ViewModel을 이용한 상태 관리 기초

### 5. Compose 응용 컴포넌트

- [ ] Dropdown Menu
- [ ] Dialog 응용
- [ ] Surface
- [ ] Scaffold
- [ ] Slot API
- [ ] 컴포넌트 재사용

### 6. Modifier 응용

- [ ] `graphicsLayer`
- [ ] `animateContentSize()`
- [ ] 기본적인 애니메이션 Modifier
- [ ] Modifier 적용 순서에 따른 차이

### 7. Android 데이터 관리

- [ ] 로컬 데이터베이스의 역할
- [ ] Room의 기본 개념
- [ ] Entity
- [ ] DAO
- [ ] Repository
- [ ] 데이터 계층과 UI 계층의 분리

### 8. 비동기 프로그래밍

- [ ] 코루틴과 스레드의 기본 차이
- [ ] `suspend` 키워드
- [ ] `launch`
- [ ] `async`
- [ ] `runBlocking`
- [ ] `withContext`
- [ ] CoroutineScope의 역할
- [ ] 구조화된 동시성의 기본 개념
- [ ] 코루틴 취소의 기본 개념

### 9. Flow

- [ ] Flow의 목적
- [ ] `flow` 빌더
- [ ] `flowOf()`
- [ ] `collect`
- [ ] `map`
- [ ] `filter`
- [ ] `onEach`
- [ ] 기본적인 예외 처리
- [ ] Flow와 일반 컬렉션의 차이

### 10. 앱 아키텍처

- [ ] MVVM 패턴
- [ ] Model, View, ViewModel의 역할
- [ ] UI와 데이터 로직 분리
- [ ] Repository 패턴의 목적
- [ ] 의존성 주입의 기본 개념

---

## 학습 기준

### A 개념

- 원리를 설명할 수 있다.
- 기본 코드를 직접 작성할 수 있다.
- 필요한 상황에서 개념을 활용할 수 있다.
- 오류가 발생하면 직접 원인을 찾아 수정할 수 있다.

### B 개념

- 개념의 목적과 역할을 설명할 수 있다.
- 기본적인 코드를 읽고 이해할 수 있다.
- 간단한 예제를 수정하거나 활용할 수 있다.
- 복잡한 문법은 필요할 때 찾아서 사용할 수 있다.

**중요: A와 B를 모두 Kotlin 기초 단계에서 완벽하게 끝낼 필요는 없다. Android 개발에 진입한 뒤 실제 앱 구현과 함께 B 개념을 학습한다.**

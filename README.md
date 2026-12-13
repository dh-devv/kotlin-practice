# Kotlin Practice

Kotlin 문법의 기초부터 Android 앱 개발까지 학습한 내용을 단계별로 기록하는 저장소입니다. 작은 예제로 개념을 익힌 뒤, Android 프로젝트에 적용하는 것을 목표로 합니다.

## 폴더 구조

```text
.
├── kotlin/
│   ├── 01-basics/                       # hello, 변수, 타입, 연산자, 입출력
│   ├── 02-control-flow-and-functions/   # 조건문, 반복문, 함수
│   ├── 03-object-oriented/              # 클래스, 인터페이스, 상속
│   └── 04-collections-and-null-safety/  # 컬렉션, 널 안정성, 예외 처리
├── android/
│   ├── 01-fundamentals/                 # Android 구성 요소와 생명주기
│   ├── 02-ui-and-navigation/            # UI, 화면 전환, 사용자 입력
│   └── 03-data-and-architecture/        # 데이터 저장, 네트워크, 아키텍처
├── projects/
│   └── android/                         # 완성된 Android 앱 프로젝트
└── README.md
```

각 학습 폴더에는 주제별 `.kt` 파일과 필요한 경우 짧은 설명을 함께 둡니다. Android 앱은 Android Studio에서 생성한 Gradle 프로젝트 단위로 `projects/android/<앱이름>/`에 저장합니다.

## 학습 순서

1. `kotlin/01-basics`에서 기본 문법과 타입을 익힙니다.
2. 제어 흐름과 함수, 객체지향 프로그래밍을 순서대로 학습합니다.
3. 컬렉션과 널 안정성을 익히고 작은 Kotlin 프로그램을 만들어 봅니다.
4. Android 기초와 UI를 학습한 뒤, 데이터 처리와 앱 구조를 다룹니다.
5. 배운 내용을 `projects/android/`의 독립적인 앱 프로젝트로 정리합니다.

## 기록 방법

- 한 파일에는 하나의 개념이나 작은 실습을 담고, 파일명은 주제를 알아보기 쉽게 정합니다.
- 예제에는 실행 결과나 핵심적으로 배운 내용을 간단히 기록합니다.
- Android 앱은 앱별 Gradle 설정과 소스 코드를 함께 보관합니다.

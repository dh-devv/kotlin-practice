# Kotlin Practice

Kotlin 문법의 기초부터 Android 앱 개발까지 학습한 내용을 단계별로 기록하는 저장소입니다. 작은 예제로 개념을 익힌 뒤, Android 프로젝트에 적용하는 것을 목표로 합니다.

## 폴더 구조

```text
.
├── kotlin/
│   ├── basics/        # 기본 문법, 변수, 타입
│   ├── functions/     # 함수 선언, 매개변수, 반환값
│   ├── control-flow/  # 조건문과 반복문
│   ├── collections/   # 리스트, 맵 등 컬렉션
│   ├── null-safety/   # 널 안정성
│   └── oop/           # 클래스, 인터페이스, 상속
├── android/
│   ├── basics/  # Android 구성 요소와 생명주기
│   ├── ui/      # 화면, 탐색, 사용자 입력
│   └── data/    # 데이터 저장, 네트워크, 앱 구조
├── projects/
│   └── android/  # 완성된 Android 앱 프로젝트
├── build/        # 로컬 컴파일 산출물(.jar, Git 제외)
└── README.md
```

각 학습 폴더에는 주제별 `.kt` 파일과 필요한 경우 짧은 설명을 둡니다. Android 앱은 Android Studio에서 생성한 Gradle 프로젝트 단위로 `projects/android/<앱이름>/`에 저장합니다.

## 학습 순서

1. `kotlin/basics`에서 기본 문법과 타입을 익힙니다.
2. `kotlin/functions`와 `kotlin/control-flow`에서 함수, 조건문, 반복문을 학습합니다.
3. `kotlin/collections`, `kotlin/null-safety`, `kotlin/oop`에서 주요 언어 기능을 익힙니다.
4. `android/basics`와 `android/ui`를 학습한 뒤, `android/data`에서 데이터 처리와 앱 구조를 다룹니다.
5. 배운 내용을 `projects/android/`의 독립적인 앱 프로젝트로 정리합니다.

## 기록 방법

- 한 파일에는 하나의 개념이나 작은 실습을 담고, 파일명은 주제를 알아보기 쉽게 정합니다.
- 예제에는 실행 결과나 핵심적으로 배운 내용을 간단히 기록합니다.
- 컴파일 산출물(`.jar`)은 학습 소스 폴더와 분리해 `build/`에 둡니다. `.jar` 파일은 Git에서 제외됩니다.
- Android 앱은 앱별 Gradle 설정과 소스 코드를 함께 보관합니다.

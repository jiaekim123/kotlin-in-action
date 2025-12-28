# Chapter 2 - 코틀린 기초 실습 예제

이 디렉토리에는 2장의 모든 주요 개념을 실습할 수 있는 예제 코드가 포함되어 있습니다.

## 📂 예제 파일 목록

### 01_Functions.kt
- 함수 선언 (기본, 표현식 본문, 타입 추론)
- 디폴트 파라미터
- 이름 붙은 인자
- Unit 반환 타입

### 02_Variables.kt
- val (불변 참조) vs var (가변 참조)
- 문자열 템플릿 ($변수, ${표현식})
- 타입 추론

### 03_Classes.kt
- 클래스와 프로퍼티
- 커스텀 getter/setter
- 주 생성자와 초기화 블록
- 부 생성자

### 04_WhenEnum.kt
- enum 클래스 (기본, 프로퍼티/메서드 포함)
- when 표현식
- 스마트 캐스트

### 05_Loops.kt
- while, do-while
- 범위(Range): .., until, downTo, step
- for 루프와 컬렉션 이터레이션
- in으로 범위/컬렉션 검사

### 06_Exceptions.kt
- try-catch-finally
- try를 식으로 사용
- 체크 예외가 없는 코틀린
- Nothing 타입

## 🚀 실행 방법

### IntelliJ IDEA에서 실행
1. 파일을 열고 `main` 함수 옆의 녹색 실행 버튼 클릭
2. 또는 `Ctrl + Shift + F10` (Windows/Linux) / `Cmd + Shift + R` (Mac)

### 커맨드라인에서 실행

```bash
# Kotlin 컴파일러 설치 필요
kotlinc 01_Functions.kt -include-runtime -d 01_Functions.jar
java -jar 01_Functions.jar

# 또는 Kotlin 스크립트로 실행
kotlin 01_Functions.kt
```

## 💡 학습 순서

1. **01_Functions.kt** - 함수 기초부터 시작
2. **02_Variables.kt** - 변수와 문자열 템플릿
3. **03_Classes.kt** - 클래스와 프로퍼티
4. **04_WhenEnum.kt** - 분기문과 스마트 캐스트
5. **05_Loops.kt** - 반복문과 범위
6. **06_Exceptions.kt** - 예외 처리

## 📝 핵심 개념 요약

### 함수
- `fun` 키워드 사용
- 표현식 본문 함수: `fun max(a: Int, b: Int) = if (a > b) a else b`
- 타입 추론 활용

### 변수
- `val` - 불변 (읽기 전용, 재할당 불가)
- `var` - 가변 (재할당 가능)
- 가능하면 `val` 사용 권장

### 문자열 템플릿
- `$변수명` 또는 `${표현식}`
- 예: `"Hello, $name!"`

### 클래스
- 간결한 선언: `class Person(val name: String, var age: Int)`
- 프로퍼티는 자동으로 getter/setter 생성

### when
- Java의 switch보다 강력
- 표현식으로 사용 가능 (값 반환)
- 임의의 객체, 범위 검사 가능

### 범위
- `1..10` - 1부터 10까지 (10 포함)
- `0 until 10` - 0부터 9까지 (10 제외)
- `10 downTo 1` - 10부터 1까지 역순
- `0..10 step 2` - 0, 2, 4, 6, 8, 10

### 예외
- 체크 예외 없음 (throws 선언 불필요)
- try도 표현식으로 사용 가능

## 🎯 실습 과제

각 파일을 실행해보고 다음을 시도해보세요:

1. **01_Functions.kt**: 새로운 함수 추가 (예: 세 수 중 최댓값 구하기)
2. **02_Variables.kt**: 다양한 타입의 변수 선언하고 문자열 템플릿으로 출력
3. **03_Classes.kt**: Student 클래스 만들기 (이름, 학번, 학점)
4. **04_WhenEnum.kt**: 요일(Day) enum 만들고 평일/주말 구분 함수 작성
5. **05_Loops.kt**: 피보나치 수열 출력 (1~100 이하)
6. **06_Exceptions.kt**: 안전한 나눗셈 함수 만들기 (0으로 나누기 방지)

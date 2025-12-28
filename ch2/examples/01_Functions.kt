// 2.1 함수와 변수 - 함수 예제

// 1. 기본 함수
fun max(a: Int, b: Int): Int {
    return if (a > b) a else b
}

// 2. 표현식이 본문인 함수
fun maxSimple(a: Int, b: Int): Int = if (a > b) a else b

// 3. 타입 추론 활용
fun maxEvenSimpler(a: Int, b: Int) = if (a > b) a else b

// 4. Unit 반환 (Java의 void와 유사)
fun printMax(a: Int, b: Int): Unit {
    println("Max of $a and $b is ${max(a, b)}")
}

// Unit은 생략 가능
fun printMaxSimple(a: Int, b: Int) {
    println("Max of $a and $b is ${max(a, b)}")
}

// 5. 디폴트 파라미터
fun greet(name: String, greeting: String = "Hello") {
    println("$greeting, $name!")
}

// 6. 이름 붙은 인자
fun displayInfo(name: String, age: Int, city: String) {
    println("Name: $name, Age: $age, City: $city")
}

fun main() {
    println("=== 함수 예제 ===")

    // 기본 함수 호출
    println("max(10, 20) = ${max(10, 20)}")
    println("maxSimple(5, 3) = ${maxSimple(5, 3)}")

    // Unit 함수 호출
    printMax(15, 25)

    // 디폴트 파라미터
    greet("Kotlin")  // Hello, Kotlin!
    greet("Kotlin", "Hi")  // Hi, Kotlin!

    // 이름 붙은 인자 - 순서 바꿔도 OK
    displayInfo(name = "Alice", age = 30, city = "Seoul")
    displayInfo(age = 25, city = "Busan", name = "Bob")
}

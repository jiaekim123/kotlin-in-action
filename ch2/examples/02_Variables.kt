// 2.1 함수와 변수 - 변수와 문자열 템플릿 예제

fun main() {
    println("=== 변수 선언 ===")

    // val - 불변 참조 (읽기 전용)
    val immutableName = "Kotlin"  // 타입 추론
    val immutableAge: Int = 5     // 타입 명시
    // immutableName = "Java"     // 컴파일 에러!

    println("val name: $immutableName")
    println("val age: $immutableAge")

    // var - 가변 참조
    var mutableLanguage = "Kotlin"
    println("Before: $mutableLanguage")
    mutableLanguage = "Java"
    println("After: $mutableLanguage")

    // val도 객체 내부는 변경 가능
    val languages = mutableListOf("Java")
    println("Before add: $languages")
    languages.add("Kotlin")
    languages.add("Python")
    println("After add: $languages")

    println("\n=== 문자열 템플릿 ===")

    val name = "Kotlin"
    val age = 5

    // 변수 삽입
    println("Hello, $name!")
    println("$name is $age years old")

    // 표현식 삽입
    println("Name length: ${name.length}")
    println("Is old? ${if (age > 3) "Yes" else "No"}")
    println("Next year: ${age + 1}")

    // 복잡한 표현식
    val numbers = listOf(1, 2, 3, 4, 5)
    println("Sum: ${numbers.sum()}")
    println("Average: ${numbers.average()}")

    // $ 문자 자체를 출력하려면
    println("Price: \$100")

    println("\n=== 타입 추론 ===")

    val inferredInt = 42           // Int
    val inferredDouble = 3.14      // Double
    val inferredString = "Hello"   // String
    val inferredBoolean = true     // Boolean

    println("$inferredInt is ${inferredInt::class.simpleName}")
    println("$inferredDouble is ${inferredDouble::class.simpleName}")
    println("$inferredString is ${inferredString::class.simpleName}")
    println("$inferredBoolean is ${inferredBoolean::class.simpleName}")
}

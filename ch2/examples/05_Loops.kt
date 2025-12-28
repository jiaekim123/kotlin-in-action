// 2.4 while과 for 루프

fun main() {
    println("=== while 루프 ===")

    var x = 5
    while (x > 0) {
        print("$x ")
        x--
    }
    println()

    // do-while
    var y = 0
    do {
        print("$y ")
        y++
    } while (y < 5)
    println()

    println("\n=== 범위(Range) ===")

    // 1..10: 1부터 10까지 (10 포함)
    for (i in 1..5) {
        print("$i ")
    }
    println()

    // until: 끝 값 제외
    for (i in 0 until 5) {  // 0..4와 동일
        print("$i ")
    }
    println()

    println("\n=== 역방향과 증가값 ===")

    // downTo: 역방향
    for (i in 10 downTo 1) {
        print("$i ")
    }
    println()

    // step: 증가값 지정
    for (i in 0..10 step 2) {
        print("$i ")
    }
    println()

    // 역방향 + step
    for (i in 100 downTo 1 step 20) {
        print("$i ")
    }
    println()

    println("\n=== 문자 범위 ===")

    for (c in 'A'..'F') {
        print("$c ")
    }
    println()

    for (c in 'Z' downTo 'T') {
        print("$c ")
    }
    println()

    println("\n=== 컬렉션 이터레이션 ===")

    val languages = listOf("Kotlin", "Java", "Python", "JavaScript")

    // 기본 이터레이션
    for (language in languages) {
        println(language)
    }

    // 인덱스와 함께
    for ((index, language) in languages.withIndex()) {
        println("$index: $language")
    }

    println("\n=== 맵 이터레이션 ===")

    val binaryReps = mutableMapOf<Char, String>()

    // 맵 채우기
    for (c in 'A'..'F') {
        val binary = Integer.toBinaryString(c.code)
        binaryReps[c] = binary
    }

    // 맵 이터레이션
    for ((letter, binary) in binaryReps) {
        println("$letter = $binary")
    }

    println("\n=== in으로 범위 검사 ===")

    fun isLetter(c: Char) = c in 'a'..'z' || c in 'A'..'Z'
    fun isNotDigit(c: Char) = c !in '0'..'9'

    println("'q' is letter: ${isLetter('q')}")
    println("'1' is letter: ${isLetter('1')}")
    println("'x' is not digit: ${isNotDigit('x')}")
    println("'5' is not digit: ${isNotDigit('5')}")

    // when과 함께 사용
    fun recognize(c: Char) = when (c) {
        in '0'..'9' -> "It's a digit!"
        in 'a'..'z', in 'A'..'Z' -> "It's a letter!"
        else -> "I don't know..."
    }

    println(recognize('8'))
    println(recognize('K'))
    println(recognize('#'))

    println("\n=== 범위를 사용한 비교 ===")

    // 문자열도 범위 비교 가능 (알파벳 순서)
    println("Kotlin" in "Java".."Scala")  // true
    println("Rust" in "Java".."Scala")    // false

    // 컬렉션에서 in 사용
    val numbers = setOf(1, 2, 3)
    println("2 in numbers: ${2 in numbers}")
    println("5 in numbers: ${5 in numbers}")

    println("\n=== 실용적인 예제: FizzBuzz ===")

    fun fizzBuzz(i: Int) = when {
        i % 15 == 0 -> "FizzBuzz"
        i % 3 == 0 -> "Fizz"
        i % 5 == 0 -> "Buzz"
        else -> "$i"
    }

    for (i in 1..100) {
        print("${fizzBuzz(i)} ")
        if (i % 10 == 0) println()  // 10개마다 줄바꿈
    }

    println("\n=== 실용적인 예제: 구구단 ===")

    for (i in 2..9) {
        for (j in 1..9) {
            print("$i x $j = ${i * j}\t")
        }
        println()
    }
}

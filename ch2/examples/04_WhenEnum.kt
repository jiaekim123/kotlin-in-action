// 2.3 선택 표현과 처리: enum과 when

// 1. 간단한 enum
enum class Color {
    RED, ORANGE, YELLOW, GREEN, BLUE, INDIGO, VIOLET
}

// 2. 프로퍼티와 메서드가 있는 enum
enum class ColorRGB(val r: Int, val g: Int, val b: Int) {
    RED(255, 0, 0),
    ORANGE(255, 165, 0),
    YELLOW(255, 255, 0),
    GREEN(0, 255, 0),
    BLUE(0, 0, 255),
    INDIGO(75, 0, 130),
    VIOLET(238, 130, 238);  // 세미콜론 필수!

    fun rgb() = (r * 256 + g) * 256 + b
}

// when을 사용한 함수들
fun getMnemonic(color: Color) = when (color) {
    Color.RED -> "Richard"
    Color.ORANGE -> "Of"
    Color.YELLOW -> "York"
    Color.GREEN -> "Gave"
    Color.BLUE -> "Battle"
    Color.INDIGO -> "In"
    Color.VIOLET -> "Vain"
}

// 여러 값을 한 분기에서 처리
fun getWarmth(color: Color) = when (color) {
    Color.RED, Color.ORANGE, Color.YELLOW -> "warm"
    Color.GREEN -> "neutral"
    Color.BLUE, Color.INDIGO, Color.VIOLET -> "cold"
}

// 임의의 객체 사용
fun mix(c1: Color, c2: Color) = when (setOf(c1, c2)) {
    setOf(Color.RED, Color.YELLOW) -> Color.ORANGE
    setOf(Color.YELLOW, Color.BLUE) -> Color.GREEN
    setOf(Color.BLUE, Color.VIOLET) -> Color.INDIGO
    else -> throw Exception("Dirty color")
}

// 인자 없는 when (더 효율적)
fun mixOptimized(c1: Color, c2: Color) = when {
    (c1 == Color.RED && c2 == Color.YELLOW) ||
    (c1 == Color.YELLOW && c2 == Color.RED) -> Color.ORANGE

    (c1 == Color.YELLOW && c2 == Color.BLUE) ||
    (c1 == Color.BLUE && c2 == Color.YELLOW) -> Color.GREEN

    (c1 == Color.BLUE && c2 == Color.VIOLET) ||
    (c1 == Color.VIOLET && c2 == Color.BLUE) -> Color.INDIGO

    else -> throw Exception("Dirty color")
}

// 스마트 캐스트 예제
interface Expr
class Num(val value: Int) : Expr
class Sum(val left: Expr, val right: Expr) : Expr

fun eval(e: Expr): Int = when (e) {
    is Num -> e.value  // 스마트 캐스트: e가 자동으로 Num으로 캐스트됨
    is Sum -> eval(e.left) + eval(e.right)  // 재귀 호출
    else -> throw IllegalArgumentException("Unknown expression")
}

// when을 블록으로 사용
fun evalWithLogging(e: Expr): Int = when (e) {
    is Num -> {
        println("num: ${e.value}")
        e.value  // 블록의 마지막 식이 결과
    }
    is Sum -> {
        val left = evalWithLogging(e.left)
        val right = evalWithLogging(e.right)
        println("sum: $left + $right")
        left + right  // 블록의 마지막 식이 결과
    }
    else -> throw IllegalArgumentException("Unknown expression")
}

fun main() {
    println("=== enum 사용 ===")

    val red = Color.RED
    println("Color: $red")
    println("Mnemonic: ${getMnemonic(red)}")
    println("Warmth: ${getWarmth(Color.BLUE)}")

    println("\n=== enum with properties ===")

    println("RGB: ${ColorRGB.RED.rgb()}")
    println("Red: R=${ColorRGB.RED.r}, G=${ColorRGB.RED.g}, B=${ColorRGB.RED.b}")

    println("\n=== when으로 색상 혼합 ===")

    println("Red + Yellow = ${mix(Color.RED, Color.YELLOW)}")
    println("Yellow + Blue = ${mix(Color.YELLOW, Color.BLUE)}")

    println("\n=== 인자 없는 when ===")

    println("Red + Yellow = ${mixOptimized(Color.RED, Color.YELLOW)}")
    println("Yellow + Red = ${mixOptimized(Color.YELLOW, Color.RED)}")

    println("\n=== 스마트 캐스트와 when ===")

    // (1 + 2) + 4
    val expr = Sum(Sum(Num(1), Num(2)), Num(4))
    println("Expression result: ${eval(expr)}")

    println("\n=== 로깅과 함께 계산 ===")

    println("Result: ${evalWithLogging(expr)}")

    println("\n=== when을 다양하게 활용 ===")

    val x = 10
    when {
        x < 0 -> println("Negative")
        x == 0 -> println("Zero")
        x > 0 && x < 100 -> println("Positive and less than 100")
        else -> println("Large number")
    }

    // when을 변수에 할당
    val description = when (x) {
        in 1..10 -> "Small"
        in 11..100 -> "Medium"
        in 101..1000 -> "Large"
        else -> "Very large"
    }
    println("$x is $description")
}

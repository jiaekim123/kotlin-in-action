// 2.5 예외 처리

import java.io.BufferedReader
import java.io.StringReader

fun main() {
    println("=== 기본 예외 처리 ===")

    // 1. 예외 발생시키기
    fun divide(a: Int, b: Int): Int {
        if (b == 0) {
            throw IllegalArgumentException("Division by zero!")
        }
        return a / b
    }

    try {
        println("10 / 2 = ${divide(10, 2)}")
        println("10 / 0 = ${divide(10, 0)}")  // 예외 발생
    } catch (e: IllegalArgumentException) {
        println("Caught exception: ${e.message}")
    }

    println("\n=== try-catch-finally ===")

    fun readNumber(reader: BufferedReader): Int? {
        return try {
            val line = reader.readLine()
            println("Read: $line")
            Integer.parseInt(line)
        } catch (e: NumberFormatException) {
            println("NumberFormatException: ${e.message}")
            null
        } finally {
            println("Finally block executed")
            reader.close()
        }
    }

    val reader1 = BufferedReader(StringReader("123"))
    val number1 = readNumber(reader1)
    println("Result: $number1")

    println()

    val reader2 = BufferedReader(StringReader("abc"))
    val number2 = readNumber(reader2)
    println("Result: $number2")

    println("\n=== try를 식으로 사용 ===")

    fun readNumberAsExpression(reader: BufferedReader) {
        val number = try {
            Integer.parseInt(reader.readLine())
        } catch (e: NumberFormatException) {
            null  // 예외 발생 시 null 반환
        }
        println("Number: $number")
    }

    readNumberAsExpression(BufferedReader(StringReader("42")))
    readNumberAsExpression(BufferedReader(StringReader("not a number")))

    println("\n=== try-catch 블록의 값 ===")

    fun parseWithDefault(str: String, default: Int): Int {
        return try {
            Integer.parseInt(str)
        } catch (e: NumberFormatException) {
            default  // 예외 시 기본값 반환
        }
    }

    println("parseWithDefault('100', 0) = ${parseWithDefault("100", 0)}")
    println("parseWithDefault('abc', 0) = ${parseWithDefault("abc", 0)}")

    println("\n=== 체크 예외가 없는 코틀린 ===")

    // Java에서는 IOException이 체크 예외이지만
    // Kotlin에서는 throws를 선언하지 않아도 됨
    fun readLine(reader: BufferedReader): String? {
        // Java였다면 throws IOException 필요
        return reader.readLine()
    }

    val reader3 = BufferedReader(StringReader("Kotlin is awesome"))
    println("Read: ${readLine(reader3)}")

    println("\n=== 여러 예외 처리 ===")

    fun complexOperation(str: String) {
        try {
            val number = str.toInt()
            val result = 100 / number
            println("Result: $result")
        } catch (e: NumberFormatException) {
            println("Invalid number format: ${e.message}")
        } catch (e: ArithmeticException) {
            println("Arithmetic error: ${e.message}")
        } catch (e: Exception) {
            println("Unknown error: ${e.message}")
        } finally {
            println("Cleanup completed")
        }
    }

    complexOperation("10")   // 정상 실행
    println()
    complexOperation("abc")  // NumberFormatException
    println()
    complexOperation("0")    // ArithmeticException

    println("\n=== Nothing 타입 ===")

    // Nothing 타입: 정상적으로 끝나지 않는 함수
    fun fail(message: String): Nothing {
        throw IllegalStateException(message)
    }

    fun processValue(value: Int?) {
        val nonNullValue = value ?: fail("Value must not be null")
        println("Value: $nonNullValue")
    }

    processValue(42)

    try {
        processValue(null)  // 예외 발생
    } catch (e: IllegalStateException) {
        println("Caught: ${e.message}")
    }

    println("\n=== 엘비스 연산자와 함께 ===")

    fun getLength(str: String?): Int {
        return str?.length ?: throw IllegalArgumentException("String is null")
    }

    try {
        println("Length of 'Kotlin': ${getLength("Kotlin")}")
        println("Length of null: ${getLength(null)}")
    } catch (e: IllegalArgumentException) {
        println("Error: ${e.message}")
    }

    println("\n=== 실용적인 예제: 안전한 파싱 ===")

    fun safeParseInt(str: String): Int? = try {
        str.toInt()
    } catch (e: NumberFormatException) {
        null
    }

    val inputs = listOf("123", "abc", "456", "xyz", "789")
    val numbers = inputs.mapNotNull { safeParseInt(it) }
    println("Valid numbers: $numbers")
    println("Sum: ${numbers.sum()}")
}

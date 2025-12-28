// 2.2 클래스와 프로퍼티

// 1. 간단한 클래스
class Person(val name: String, var age: Int)

// 2. 커스텀 getter/setter
class Rectangle(val height: Int, val width: Int) {
    // 커스텀 getter
    val isSquare: Boolean
        get() = height == width

    // 프로퍼티처럼 보이지만 실제로는 매번 계산
    val area: Int
        get() = height * width
}

// 3. 프로퍼티 초기화
class User(val name: String) {
    var nickname: String = ""  // 프로퍼티 초기화
        set(value) {
            println("Nickname changed from '$field' to '$value'")
            field = value  // field는 backing field를 참조
        }
        get() {
            println("Accessing nickname")
            return field
        }
}

// 4. 주 생성자와 초기화 블록
class Person2(name: String, age: Int) {
    val name: String
    var age: Int

    init {
        // 초기화 블록
        this.name = name.uppercase()  // 이름을 대문자로
        this.age = if (age < 0) 0 else age  // 음수 나이 방지
        println("Person created: ${this.name}, ${this.age}")
    }
}

// 5. 부 생성자 (Secondary Constructor)
class Person3(val name: String) {
    var age: Int = 0

    // 부 생성자 1
    constructor(name: String, age: Int) : this(name) {
        this.age = age
    }

    // 부 생성자 2
    constructor(name: String, age: Int, nickname: String) : this(name, age) {
        println("Nickname: $nickname")
    }
}

fun main() {
    println("=== 클래스와 프로퍼티 ===")

    // Person 클래스
    val person = Person("Alice", 30)
    println("Name: ${person.name}")
    println("Age: ${person.age}")

    // person.name = "Bob"  // 컴파일 에러! val은 변경 불가
    person.age = 31  // var는 변경 가능
    println("New age: ${person.age}")

    println("\n=== 커스텀 접근자 ===")

    val rect1 = Rectangle(10, 10)
    val rect2 = Rectangle(10, 20)

    println("rect1 is square: ${rect1.isSquare}")  // true
    println("rect2 is square: ${rect2.isSquare}")  // false
    println("rect1 area: ${rect1.area}")
    println("rect2 area: ${rect2.area}")

    println("\n=== 커스텀 setter/getter ===")

    val user = User("Alice")
    user.nickname = "Ali"
    println("User nickname: ${user.nickname}")
    user.nickname = "A"
    println("User nickname: ${user.nickname}")

    println("\n=== 초기화 블록 ===")

    val person2 = Person2("alice", 25)
    val person3 = Person2("bob", -5)  // 음수 나이 입력

    println("\n=== 부 생성자 ===")

    val p1 = Person3("Charlie")
    val p2 = Person3("David", 28)
    val p3 = Person3("Eve", 32, "Evie")
}

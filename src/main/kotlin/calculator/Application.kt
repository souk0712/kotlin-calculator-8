package calculator

fun main() {
    // TODO: 프로그램 구현
}

private fun calculate(numbers: List<Int>): Int {
    return numbers.sum()
}

private fun printResult(result: Int) {
    println("$OUTPUT_MESSAGE $result")
}

private const val ERROR_MESSAGE = "잘못된 입력 값입니다. 애플리케이션을 종료합니다."
private const val INPUT_MESSAGE = "덧셈할 문자열을 입력해 주세요."
private const val OUTPUT_MESSAGE = "결과 :"
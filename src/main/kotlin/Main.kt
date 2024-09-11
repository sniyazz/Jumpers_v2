package ru.sniyaz

import java.util.Scanner

fun main() {
    chooseOpeningType()
    input()
}

fun chooseOpeningType() {
    println(""""Выбери тип проема:
        |  1. Проем в 0,5 кирпича ПЕРЕГОРОДКИ
        |  2. Проем в 1 кирпич НЕ НЕСУЩИЕ перегородки
        |  3. Проем в 1 кирпич ***НЕСУЩИЕ*** перегородки
        |  4. Проем в 0,38 в полтора кирпича ***НЕСУЩИЕ*** перегородки
        |  5. Стена 0,25  с ОБЛИЦОВКОЙ НЕ НЕСУЩАЯ
        |  6. Стена 0,25 с облицовкой ***НЕСУЩАЯ***
    """.trimMargin())
}
fun input () : Int {
val scanner = Scanner(System.`in`)
    val number = scanner.nextInt()
    if (number >= 1 && number <= 6) println("Вы выбрали категорию $number")
    else println("Такой категории не существует")
    return number
}

fun pencilJumpers (windowSize: Int) {
    when (windowSize) {
        in 0..630 -> "1ПБ 10-1п или 8ПБ 10-1п"
        in 631..890 -> "1ПБ 13-1п или 8ПБ 13-1п"
        in 891..1150 -> "1ПБ 16-1п или 8ПБ 16-1п"
        in 1151..1280 -> "8ПБ 17-2п или 2ПБ 17-2п"
        in 1281..1540 -> "8ПБ 19-3п или 2ПБ 19-2п"
        in 1541..1800 -> "2ПБ 22-3п"
        in 1801..2060 -> "2ПБ 25-3п"
    }
}


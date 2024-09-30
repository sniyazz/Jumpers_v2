package ru.sniyaz

import java.util.Scanner

fun main() {
    while(true){
        initChoose()
    val choose = input()
    val windowsSize = inputWindowSize()
    if (choose==1) {pencilJumpers(windowsSize)}
        else if (choose==2) oneBrickPartitionJumpers(windowsSize)
        else if (choose==3) OneBrickLoadBearingWalls(windowsSize)
        else if (choose==4) OneAndHalfBrickLoadBearingWalls(windowsSize)
        else if (choose==5) FasingMansoryWithBackfillMansory(windowsSize)
        else if (choose==6) FacingMansoryWithLoadBearingWalls(windowsSize)
        else println("Ты выбрал неверную категорию!")
    }
}

class chooseOpeningType() {
    val one = "1. Проем в 0,5 кирпича ПЕРЕГОРОДКИ"
    val two = "2. Проем в 1 кирпич НЕ НЕСУЩИЕ перегородки"
    val three = "3. Проем в 1 кирпич ***НЕСУЩИЕ*** перегородки"
    val four = "4. Проем в 0,38 в полтора кирпича ***НЕСУЩИЕ*** перегородки"
    val five = "5. Стена 0,25  с ОБЛИЦОВКОЙ НЕ НЕСУЩАЯ"
    val six = "6. Стена 0,25 с облицовкой ***НЕСУЩАЯ***"
}
class initChoose(){
    init {
       val numbers = listOf<String>(chooseOpeningType().one, chooseOpeningType().two, chooseOpeningType().three,
           chooseOpeningType().four, chooseOpeningType().five, chooseOpeningType().six)
        for (i in numbers){
        println(i)}
}
}
fun input () : Int {
    println("----------------------------------------------------------")
    println("Ведите число от 1 до 6 с выбором типа проема:")
val scanner = Scanner(System.`in`)
    val number = scanner.nextInt()
    var text = ""
    when (number){
        1 -> text = chooseOpeningType().one
        2 -> text = chooseOpeningType().two
        3 -> text = chooseOpeningType().three
        4 -> text = chooseOpeningType().four
        5 -> text = chooseOpeningType().five
        6 -> text = chooseOpeningType().six
    }
    println("Вы выбрали категорию $text")
    return number
}
fun inputWindowSize () : Int {
    println("Ведите ширину проема:")
    val scanner = Scanner(System.`in`)
    val number = scanner.nextInt()
    return number
}
// Функция расчета карандашных перемычек
fun pencilJumpers (windowSize: Int) {
    var jumperMark: String = ""
    when (windowSize) {
        in 0..630 -> jumperMark = "1ПБ 10-1п или 8ПБ 10-1п"
        in 631..890 -> jumperMark = "1ПБ 13-1п или 8ПБ 13-1п"
        in 891..1150 -> jumperMark = "1ПБ 16-2п или 8ПБ 16-2п"
        in 1151..1280 -> jumperMark = "8ПБ 17-2п или 2ПБ 17-2п"
        in 1281..1540 -> jumperMark = "8ПБ 19-3п или 2ПБ 19-3п"
        in 1541..1800 -> jumperMark = "2ПБ 22-3п"
        in 1801..2060 -> jumperMark = "2ПБ 25-3п"
        else -> jumperMark = "ОШИБКА,  попробуйте выбрать перемычку вручную"
    }
    println(""""******* Р Е З У Л Ь Т А Т ******
        |Необходима одна перемычка  $jumperMark
        |*********************************""".trimMargin())
}
// Функция расчета перемычек на стены 0,25 м
fun oneBrickPartitionJumpers (windowSize: Int) {
    var jumperMark: String = ""
    when (windowSize) {
        in 0..630 -> jumperMark = "2ПБ 10-1 * 2 шт"
        in 631..890 -> jumperMark = "2ПБ 13-1п * 2 шт"
        in 891..1150 -> jumperMark = "2ПБ 16-2п * 2 шт"
        in 1151..1280 -> jumperMark = "2ПБ 17-2п * 2 шт"
        in 1281..1410 -> jumperMark = "9ПБ 18-8 * 2 шт"
        in 1411..1540 -> jumperMark = "2ПБ 19-3п * 2 шт"
        in 1541..1670 -> jumperMark = "9ПБ 21-8п * 2 шт"
        in 1671..1800 -> jumperMark = "2ПБ 22-3п или 9ПБ 22-3п * 2 шт"
        in 1801..2060 -> jumperMark = "2ПБ 25-3п или 9ПБ 25-8п * 2 шт"
        in 2061..2190 -> jumperMark = "2ПБ 26-4п или 9ПБ 26-4п * 2 шт"
        in 2191..2320 -> jumperMark = "9ПБ 27-8п * 2 шт"
        in 2321..2450 -> jumperMark = "2ПБ 29-4п или 9ПБ 29-4п * 2 шт"
        in 2451..2600 -> jumperMark = "2ПБ 30-4п или 9ПБ 30-4п * 2 шт"
    }
    println(""""******* Р Е З У Л Ь Т А Т ******
        |Необходимы две перемычки $jumperMark
        |*********************************""".trimMargin())
}

// Класс для несущих стен 0,25 м
class OneBrickLoadBearingWalls(windowSize: Int){
    init {
    var jumperMark: String = ""
    when (windowSize) {
        in 0..790 -> jumperMark = "9ПБ(3ПБ) 13-37п по 2 шт"
        in 791..1000 -> jumperMark = "9ПБ(3ПБ) 16-37п по 2 шт"
        in 1001..1310 -> jumperMark = "9ПБ(3ПБ) 18-37п по 2 шт или 10ПБ(5ПБ) 18-27п - 1шт"
        in 1311..1570 -> jumperMark = "10ПБ(5ПБ) 21-27п"
        in 1571..1960 -> jumperMark = "10ПБ(5ПБ) 25-37п"
        in 1961..2220 -> jumperMark = "10ПБ(5ПБ) 27-37п"
        in 2221..2480 -> jumperMark = "5ПБ 30-37п"
        in 2481..2610 -> jumperMark = "5ПБ 31-27п"
        in 2611..2870 -> jumperMark = "5ПБ 34-20п"
        in 2871..3130 -> jumperMark = "5ПБ 36-20п"
        else -> jumperMark = "ОШИБКА,  для этого проема подбери ПРОГОНЫ вручную"
    }
    println(""""******* Р Е З У Л Ь Т А Т ******
        |Необходимы перемычки  $jumperMark
        |*********************************""".trimMargin())
}
}

// Класс для несущих стен 0,38 м
class OneAndHalfBrickLoadBearingWalls(windowSize: Int){
    init {
        var jumperMark: String = ""
        when (windowSize) {
            in 0..790 -> jumperMark = "9ПБ(3ПБ) 13-37п по 2 шт и 2ПБ 13-1п"
            in 791..1000 -> jumperMark = "9ПБ(3ПБ) 16-37п по 2 шт и 2ПБ 16-2п"
            in 1001..1310 -> jumperMark = "9ПБ(3ПБ) 18-37п по 2 шт и 2ПБ 17-2п или 1 перемычку 3ПП 18-71п"
            in 1311..1570 -> jumperMark = "3ПП 21-71п"
            in 1571..2220 -> jumperMark = "3ПП 27-71п или 2прогона ПРГ28.1,3-4т с перемычкой 9ПБ 27-8п"
            in 2221..2480 -> jumperMark = "3ПП 30-71п или 2 прогона ПРГ30.1,4-4т с перемычкой 9ПБ 30-4п"
            in 2481..2580 -> jumperMark = "2 прогона ПРГ31.1,4-4т с перемычкой 9ПБ 30-4п"
            in 2581..2680 -> jumperMark = "2 прогона ПРГ32.1,4-4т с перемычкой 3ПБ 34-4п"
            in 2681..2780 -> jumperMark = "2 прогона ПРГ33.1,4-4т с перемычкой 3ПБ 34-4п"
            in 2781..2880 -> jumperMark = "2 прогона ПРГ34.1,4-4т с перемычкой 3ПБ 34-4п"
            in 2881..2980 -> jumperMark = "2 прогона ПРГ35.1,4-4т с перемычкой 3ПБ 34-4п"
            in 2981..3080 -> jumperMark = "2 прогона ПРГ36.1,4-4т с перемычкой 3ПБ 36-4п"
            in 3081..3180 -> jumperMark = "2 прогона ПРГ37.2,5-4т с перемычкой 3ПБ 36-4п"
            in 3181..3280 -> jumperMark = "2 прогона ПРГ38.2,5-4т с перемычкой 3ПБ 36-4п"
            in 3281..3380 -> jumperMark = "2 прогона ПРГ39.2,5-4т с перемычкой 3ПБ 39-8п"
            in 3381..3480 -> jumperMark = "2 прогона ПРГ40.2,5-4т с перемычкой 3ПБ 39-8п"
            in 3481..3580 -> jumperMark = "2 прогона ПРГ41.2,5-4т с перемычкой 3ПБ 39-8п"
            else -> jumperMark = "ОШИБКА,  для этого проема подбери ПРОГОНЫ вручную"
        }
        println(""""******* Р Е З У Л Ь Т А Т ******
        |Необходимы перемычки  $jumperMark
        |*********************************""".trimMargin())
    }
}
// Стена с облицовкой Не Несущая с 0,25 забутовкой
class FasingMansoryWithBackfillMansory (windowSize: Int){
    init {
        val corner = windowSize + 400
        var jumperMark: String = ""
        when (windowSize) {
            in 0..510 -> jumperMark = "2ПБ 10-1 * 2 шт"
            in 511..770 -> jumperMark = "2ПБ 13-1п * 2 шт"
            in 771..1030 -> jumperMark = "2ПБ 16-2п * 2 шт"
            in 1031..1160 -> jumperMark = "2ПБ 17-2п * 2 шт"
            in 1161..1290 -> jumperMark = "9ПБ 18-8 * 2 шт"
            in 1291..1420 -> jumperMark = "2ПБ 19-3п * 2 шт"
            in 1421..1550 -> jumperMark = "9ПБ 21-8п * 2 шт"
            in 1551..1680 -> jumperMark = "2ПБ 22-3п или 9ПБ 22-3п * 2 шт"
            in 1681..1940 -> jumperMark = "2ПБ 25-3п или 9ПБ 25-8п * 2 шт"
            in 1941..2070 -> jumperMark = "2ПБ 26-4п или 9ПБ 26-4п * 2 шт"
            in 2071..2200 -> jumperMark = "9ПБ 27-8п * 2 шт"
            in 2201..2330 -> jumperMark = "2ПБ 29-4п или 9ПБ 29-4п * 2 шт"
            in 2331..2480 -> jumperMark = "2ПБ 30-4п или 9ПБ 30-4п * 2 шт"
        }
        println(""""******* Р Е З У Л Ь Т А Т ******
        |Необходим уголок $corner и две перемычки $jumperMark
        |*********************************""".trimMargin())
        }
}
// Стена с облицовкой *НЕСУЩАЯ* с 0,25 забутовкой
class FacingMansoryWithLoadBearingWalls(windowSize: Int){
    init {
        val corner = windowSize + 400
        var jumperMark: String = ""
        when (windowSize) {
            in 0..670 -> jumperMark = "9ПБ(3ПБ) 13-37п и 2ПБ 13-1п"
            in 671..880 -> jumperMark = "9ПБ(3ПБ) 16-37п и 2ПБ 16-2п"
            in 881..1190 -> jumperMark = "9ПБ(3ПБ) 18-37п и 2ПБ 17-2п или 1 перемычку 5ПБ(10ПБ) 18-27п"
            in 1191..1450 -> jumperMark = "5ПБ(10ПБ) 21-27п"
            in 1451..1840 -> jumperMark = "5ПБ(10ПБ) 25-27(37)п"
            in 1841..2140 -> jumperMark = "5ПБ(10ПБ) 27-37п или прогон ПРГ28.1,3-4т с перемычкой 9ПБ 27-8п"
            in 2141..2360 -> jumperMark = "5ПБ 30-37п или прогон ПРГ30.1,4-4т с перемычкой 9ПБ 30-4п"
            in 2361..2490 -> jumperMark = "5ПБ 31-27п или прогон ПРГ31.1,4-4т (перепроверь!) с перемычкой 9ПБ 30-4п"
            in 2491..2750 -> jumperMark = "5ПБ 34-20п или прогон ПРГ34.1,4-4т с перемычкой 3ПБ 34-4п"
            in 2751..3010 -> jumperMark = "5ПБ 36-20п или прогон ПРГ36.1,4-4т (перепроверь!) с перемычкой 3ПБ 36-4п"
            else -> jumperMark = "ОШИБКА,  для этого проема подбери ПРОГОНЫ вручную"
        }
        println(""""******* Р Е З У Л Ь Т А Т ******
        |Необходим уголок $corner и перемычки  $jumperMark
        |*********************************""".trimMargin())
    }
}
package petrovsky.lessons.lesson23.homework

import java.math.BigInteger

//1.Создай функцию, которая принимает список чисел и возвращает среднее арифметическое всех чётных чисел этого списка.
// С помощью require проверь, что список не пустой.
fun calculateAVG(list: List<Int>): Double {
    require(list.isNotEmpty())
    return list.filter { it % 2 == 0 }.average()
}
//2. Создай функцию, которая принимает большое число и возвращает сумму цифр этого числа. Сделай проверку,
// что входящее число больше нуля. Подсказка: для парсинга символа в число можно использовать функцию digitToInt()
fun sumOfDigits(num: Long): Int {
    require(num > 0)
    return "$num".sumOf { it.digitToInt() }
}
//3. Создай функцию-расширение списка чисел, которая будет возвращать множество дубликатов чисел (встречающихся в списке более одного раза).
fun List<Int>.returnDuplicates(): Set<Int> {
    return toSet().associateWith { elem -> count { it == elem } }.filter { it.value > 1 }.keys
}


fun main() {
//1.1 Создай аналогичную анонимную функцию.
    val task1 = fun(list: List<Int>): Double {
        require(list.isNotEmpty())
        return list.filter { it % 2 == 0 }.average()
    }
//1.2 Создай аналогичное лямбда выражение с указанием типа.
    val task2: (List<Int>) -> Double = { list ->
        require(list.isNotEmpty())
        list.filter { it % 2 == 0 }.average()
    }
//1.3 Создай лямбда выражение без указания типа.
    val task3 = { list: List<Int> ->
        require(list.isNotEmpty())
        list.filter { it % 2 == 0 }.average()
    }
//1.4 Проверь, что лямбда выражение работает правильно с помощью нескольких наборов данных (в том числе пустого).
    val list1 = emptyList<Int>()
    val list2 = listOf(1, 2, 3, 4, 5, 6)
    val list3 = listOf(1, 2, 3, 2, 5, 2, 7, 2, 9, 2)
////    println(task1(list1))
//    println(task1(list2))
//    println(task1(list3))
//    println(task1)
////    println(task2(list1))
//    println(task2(list2))
//    println(task2(list3))
//    println(task2)
////    println(task3(list1))
//    println(task3(list2))
//    println(task3(list3))
//    println(task3)

//2.1 Создай аналогичную анонимную функцию.
    val task4 = fun(num: Long): Int {
        require(num > 0)
        return "$num".sumOf { it.digitToInt() }
    }
//2.2 Создай аналогичное лямбда выражение с указанием типа.
    val task5: (Long) -> Int = { num ->
        require(num > 0)
        "$num".sumOf { it.digitToInt() }
    }
//2.3 Создай лямбда выражение без указания типа.
    val task6 = { num: Long ->
        require(num > 0)
        "$num".sumOf { it.digitToInt() }
    }
//2.4 Проверь, что лямбда выражение работает правильно с помощью нескольких наборов данных.
//    val num1: Long = 22222
//    val num2: Long = -12345
//    val num3: Long = 0
//    println(task5(num1))
////    println(task5(num2))
////    println(task5(num3))
//    println(task5)
//
//    println(task4(num1))
////    println(task4(num2))
////    println(task4(num3))
//    println(task4)
//
//    println(task6(num1))
////    println(task6(num2))
////    println(task6(num3))
//    println(task6)
//3.1 Создай аналогичную анонимную функцию.
    val task7 = fun List<Int>.(): Set<Int> {
        return toSet().associateWith { elem -> count { it == elem } }.filter { it.value > 1 }.keys
    }
//3.2 Создай аналогичное лямбда выражение с указанием типа.
    val task8: List<Int>.() -> Set<Int> = {
        toSet().associateWith { elem -> count { it == elem } }.filter { it.value > 1 }.keys
    }
//3.3 Проверь, что лямбда выражение работает правильно с помощью нескольких наборов данных.
    println(task7(list1))
    println(task7(list2))
    println(task7(list3))
    println(task7)

    println(task8(list1))
    println(task8(list2))
    println(task8(list3))
    println(task8)
}


package petrovsky.lessons.lesson25.homework

import javax.lang.model.element.ModuleElement.RequiresDirective

//Задачи на синтаксис функций высшего порядка.
//
//Создай функцию, которая:
//принимает булево значение
//принимает функцию, принимающую строку и ничего не возвращающую
//возвращает целое число
fun task1(bool: Boolean, fnc: (String) -> Unit): Int {
    return 0
}

//Создай функцию расширения целого числа, которая:
//принимает функцию расширения целого числа, принимающую строку и возвращающую список строк
//возвращает список строк
fun Int.task2(fnc: Int.(String) -> List<String>): List<String>{
    return listOf()
}

//Создай функцию с двумя дженериками расширяющую первый дженерик, которая:
//принимает функцию расширяющую первый дженерик, ничего не принимает и возвращает второй дженерик
//возвращает второй дженерик
fun <A, B> A.task3(fnc: A.() -> B): B {
    return fnc()
}

//Создай функцию, которая:
//принимает строку
//возвращает функцию, которая ничего не принимает и возвращает строку
fun task4(str: String): () -> String {
    val fnc: () -> String = { str }
    return fnc
}

//Создай функцию расширяющую дженерик, которая:
//ничего не принимает
//возвращает функцию, принимающую строку и возвращающую дженерик
fun <A> A.task5(): (String) -> A {
    val fnc: (String) -> A = { this }
    return fnc
}

//Задание 6.
//
//Скопируй набор кодов цвета и функцию окрашивания строки в переданный в неё цвет из набора.

object Colors {
    const val RESET = "\u001B[0m"
    const val RED = "\u001B[31m"
    const val GREEN = "\u001B[32m"
    const val YELLOW = "\u001B[33m"
    const val BLUE = "\u001B[34m"
    const val PURPLE = "\u001B[35m"
    const val CYAN = "\u001B[36m"
    const val WHITE = "\u001B[37m"
}

fun String.colorize(color: String): String {
    return "$color$this${Colors.RESET}"
}

fun String.colorizeWords(fnc: (String) -> (String)): String {
    return split(" ").joinToString (" ") {
        it.colorize(fnc(it))
    }
}

fun String.colorTypeOne(): String {
    return when {
        first().isUpperCase() -> Colors.GREEN
        length < 3 -> Colors.BLUE
        length > 6 -> Colors.CYAN
        length % 2 == 0 -> Colors.YELLOW
        else -> Colors.RED
    } + this + Colors.RESET
}

//fun String.colorTypeTwo(): String {
//
//}


//Напиши функцию colorizeWords которая печатает слова из длинного предложения разбитого по пробелу разным цветом.
// Правило подбора цвета для каждого слова нужно передавать в виде функции, которая принимает слово и возвращает
// это же слово но уже "в цвете" через функцию colorize.
//
//Функция colorizeWords должна расширять строку и эту же строку и обрабатывать.
//
//Напиши несколько функций обработки слов:
//
//цвет слова зависит от его характеристик (для каждой характеристики отдельный цвет):
//начинается с большой буквы
//длина меньше трёх символов
//длина больше 6 символов
//длина кратна двум
//для всех прочих отдельный цвет.
//цвет слова выбирается по очереди из списка цветов для каждого слова через счётчик. Когда счётчик доходит до края списка
// слов - он обнуляется и начинается заново.
//цвет слова выбирается по очереди из списка цветов для каждого слова через счётчик. Счётчиком управляет функция,
// находящаяся в изменяемой переменной. Сначала это функция с инкрементом счётчика. Когда счётчик доходит до края
// списка цветов, нужно заменить функцию счётчика на функцию с декрементом. Когда счётчик доходит до нуля - заменить
// функцию счётчика на функцию с инкрементом и так далее.
//Создай переменную с длинным текстом (например из этого урока) и вызови у этой переменной функцию colorizeWords и
// передай в неё по очереди каждую из функций, проверь результат в консоли.

fun main() {
    val text = "Функции высшего порядка — это функции, которые могут принимать другие функции в качестве аргументов или" +
            " возвращать их в качестве результата. Это концепция, знакомая во многих языках программирования, и Kotlin" +
            " не исключение. Они предоставляют мощный инструмент для создания абстракций, позволяя разработчикам строить" +
            " более гибкие и выразительные программы."
//    println(text)
//    val text2 = text.split(" ").map {it.colorTypeOne()}.joinToString(" ")
//    println(text2)
//    val text3 = "aba"
//    println(text3.colorTypeOne())
    val colors = listOf(Colors.RED, Colors.BLUE, Colors.GREEN, Colors.PURPLE, Colors.YELLOW, Colors.CYAN)
    val taskFun1 = { word: String ->
        when {
            word.first().isUpperCase() -> Colors.GREEN
            word.length < 3 -> Colors.BLUE
            word.length > 6 -> Colors.CYAN
            word.length % 2 == 0 -> Colors.YELLOW
            else -> Colors.RED
        }
    }

    var counter = 0

    val taskFun2 = { _: String ->
        colors[counter++%6]
    }

    var counter2 = 0
    var counterFun = { counter2++ }

    val taskFun3 = { _: String ->
        if (counter2 == colors.size - 1 ) {
            counterFun = { counter2-- }
        }
        if (counter2 < 0) {
            counter2++
            counterFun = { counter2++ }
        }
        colors[counterFun()]
    }

    val res1 = text.colorizeWords(taskFun1)
    val res2 = text.colorizeWords(taskFun2)
    val res3 = text.colorizeWords(taskFun3)

    println(res1)
    println(res2)
    println(res3)
}
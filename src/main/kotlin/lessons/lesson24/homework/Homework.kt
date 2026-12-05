package petrovsky.lessons.lesson24.homework

//Задание 1
//
//Создай функцию, возвращающую целое число. В теле функции создай список чисел, выведи на печать сумму чисел списка,
// верни сумму чисел из функции. Сделай то же самое без создания переменных с использованием функции also и apply.
fun List<Int>.printSumBase(): Int {
    println(sum())
    return sum()
}
fun List<Int>.printSumApply(): Int {
    return sum().apply { println(this) }
}
fun List<Int>.printSumAlso(): Int {
    return sum().also { println(it) }
}
//Задание 2
//
//Создай функцию, возвращающую число. В теле функции создай изменяемый список чисел, добавь в него ещё число, добавь
// ещё число, распечатай длину списка, верни сумму чисел списка из функции. Напиши то же самое без создания переменных
// используя функции with и run.
fun MutableList<Int>.printLengthBase(): Int {
    add(6)
    add(7)
    println(size)
    return sum()
}
fun MutableList<Int>.printLengthWith(): Int {
    return with(this){
        add(6)
        add(7)
        println(size)
        sum()
    }
}
fun MutableList<Int>.printLengthRun(): Int {
    return run{
        add(6)
        add(7)
        println(size)
        sum()
    }
}
//Задание 3
//
//Создай функцию, принимающую nullable список строк и возвращающую сумму длин слов предварительно выведя его на печать.
// Если список является null то вернуть ноль. Реши через if / else. Реши через let и also.
fun List<String>?.printWordSumBase(): Int {
    println(this)
    return if (isNullOrEmpty()) 0 else sumOf { it.length }
}
fun List<String>?.printWordSumAlsoLet(): Int {
    return this
        ?.also { println(it) }
        ?.let  { map -> map.sumOf { it.length } }
        ?: 0
}
//Задание 4
//
//Создай класс UserConfig с полем id в конструкторе и двумя пустыми полями в теле класса: lang и country.
class UserConfig(val id: String){
    var lang: String = "rus"
    var country: String = "Belarus"
    override fun toString(): String {
        val result = "id: {$id}, lang: {$lang}, country: {$country}"
        println(result)
        return result
    }
}
//Создай функцию, которая принимает id и объект типа UserConfig nullable и возвращает новый объект UserConfig с
// переданным id и с заполненными полями lang и country если переданный в функцию объект UserConfig не был null.
// Реши задачу через if / else и через подходящие scope функции, которые помогут избежать создания переменных и
// проверки на null.
fun enterUserConfig(id: String, oldUserConfig: UserConfig?): UserConfig {
    val newUserConfig = UserConfig(id)
    if (oldUserConfig != null) {
        newUserConfig.lang = oldUserConfig.lang
        newUserConfig.country = oldUserConfig.country
    }
    return newUserConfig
}
fun enterUserConfigPro(id: String, oldUserConfig: UserConfig?): UserConfig {
    return UserConfig(id).apply {
        oldUserConfig?.let {
            lang = it.lang
            country = it.country
        }
    }
}
fun main() {
    val list = listOf(1,2,3,4,5)
//    list.printSumAlso()
//    list.printSumApply()
//    list.printSumBase()
//    list.toMutableList().printLengthBase()
//    list.toMutableList().printLengthRun()
//    list.toMutableList().printLengthWith()
    val list2 = listOf("I","Love","You",",","Kotlin")
    val list3 = emptyList<String>()
//    println( list2.printWordSumBase())
//    println( list2.printWordSumAlsoLet())
//    println( list3.printWordSumBase())
//    println( list3.printWordSumAlsoLet())
    val userConfig = UserConfig("id113")
    enterUserConfig("id114", userConfig).toString()
    enterUserConfigPro("id114", userConfig).toString()
    val userConfig2: UserConfig? = null
    enterUserConfig("id115", userConfig2).toString()
    enterUserConfigPro("id114", userConfig).toString()
    val userConfig3 = UserConfig("id116")
    userConfig3.lang = "eng"
    userConfig3.country = "America"
    enterUserConfig("id117", userConfig3).toString()
    enterUserConfigPro("id117", userConfig3).toString()
}
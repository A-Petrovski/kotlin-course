package petrovsky.lessons.lesson27.homework

//Дополнительные задачи за дополнительные баллы
//
//Дополнительное задание 1 Светофор
//Заготовка для задачи:

//enum class Colors(val value: String) {
//    RED_COLOR("\u001B[31m"),
//    YELLOW_COLOR("\u001B[33m"),
//    GREEN_COLOR("\u001B[32m"),
//    RESET_COLOR("\u001B[0m")
//}
//
//const val LIGHT_SYMBOL = "\u25CF"

// Функция для отображения сигнала
//fun showSignal(signal: TrafficLightSignal, altDuration: Long? = null) {
//    print("\r" + signal.color.value + LIGHT_SYMBOL + Colors.RESET_COLOR.value) // Выводим сигнал с возвратом каретки
//    Thread.sleep(altDuration ?: signal.duration)
//}
//
//fun clear() {
//    print("\r    ")
//    Thread.sleep(300)
//}
//Создай enum с перечислением для светофора. Enum должен включать цвет из класса Colors, длительность сигнала duration и
// количество миганий blinkTimes (может быть null). Мигание нужно установить только для зелёного сигнала.
//
//Реализовать функцию с бесконечным циклом, которая будет выводить сигналы светофора в порядке: красный (например 4 сек),
// жёлтый (например 2 сек), зелёный (например 3 сек), зелёный мигающий (например 4 раза).
//
//Отображение сигнала выполняется через showSignal(), после чего clear(), чтобы было видимое переключение.
//
//Мигание выполняется через попеременный вызов showSignal() с переопределением задержки в 300мс (второй аргумент) и clear().
//
//Дополнительное задание 2
//Заготовки для задачи

//enum class CoffeeType(val cost: Double, val coffeeBase: String, val recommendedSugar: Int, val hasMilk: Boolean = false) {
//    ESPRESSO(2.50, "Espresso", 0),
//    LATTE(3.00, "Latte", 2, true),
//    CAPPUCCINO(2.75, "Cappuccino", 1, true),
//    AMERICANO(2.25, "Americano", 0);
//    fun description() = "The $coffeeBase ${if (hasMilk) "with" else "without"} milk costs \$$cost and is best with $recommendedSugar spoons of sugar."
//}
//
//enum class CharacterTypes {
//    CTO,
//    UX_UI,
//    CRM, // Customer Relationship Manager
//    GAME_DEV,
//    TEAM_LEAD,
//    BACKEND_DEV,
//    PM,
//    SYSADMIN,
//    QA
//}
//Напиши функцию, которая определит, какой тип кофе предложить посетителю исходя из его функциональной принадлежности.
//
//Эспрессо - СТО или тимлид
//Латте - дизайнеры и геймдев
//Капучино - Менеджеры
//Американо - бэкендеры и сисадмины
//Для QA добавь в enum ещё один вид напитка: Nescafe classic
//
//Реши задачу через доработку enum CharacterTypes



enum class Colors(val value: String) {
    RED_COLOR("\u001B[31m"),
    YELLOW_COLOR("\u001B[33m"),
    GREEN_COLOR("\u001B[32m"),
    RESET_COLOR("\u001B[0m")
}

const val LIGHT_SYMBOL = "\u25CF"

enum class TrafficLightSignal(
    val color: Colors,
    val duration: Long,
    val blinkTimes: Int? = null
) {
    RED(Colors.RED_COLOR, 4000L),
    YELLOW(Colors.YELLOW_COLOR, 2000L),
    GREEN(Colors.GREEN_COLOR, 3000L, blinkTimes = 4)
}

fun showSignal(signal: TrafficLightSignal, altDuration: Long? = null) {
    print("\r" + signal.color.value + LIGHT_SYMBOL + Colors.RESET_COLOR.value)
    Thread.sleep(altDuration ?: signal.duration)
}

fun clear() {
    print("\r    ")
    Thread.sleep(300)
}

fun runTrafficLight() {
    while (true) {
        for (signal in TrafficLightSignal.entries) {
            // Основное свечение сигнала
            showSignal(signal)
            clear()

            // Если для сигнала задано количество миганий (только для GREEN)
            signal.blinkTimes?.let { count ->
                repeat(count) {
                    showSignal(signal, 300L)
                    clear()
                }
            }
        }
    }
}

fun main() {
    runTrafficLight()
}

package petrovsky.lessons.lesson28.homework

import java.time.*
import java.time.format.DateTimeFormatter
import java.time.temporal.ChronoField
import java.time.temporal.Temporal

/**
 * 2. Форматирование Temporal:
 *    - Создай функцию, которая принимает тип Temporal и выводит
 *      форматированное значение в зависимости от того, содержит ли
 *      аргумент время и часовой пояс (Temporal — общий тип для
 *      разных классов даты-времени).
 *    - В форматированном значении нужно выводить часы, минуты, секунды
 *      и таймзону, если они представлены в переданном объекте.
 *    - Обработай в методе все типы дат, которые знаешь.
 *    - Реализуй два варианта функции:
 *      а) с собственным форматированием;
 *      б) с форматами из ISO-коллекции.
 *    - Создай изученные объекты дат и/или времени и по очереди передай
 *      их в созданный выше метод (не используй метод now()).
 */
fun formatDateISO(date: Temporal) {
    val formatter = when (date) {
        is LocalDate -> DateTimeFormatter.ISO_LOCAL_DATE
        is LocalTime -> DateTimeFormatter.ISO_LOCAL_TIME
        is LocalDateTime -> DateTimeFormatter.ISO_LOCAL_DATE_TIME
        is OffsetDateTime -> DateTimeFormatter.ISO_OFFSET_DATE_TIME
        is OffsetTime -> DateTimeFormatter.ISO_OFFSET_TIME
        is ZonedDateTime -> DateTimeFormatter.ISO_ZONED_DATE_TIME
        is Instant -> DateTimeFormatter.ISO_INSTANT
        else -> {
            println("ISO [${date::class.simpleName}]: $date")
            return
        }
    }
    println("ISO [${date::class.simpleName}]: ${formatter.format(date)}")
}


fun formatDateCustom(date: Temporal) {
    val hasDate = date.isSupported(ChronoField.YEAR)
    val hasTime = date.isSupported(ChronoField.HOUR_OF_DAY)
    val hasZone = date.isSupported(ChronoField.OFFSET_SECONDS)
    val pattern = when {
        date is Instant -> "yyyy-MM-dd HH:mm:ss z"
        date is ZonedDateTime -> "dd.MM.yyyy HH:mm:ss XXX (VV)"
        hasDate && hasTime && hasZone -> "dd.MM.yyyy HH:mm:ss XXX"
        hasDate && hasTime -> "dd.MM.yyyy HH:mm:ss"
        hasDate -> "dd.MM.yyyy"
        hasTime && hasZone -> "HH:mm:ss XXX"
        hasTime -> "HH:mm:ss"
        else -> return println("Format is not supported: $date")
    }

    val  formatter = if (date is Instant) {
        DateTimeFormatter.ofPattern(pattern).withZone(ZoneOffset.UTC)
    } else {
        DateTimeFormatter.ofPattern(pattern)
    }

    println("Custom [${date::class.simpleName}]: ${formatter.format(date)}")
}

fun testTemporalFormatting() {
    val objects: List<Temporal> = listOf(
        LocalDate.of(2024, 10, 15),
        LocalTime.of(14, 30, 45),
        LocalDateTime.of(2024, 10, 15, 14, 30, 45),
        OffsetTime.of(14, 30, 45, 0, ZoneOffset.ofHours(3)),
        OffsetDateTime.of(2024, 10, 15, 14, 30, 45, 0, ZoneOffset.ofHours(3)),
        ZonedDateTime.of(2024, 10, 15, 14, 30, 45, 0, ZoneId.of("Europe/Minsk")),
        Instant.ofEpochSecond(1728991845)
    )

    println("--- Собственное форматирование ---")
    objects.forEach { formatDateCustom(it) }

    println("\n--- ISO форматирование ---")
    objects.forEach { formatDateISO(it) }
}
 /**
 * 3. Определение поколения (Extension-функция):
 *    - Создай функцию identifyGeneration, которая расширяет класс
 *      LocalDate и печатает строку с поколением человека:
 *      * "Бумер" — с 1946 по 1964 год включительно;
 *      * "Зумер" — с 1997 по 2012 год включительно;
 *      * "Не определено" — если дата не попадает в диапазоны.
 *    - Для сравнения дат используй методы isAfter(otherDate) и
 *      isBefore(otherDate) или проверку вхождения в диапазон.
 *    - Объекты с эталонными датами вынеси в приватные поля файла
 *      с методом identifyGeneration.
 */

fun LocalDate.identifyGeneration() {
    val generation = Generation.entries.find { this in it.period }
     println("$this -> ${generation?.title ?: "Not defined"}")
}

fun testIdentifyGeneration() {
    val objects: List<Temporal> = listOf(
        LocalDate.of(2024, 10, 15),
    )
    var startYear = 1880
    while (startYear < 2040) {
        val result = LocalDate.of(startYear, 10, 15).identifyGeneration()
        startYear += 10
        println(result)
    }
}
private enum class Generation (
    val title: String,
    val period: ClosedRange<LocalDate>
) {
    LOST(
        title = "Потерянное поколение",
        period = LocalDate.of(1883, 1, 1)..LocalDate.of(1900, 12, 31)
    ),
    GREATEST(
        title = "Величайшее поколение",
        period = LocalDate.of(1901, 1, 1)..LocalDate.of(1927, 12, 31)
    ),
    SILENT(
        title = "Молчаливое поколение",
        period = LocalDate.of(1928, 1, 1)..LocalDate.of(1945, 12, 31)
    ),
    BOOMER(
        title = "Бумер",
        period = LocalDate.of(1946, 1, 1)..LocalDate.of(1964, 12, 31)
    ),
    GEN_X(
        title = "Поколение X",
        period = LocalDate.of(1965, 1, 1)..LocalDate.of(1980, 12, 31)
    ),
    MILLENNIAL(
        title = "Миллениал (Поколение Y)",
        period = LocalDate.of(1981, 1, 1)..LocalDate.of(1996, 12, 31)
    ),
    ZOOMER(
        title = "Зумер (Поколение Z)",
        period = LocalDate.of(1997, 1, 1)..LocalDate.of(2012, 12, 31)
    ),
    ALPHA(
        title = "Поколение Альфа",
        period = LocalDate.of(2013, 1, 1)..LocalDate.of(2024, 12, 31)
    ),
    BETA(
        title = "Поколение Бета",
        period = LocalDate.of(2025, 1, 1)..LocalDate.of(2039, 12, 31)
    );
}
/**
 * 4. Високосный год:
 *    - Создай два объекта даты: 25 февраля 2023 года и 25 февраля 2024 года.
 *    - Создай форматтер, который форматирует дату в месяц и день.
 *    - Выведи первую отформатированную дату, прибавив к ней 10 дней.
 *    - Выведи вторую отформатированную дату, прибавив к ней 10 дней.
 *    - Найди отличия.
 */

fun leapYear() {
    val date2023 = LocalDate.of(2023,2,25)
    val date2024 = LocalDate.of(2024,2,25)

    val formatter = DateTimeFormatter.ofPattern("MMMM dd")

    println("2023 + 10 дней: ${date2023.plusDays(10).format(formatter)}")
    println("2024 + 10 дней: ${date2024.plusDays(10).format(formatter)}")
}


fun main() {
    /**
     * Задачи по теме Date & Time (java.time):
     *
     * 1. Метка времени и возраст:
     *    - Создай текущую метку времени и выведи её на печать
     *      (чтобы ещё раз запомнить название этого класса).
     *    - Создай дату своего дня рождения.
     *    - Создай период между датой своего рождения и текущей датой.
     *    - Выведи на печать количество лет из этого периода.
     *
     */
    val dateTimeNow = Instant.now()
    println(dateTimeNow)
    val dateOfBirthday = LocalDate.of(2000,1,1)
    val period = Period.between(dateOfBirthday, LocalDate.now())
    println(period)
    println(period.years)

//    testTemporalFormatting()
 //   testIdentifyGeneration()
    leapYear()
}
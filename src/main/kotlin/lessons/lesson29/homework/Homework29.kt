package petrovsky.lessons.lesson29.homework

import kotlinx.serialization.Serializable
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json
import java.io.File

/**
 * Задачи по теме Сериализация (JSON):
 *
 * 1. Создай дата класс сотрудника компании Employee, содержащий:
 *    - имя;
 *    - статус трудоустройства (булево);
 *    - дата рождения (строка);
 *    - должность CharacterTypes;
 *    - список подчинённых с типом Employee.
 *
 *    enum class CharacterTypes {
 *        CTO,
 *        UX_UI,
 *        CRM, // Customer Relationship Manager
 *        FRONTEND_DEV,
 *        TEAM_LEAD,
 *        BACKEND_DEV,
 *        PM,
 *        SYSADMIN,
 *        QA
 *    }
 */
@Serializable
data class Employee (
    val name: String,
    val isEmployed: Boolean,
    val dateOfBirth: String,
    val position: CharacterTypes,
    val subordinates: List<Employee> = emptyList()
)
@Serializable
enum class CharacterTypes {
    CTO,
    UX_UI,
    CRM, // Customer Relationship Manager
    FRONTEND_DEV,
    TEAM_LEAD,
    BACKEND_DEV,
    PM,
    SYSADMIN,
    QA
}
/**
 * 2. Создай объекты рабочей группы так, чтобы у CTO был PM и CRM,
 *    у PM было два тим-лида (на фронт и бэк) и у каждого было
 *    по группе сотрудников подходящего для его стека профиля.
 */

val frontEndTeamLead = Employee (
    name = "Serega",
    isEmployed = true,
    dateOfBirth = "2000-01-01",
    position = CharacterTypes.TEAM_LEAD,
    subordinates = listOf(
        Employee(
            name = "Gena",
            isEmployed = true,
            dateOfBirth = "2005-01-01",
            position = CharacterTypes.UX_UI
        ),
        Employee(
            name = "Yura",
            isEmployed = true,
            dateOfBirth = "2005-02-01",
            position = CharacterTypes.FRONTEND_DEV
        ),
        Employee(
            name = "Oleg",
            isEmployed = true,
            dateOfBirth = "2005-03-01",
            position = CharacterTypes.QA
        )
    )
)
val backEndTeamLead = Employee (
    name = "Tema",
    isEmployed = true,
    dateOfBirth = "2000-02-01",
    position = CharacterTypes.TEAM_LEAD,
    subordinates = listOf(
        Employee(
            name = "Vasya",
            isEmployed = true,
            dateOfBirth = "2005-05-01",
            position = CharacterTypes.SYSADMIN
        ),
        Employee(
            name = "Evklid",
            isEmployed = true,
            dateOfBirth = "2005-09-01",
            position = CharacterTypes.BACKEND_DEV
        ),
        Employee(
            name = "Antip",
            isEmployed = true,
            dateOfBirth = "2005-11-01",
            position = CharacterTypes.QA
        )
    )
)
val PM = Employee (
    name = "Gendalf",
    isEmployed = true,
    dateOfBirth = "1789-01-01",
    position = CharacterTypes.PM,
    subordinates = listOf(frontEndTeamLead, backEndTeamLead)
)
val CRM = Employee (
    name = "Connor",
    isEmployed = true,
    dateOfBirth = "1995-01-01",
    position = CharacterTypes.CRM
)
val CTO = Employee (
    name = "Bonifaciy",
    isEmployed = true,
    dateOfBirth = "2010-01-01",
    position = CharacterTypes.CTO,
    subordinates = listOf(PM, CRM)
)
/**
 * 3. Создай функцию в которой:
 *    - сериализуй CTO в текст с настройкой prettyPrinting;
 *    - текст запиши в файл в корне проекта.
 */
private val jsonFormat = Json { prettyPrint = true }

fun saveToFile (emp: Employee) {
    val jsonText = jsonFormat.encodeToString(emp)
    File("CTO.json").writeText(jsonText)
}
/**
 * 4. Создай функцию в которой:
 *    - прочитай текст из файла;
 *    - десериализуй его в объект класса Employee;
 *    - распечатай в консоль.
 */
fun readFromFile(): Employee {
    val jsonText = File("CTO.json").readText()
    val restoreCTO = jsonFormat.decodeFromString<Employee>(jsonText)
    println(restoreCTO)
    return restoreCTO
}
/**
 * 5. Для любителей алгоритмов. Не обязательное для выполнения.
 *    - Прочитай текст из файла и десериализуй в объект класса Employee.
 *    - Сгруппируй всех сотрудников по их должности.
 *    - Выведи в консоль в виде секций: должность и имена сотрудников
 *      через запятую.
 *    - Получение всех сотрудников выполняется через рекурсивную функцию,
 *      которая принимает объект Employee, а возвращает список всех
 *      Employee без вложений.
 */
fun flattenEmployees(employee: Employee): List<Employee> {
    val cleanEmployee = employee.copy(subordinates = emptyList())
    val children = employee.subordinates.flatMap { flattenEmployees(it) }
    return listOf(cleanEmployee) + children
}

fun printGroupedByPosition() {
    val cto = readFromFile()
    flattenEmployees(cto)
        .groupBy { it.position }
        .forEach { (position, employees) ->
            val names = employees.joinToString(", ") { it.name }
            println("$position: $names")
        }
}

fun main() {
//    saveToFile(CTO)
    readFromFile()
}
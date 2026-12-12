package petrovsky.lessons.lesson26.homework

import java.io.File

fun main() {
//    Задача 1
//    Создайте текстовый файл workspace/task1/example.txt. Запишите в него строку "Hello, Kotlin!", а затем проверьте,
    //    существует ли файл. Реши задачу с использованием scope функции без создания переменной.
    val exists = File("workspace/task1/example.txt").apply {
        parentFile?.mkdirs()
        writeText("Hello, Kotlin!")
    }.exists()
//    Задача 2
//    Создайте директорию workspace/task2/testDir. Проверьте, является ли она директорией, и выведите её абсолютный путь.
    File("workspace/task2/workdir").apply {
        mkdirs()
        println("Is directory: $isDirectory")
        println("Absolute path: $absolutePath")
    }
//    Задача 3
//
//    Создайте директорию workspace/task3/structure. Внутри директории structure создайте папку myDir с двумя вложенными
//    поддиректориями subDir1 и subDir2. Проверьте, что myDir действительно содержит эти поддиректории. Используй scope
//    функции для минимизации создания переменных а так же метод file.resolve("myDir") для создания нового объекта File
//    путём добавления к существующему пути ещё одной секции. И так же для других директорий.
    File("workspace/task3/structure")
        .resolve("myDir")
        .apply {
            resolve("subDir1").mkdirs()
            resolve("subDir2").mkdirs()
        }
        .let { myDir ->
            val containsBoth = myDir.list()?.toSet()?.containsAll(listOf("subDir1", "subDir2")) == true
            println("Contains dubDir1 and subDir2: $containsBoth")
        }

//    Задача 4
//
//    Создайте директорию workspace/task4/temp. Внутри директории temp создайте несколько вложенных файлов и директорий.
//    Удалите директорию workspace/task4 со всем содержимым
    File("workspace/task4/deleteDir")
        .apply {
            resolve("testDir1").mkdirs()
            resolve("testDir2").mkdirs()
            resolve("file.txt").createNewFile()
        }.also { deleteDir ->
            println("List of dirs: ${deleteDir.list()?.toList()}")
        }.deleteRecursively().also { isDeleted ->
            println("Directory is deleted: $isDeleted")
        }


//    Задача 5
//
//    Создайте файл workspace/task5/config/config.txt. запишите в него список параметров (в формате ключ=значение),
//    а затем прочитайте файл и выведите только значения.

    File("workspace/task5/config/config.txt")
        .apply {
            parentFile.mkdirs()
            writeText(
                """
                    name=Alexander
                    lang=Kotlin
                    day=friday
                """.trimIndent()
            )
        }.forEachLine { line ->
            println(line.substringAfter("="))
        }
//    Задача 6
//
//    Пройди по всем вложенным директориям workspace и выведи в консоль сначала пути директорий, а потом пути файлов
File("workspace/task6/pathDir")
    .apply {
        resolve("testDir1").mkdirs()
        resolve("testDir1/testDir2").mkdirs()
        resolve("testDir1/file1.txt").createNewFile()
        resolve("file2.txt").createNewFile()
    }.walkTopDown()
    .partition { it.isDirectory }
    .let { (dirs,files) ->
        println("====Directory====")
        dirs.forEach { println(it.path) }
        println("\n====Files=====")
        files.forEach { println(it.path) }
    }
//    Задача 7
//
//    Создайте директорию workspace/task7/docs. Проверь, есть ли файл с именем readme.md. Если файла нет, создайте его и
//    запишите текст "This is a README file.". Проверьте текст в файле.
    File ("workspace/task7/docs")
        .apply { mkdirs() }
        .resolve("readme.md")
        .apply {
            if (!exists()) {
                writeText("This is a README file.")
            }
        }
        .let { file ->
            println("Content of file: ${file.readText()}")
        }
//    Задача 8
//
//    Создайте файлы
//
//    workspace/task8/data/1/4/prod/data14.mysql
//    workspace/task8/data/2/3/prod/data23.mysql
//    workspace/task8/data/5/2/prod/data52.mysql
//    Создайте директорию workspace/task8/backup и скопируйте туда файлы из workspace/task8/data сохраняя структуру
//    директорий. Для копирования используй метод copyTo. Для получения относительного пути начиная от data используй
//    relativeTo от пути до файла, передавая в него путь до базовой директории (то-есть data). Полученный relative
//    фрагмент можно присоединить к пути бэкапа через resolve и таким образом получить путь назначения копирования,
//    например workspace/task8/backup/1/4/prod/data14.mysql сохраняя весь относительный путь.
    val prodDir = File ("workspace/task8/data")
        .apply {
           listOf(
               "1/4/prod/data14.mysql",
               "1/4/prod/data23.mysql",
               "1/4/prod/data52.mysql"
           ).forEach { relativePath ->
               resolve(relativePath).apply {
                   parentFile?.mkdirs()
                   createNewFile()
               }
           }
        }
    val backupDir = File("workspace/task8/backup").apply { mkdirs() }

    prodDir.walkTopDown()
        .filter { it.isFile }
        .forEach { file ->
            val pathToTargetFile = file.relativeTo(prodDir)
            val targetFile = backupDir.resolve(pathToTargetFile)
            file.copyTo(targetFile,overwrite = true)
        }
}
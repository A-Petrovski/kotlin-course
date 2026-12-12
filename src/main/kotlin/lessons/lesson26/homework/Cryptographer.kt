package petrovsky.lessons.lesson26.homework

import java.io.File
import java.nio.file.Files
import java.nio.file.StandardCopyOption

//Задача "Шифровальщик"
//Цель задания:
//
//Практика работы с файлами в Kotlin.
//Использование интерфейсов и реализация классов в Kotlin.
//Задача:
//
//Вам необходимо создать простую систему шифрования файлов. Система должна уметь находить файлы по указанному расширению,
//шифровать содержимое найденных файлов и записывать зашифрованные данные в новые файлы. Оригинальные файлы нужно
//переместить в директорию backup с сохранением их относительных путей.
//
//Шаги реализации:
//
//Определите два интерфейса:
//
//FileProcessor с методами:
//findFilesByExtension(extension: String, directory: File): List<File>
//encryptFiles(files: List<File>, encryptor: Encryptor)
//moveToBackup(files: List<File>, backupDir: File, base: File)
//Encryptor с методом:
//encrypt(content: String): String
//Реализуйте два класса:
//
//FileProcessorImpl, реализующий FileProcessor.
//EncryptorImpl, реализующий Encryptor.
//Создайте класс EncryptionManager, который:
//
//Принимает объекты FileProcessor и Encryptor в своём конструкторе.
//Имеет метод encryptFilesInDirectory(directory: File, backupDir: File, extension: String), который инициирует процесс
//поиска, шифрования и перемещения файлов.
//Условия выполнения:
//
//Используйте простой алгоритм шифрования, например, сдвиг символов на фиксированное число позиций в алфавите.
//При перемещении файлов в директорию backup сохраняйте относительные пути файлов относительно исходной директории.
//Для тестирования создайте несколько тестовых файлов разных типов и выполните шифрование.
//Тестирование:
//
//Проверьте работу системы шифрования на разных директориях и файлах.
//Убедитесь, что зашифрованные файлы корректно создаются, а оригинальные файлы переносятся в директорию backup.
//Протестируйте систему на различных типах файлов и разных уровнях вложенности директорий.

interface FileProcessor {
    fun findFilesByExtension(extension: String, directory: File): List<File>
    fun encryptFiles(files: List<File>, encryptor: Encryptor)
    fun moveToBackup(files: List<File>, backupDir: File, base: File)
}

interface Encryptor {
    fun encrypt(content: String): String
}

class FileProcessorImpl : FileProcessor{
    override fun findFilesByExtension(extension: String, directory: File): List<File> {
        return directory.walkTopDown().filter {it.extension == extension }.toList ()
    }

    override fun encryptFiles(files: List<File>, encryptor: Encryptor) {
        files.forEach { file ->
            val content = file.readText()
            val encryptedContent = encryptor.encrypt(content)
            val newFileName = "${file.nameWithoutExtension}_enc.${file.extension}"
            val encryptedFile = file.parentFile.resolve(newFileName)

            encryptedFile.writeText(encryptedContent)
        }
    }

    override fun moveToBackup(files: List<File>, backupDir: File, base: File) {
        files.forEach { file ->
            val relativePath = file.relativeTo(base)
            val targetFile = backupDir.resolve(relativePath)
            targetFile.parentFile?.mkdirs()
            Files.move(
                file.toPath(),
                targetFile.toPath(),
                StandardCopyOption.REPLACE_EXISTING
            )
        }
    }

}

class EncryptorImpl(private val shift: Int = 3) : Encryptor {
    override fun encrypt(content:String): String {
        return content.map { char -> (char.code + shift).toChar()
        }
            .joinToString()
    }

}

class EncryptionManager(
    private val fileProcessor: FileProcessor,
    private val encryptor: Encryptor
) {
    fun encryptFilesInDirectory(directory: File, backupDir: File, extension: String) {
        val files = fileProcessor.findFilesByExtension(extension, directory)
        fileProcessor.encryptFiles(files, encryptor)
        fileProcessor.moveToBackup(files, backupDir, directory)
    }
}

fun main() {
    val file = File ("workspace/cryptographer/forEncrypt").apply {
        resolve("dir1Level1").mkdirs()
        resolve("dir2Level1/dir1Level2").mkdirs()
        resolve("file1Level1.txt").writeText("Welcome to the hotel California!")
        resolve("file2Level1.txt").writeText("Bloody human, do you know who I am?!")
        resolve("dir2Level1/dir1Level2/file3Level3.txt").writeText("I look like a little kitten. Meow!")
    }
    println("SOLUTION\n")

    val manager = EncryptionManager(
        fileProcessor = FileProcessorImpl(),
        encryptor = EncryptorImpl(shift = 10)
    )

    val rootDir = File("workspace/cryptographer")
    val sourceDir = rootDir.resolve("forEncrypt")
    val backupDir = rootDir.resolve("backup")

    manager.encryptFilesInDirectory(sourceDir,backupDir,"txt")

    println("=== В папке forEncrypt ===")
    sourceDir.walk().filter { it.isFile }.forEach {
        println("${it.relativeTo(sourceDir)} -> [${it.readText()}]")
    }

    println("\n=== В папке backup ===")
    backupDir.walk().filter { it.isFile }.forEach {
        println("${it.relativeTo(backupDir)} -> [${it.readText()}]")
    }

}


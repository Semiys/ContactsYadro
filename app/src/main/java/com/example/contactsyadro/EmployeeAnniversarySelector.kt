package com.example.contactsyadro

import java.time.DayOfWeek
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.time.temporal.ChronoUnit
import java.io.PrintStream

data class Employee(
    val name: String,
    var daysWorked: Int
)

class EmployeeAnniversarySelector {

    fun selectAnniversaries(
        employees: List<Employee>,
        currentDate: LocalDate = LocalDate.now(),
        startValue: Int = 1000,
        step: Int = 1000
    ): Map<LocalDate, List<String>> {

        val result = mutableMapOf<LocalDate, List<String>>()
        val monday = currentDate.with(DayOfWeek.MONDAY)

        for (i in 0..6) {
            val day = monday.plusDays(i.toLong())
            val anniversaries = mutableListOf<String>()

            for (employee in employees) {
                val daysPassed = ChronoUnit.DAYS.between(currentDate, day).toInt()
                val futureDays = employee.daysWorked + daysPassed

                if (futureDays >= startValue) {
                    val diff = futureDays - startValue
                    if (diff % step == 0) {
                        anniversaries.add("${employee.name} – $futureDays дней")
                    }
                }
            }

            result[day] = anniversaries
        }

        return result
    }

    fun printResult(result: Map<LocalDate, List<String>>) {
        val formatter = DateTimeFormatter.ofPattern("dd.MM")

        println("Дата      Текст")
        for ((date, anniversaries) in result.toSortedMap()) {
            val dateStr = date.format(formatter)
            if (anniversaries.isEmpty()) {
                println("$dateStr      ")
            } else {
                println("$dateStr      ${anniversaries.joinToString(" / ")}")
            }
        }
    }
}

fun main() {
    System.setOut(PrintStream(System.out, true, "UTF-8"))

    val employees = listOf(
        Employee("Иван Иванов", 993),
        Employee("Пётр Петров", 994),
        Employee("Алексей Сидоров", 995),
        Employee("Дмитрий Смирнов", 999),
        Employee("Сергей Кузнецов", 1000),
        Employee("Никита Попов", 1001),
        Employee("Андрей Васильев", 1993),
        Employee("Михаил Новиков", 1994),
        Employee("Владимир Фёдоров", 1995),
        Employee("Егор Морозов", 1996),
        Employee("Максим Волков", 2000),
        Employee("Роман Алексеев", 2001),
        Employee("Артём Лебедев", 2002),
        Employee("Кирилл Семёнов", 2005),
        Employee("Олег Егоров", 2006),
        Employee("Иван Петров", 2007),
        Employee("Пётр Иванов", 2008)
    )

    val selector = EmployeeAnniversarySelector()

    println("Выборка для понедельника (09.05.2026)")
    var date = LocalDate.of(2026, 5, 9)
    var result = selector.selectAnniversaries(employees, date)
    selector.printResult(result)

    println("\nВыборка для среды (11.05.2026)")
    date = LocalDate.of(2026, 5, 11)
    result = selector.selectAnniversaries(employees, date)
    selector.printResult(result)

    println("\nВыборка для пятницы (13.05.2026)")
    date = LocalDate.of(2026, 5, 13)
    result = selector.selectAnniversaries(employees, date)
    selector.printResult(result)
}

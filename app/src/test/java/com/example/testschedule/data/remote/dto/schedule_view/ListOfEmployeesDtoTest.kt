package com.example.testschedule.data.remote.dto.schedule_view

import com.google.gson.Gson
import org.junit.Assert.assertEquals
import org.junit.Test

class ListOfEmployeesDtoTest {
    @Test
    fun usesNamePartsWhenFioIsMissing() {
        val employee = parse(", \"middleName\": \"Иванович\"").toModel()

        assertEquals("Иванов Иван Иванович", employee.fio)
        assertEquals("i-ivanov", employee.urlId)
    }

    @Test
    fun usesFirstAndLastNameWhenFioAndMiddleNameAreNull() {
        val employee = parse(", \"fio\": null, \"middleName\": null").toModel()

        assertEquals("Иванов Иван", employee.fio)
    }

    @Test
    fun ignoresBlankFioAndMiddleName() {
        val employee = parse(", \"fio\": \" \", \"middleName\": \" \"").toModel()

        assertEquals("Иванов Иван", employee.fio)
    }

    @Test
    fun preservesDisplayNameFromOlderResponses() {
        val employee = parse(", \"fio\": \"Иванов И. И. (профессор)\"").toModel()

        assertEquals("Иванов И. И. (профессор)", employee.fio)
    }

    private fun parse(extraFields: String): ListOfEmployeesDto = Gson().fromJson(
        """
        {
            "id": 123,
            "urlId": "i-ivanov",
            "academicDepartment": ["Тестовая кафедра"],
            "firstName": "Иван",
            "lastName": "Иванов"$extraFields
        }
        """.trimIndent(),
        ListOfEmployeesDto::class.java,
    )
}

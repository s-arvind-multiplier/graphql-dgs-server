package com.example.graphql.datafetcher

import com.example.graphql.model.Student
import com.example.graphql.service.DataService
import com.netflix.graphql.dgs.DgsComponent
import com.netflix.graphql.dgs.DgsQuery

@DgsComponent
class StudentDataFetcher(
    private val dataService: DataService
) {

    @DgsQuery
    fun students(): List<Student> {
        return dataService.getAllStudents()
    }

    @DgsQuery
    fun student(id: String): Student? {
        return dataService.getStudentById(id)
    }
}


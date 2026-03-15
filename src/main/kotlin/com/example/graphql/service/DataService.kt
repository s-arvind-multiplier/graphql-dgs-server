package com.example.graphql.service

import com.example.graphql.model.College
import com.example.graphql.model.Student
import com.fasterxml.jackson.module.kotlin.jacksonObjectMapper
import com.fasterxml.jackson.module.kotlin.readValue
import org.springframework.stereotype.Service

@Service
class DataService {
    // jacksonObjectMapper() creates an ObjectMapper with KotlinModule pre-registered,
    // which is required for correct deserialization of Kotlin data classes.
    private val objectMapper = jacksonObjectMapper()
    private lateinit var students: List<Student>
    private lateinit var colleges: List<College>
    private lateinit var collegeMap: Map<String, College>

    init {
        loadData()
    }

    private fun loadData() {
        try {
            // Load from classpath (src/main/resources/data/) — works both locally and in a JAR.
            val collegesStream = javaClass.classLoader.getResourceAsStream("data/colleges.json")
                ?: throw RuntimeException("data/colleges.json not found in classpath")
            colleges = objectMapper.readValue(collegesStream)
            collegeMap = colleges.associateBy { it.id }

            val studentsStream = javaClass.classLoader.getResourceAsStream("data/students.json")
                ?: throw RuntimeException("data/students.json not found in classpath")
            students = objectMapper.readValue(studentsStream)

            println("Data loaded successfully: ${colleges.size} colleges, ${students.size} students")
        } catch (e: Exception) {
            println("Error loading data: ${e.message}")
            e.printStackTrace()
            students = emptyList()
            colleges = emptyList()
            collegeMap = emptyMap()
        }
    }

    fun getAllStudents(): List<Student> = students

    fun getStudentById(id: String): Student? = students.find { it.id == id }

    fun getAllColleges(): List<College> = colleges

    fun getCollegeById(id: String): College? = collegeMap[id]

    fun getCollegeByStudentId(collegeId: String): College? = collegeMap[collegeId]
}


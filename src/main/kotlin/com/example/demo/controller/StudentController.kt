package com.example.demo.controller

import com.example.demo.dto.StudentRequest
import com.example.demo.dto.StudentResponse
import com.example.demo.service.StudentService
import org.springframework.http.HttpStatus
import org.springframework.web.bind.annotation.*

@RestController
@RequestMapping("/students")
class StudentController(
    private val studentService: StudentService
) {

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    fun createStudent(
        @RequestBody request: StudentRequest
    ): StudentResponse {

        return studentService.createStudent(request)
    }

    @GetMapping
    fun getAllStudents(): List<StudentResponse> {

        return studentService.getAllStudents()
    }
}
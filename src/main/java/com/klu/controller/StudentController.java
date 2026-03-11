package com.klu.controller;

import org.springframework.web.bind.annotation.*;

import com.klu.exception.*;

@RestController
public class StudentController
{

    @GetMapping("/student/{id}")
    public String getStudent(@PathVariable int id)
    {
        if(id <= 0)
        {
            throw new InvalidInputException("Student ID must be positive");
        }

        if(id != 101)
        {
            throw new StudentNotFoundException("Student with ID " + id + " not found");
        }

        return "Student ID: 101, Name: Charitha, Course: CSE";
    }
}
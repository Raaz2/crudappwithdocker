package com.learndocker.crudstudentappwithdocker.controller;

import com.learndocker.crudstudentappwithdocker.repo.StudentRepo;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/students")
public class StudentController {
    private final StudentRepo repo;

    public StudentController(StudentRepo repo) {
        this.repo = repo;
    }

}


package com.esprit.Dependency.tpDependencyInjection.controller;

import com.esprit.Dependency.tpDependencyInjection.services.ToDoService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/*
 * Question 2 : Controller chargé dans le conteneur IoC Spring.
 * Injection de la dépendance ToDoService par constructeur.
 */
@RestController
@RequestMapping("/api/courses")
public class ToDoController {

    private final ToDoService toDoService;

    public ToDoController(ToDoService toDoService) {
        this.toDoService = toDoService;
    }

    @GetMapping
    public List<String> getCoursesList() {
        return toDoService.getCoursesList();
    }
}

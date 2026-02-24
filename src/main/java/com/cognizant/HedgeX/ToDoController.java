package com.cognizant.HedgeX;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/todo")
public class ToDoController {

    @Autowired                          // Dependency Injection
    private ToDoService todoService;

    @GetMapping("/get")
    String getTodo() {
        todoService.printTodos();
        //ToDoService todoService = new ToDoService();
        return "Todo";
    }




    @GetMapping("/hello")
    String saveHelloWorld() {
        return "Hello World!";
    }
    @GetMapping("/{id}")
    String getTodoById(@PathVariable long id) {
        return "Todo with Id " + id;
    }

    @GetMapping("")
    String getTodoByIdParam(@RequestParam("todoId") long id) {
        return "Todo with Id "+ id;
    }

    @PostMapping("/create")
    String createUser(@RequestBody String body) {
        return body;
    }

    @PutMapping("/{id}")
    String updateTodoById(@PathVariable long id) {
        return "Update Todo with Id " + id;
    }

    @DeleteMapping("/{id}")
    String deleteTodoById(@PathVariable long id) {
        return "Delete Todo with Id " + id;
    }
}

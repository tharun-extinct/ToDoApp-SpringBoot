package com.cognizant.HedgeX;

import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Service;

@Service
public class ToDoService {

    // Autowiring
    @Autowired
    private ToDoRepository todoRepository;

//    public ToDoService() {
//        todoRepository = new ToDoRepository();
//
//    }

    public void printTodos() {
        System.out.println(todoRepository.getAllTodos());
    }
}



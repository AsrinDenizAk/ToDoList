package com.asrin.todolist.api.controllers;

import com.asrin.todolist.business.abstracts.TodoService;

import com.asrin.todolist.core.utilities.results.DataResult;
import com.asrin.todolist.core.utilities.results.Result;
import com.asrin.todolist.entities.concretes.Todo;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin // React'ten gelen isteklere izin verir
@RequestMapping("api/todos")
public class TodosController {

    private TodoService todoService;

    public TodosController(TodoService todoService) {
        this.todoService = todoService;
    }

    @PostMapping("/add")
    public Result add(@RequestBody Todo todo) {
        return this.todoService.add(todo);
    }

    @GetMapping("/getall")
    public DataResult<List<Todo>> getall() {
        return this.todoService.getAll();
    }

    @GetMapping("/getbytitle")
    public DataResult<List<Todo>> getbytitle(@RequestParam String title) {
        return this.todoService.getByTitle(title);
    }

    @DeleteMapping("/delete")
    public Result delete(@RequestParam int id) {
        return this.todoService.delete(id);
    }

    @PutMapping("/update")
    public Result update(@RequestBody Todo todo) {
        return this.todoService.update(todo);
    }


}

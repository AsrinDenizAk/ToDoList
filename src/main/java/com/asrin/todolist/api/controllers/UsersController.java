package com.asrin.todolist.api.controllers;

import com.asrin.todolist.business.abstracts.UserService;
import com.asrin.todolist.core.entities.User;
import com.asrin.todolist.core.utilities.results.Result;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin
@RequestMapping("/api/users")
public class UsersController {

    private UserService userService;

    @Autowired
    public UsersController(UserService userService) {
        this.userService = userService;
    }


    @PostMapping("/add")
    public Result addUser(@Valid @RequestBody User user) {
        return this.userService.add(user);
    }

    @DeleteMapping("/delete")
    public Result deleteUser(@RequestBody int id) {
       return this.userService.delete(id);
    }

    @PutMapping("/update")
    public Result updateUser(@RequestBody User user) {
        return this.userService.update(user);
    }

    @PostMapping("/login")
    public Result login(@RequestBody User user) {
        return this.userService.login(user.getEmail(), user.getPassword());
    }
}

package com.asrin.todolist.business.abstracts;

import com.asrin.todolist.core.entities.User;
import com.asrin.todolist.core.utilities.results.Result;

public interface UserService {

    Result add(User user);
    Result delete(int id);
    Result update(User user);
    Result login(String email, String password);

}

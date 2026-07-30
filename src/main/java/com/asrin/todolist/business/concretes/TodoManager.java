package com.asrin.todolist.business.concretes;

import com.asrin.todolist.business.abstracts.TodoService;
import com.asrin.todolist.core.dataAccess.UserDao;
import com.asrin.todolist.core.entities.User;
import com.asrin.todolist.core.utilities.results.*;
import com.asrin.todolist.core.utilities.security.jwt.JwtService;
import com.asrin.todolist.dataAccess.abstracts.TodoDao;
import com.asrin.todolist.entities.concretes.Todo;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class TodoManager implements TodoService {

    @Autowired
    private JwtService jwtService;

    @Autowired
    private UserDao userDao;

    @Autowired
    private HttpServletRequest request; // Gelen HTTP isteğini yakalar

    private TodoDao todoDao;

    @Autowired
    public TodoManager(TodoDao todoDao) {
        this.todoDao = todoDao;
    }

    @Override
    public Result add(Todo todo) {
        //İstek başlığından (Header) Token'ı alıyoruz
        String authHeader = request.getHeader("Authorization");
        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            String token = authHeader.substring(7);
            int userId = jwtService.getUserIdFromToken(token);

            //Kullanıcıyı bulup göreve bağlıyoruz
            User user = userDao.findById(userId).orElse(null);
            if (user != null) {
                todo.setUser(user);
            }
        }

        this.todoDao.save(todo);
        return new SuccessResult("Todo başarıyla eklendi.");
    }

    @Override
    public DataResult<List<Todo>> getAll() {
        //İstek başlığından (Header) Token'ı alıyoruz
        String authHeader = request.getHeader("Authorization");
        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            String token = authHeader.substring(7);
            int userId = jwtService.getUserIdFromToken(token);

            //Sadece o kullanıcıya ait todoları getiriyoruz!
            List<Todo> todos = this.todoDao.findByUserId(userId);
            return new SuccessDataResult<>(todos, "Kullanıcının görevleri listelendi.");
        }

        return new ErrorDataResult<>(null, "Yetkilendirme hatası veya geçersiz token!");
    }

    @Override
    public DataResult<List<Todo>> getByTitle(String title) {
        return new SuccessDataResult<List<Todo>>(this.todoDao.getByTitleContainsIgnoreCase(title), "Görevler listelendi");
    }

    @Override
    public Result delete(int id) {
        return new SuccessResult("Görev silindi!");
    }

    @Override
    public Result update(Todo todo) {
        return new SuccessResult("Görev güncellenci!");
    }
}

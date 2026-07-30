package com.asrin.todolist.business.concretes;

import com.asrin.todolist.business.abstracts.UserService;
import com.asrin.todolist.core.dataAccess.UserDao;
import com.asrin.todolist.core.entities.User;
import com.asrin.todolist.core.utilities.results.*;
import com.asrin.todolist.core.utilities.security.jwt.JwtService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserManager implements UserService {

    private UserDao userDao;
    private PasswordEncoder passwordEncoder;
    private JwtService jwtService;

    @Autowired
    public UserManager(UserDao userDao, PasswordEncoder passwordEncoder, JwtService jwtService) {
        this.userDao = userDao;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    @Override
    public Result add(User user) {

        if (userDao.existsByEmail(user.getEmail())) {
            return new ErrorResult("Bu e-posta adresi ile zaten bir kayıt mevcut!");
        }

        //şifreyi BCrypt ile şifreleme
        String sifrelenmisParola = this.passwordEncoder.encode(user.getPassword());
        user.setPassword(sifrelenmisParola);

        this.userDao.save(user);
        return new SuccessResult("Kullanıcı başarıyla eklendi!");
    }

    @Override
    public Result delete(int id) {
        this.userDao.deleteById(id);
        return new SuccessResult("Kullanıcı Silindi!");
    }

    @Override
    public Result update(User user) {
        this.userDao.save(user);
        return new SuccessResult("Kullanıcı Güncellendi!");
    }

    @Override
    public DataResult<String> login(String email, String password) {
        User user = this.userDao.findByEmail(email);

        if (user == null) {
            return new ErrorDataResult<>(null, "Kullanıcı bulunamadı!");
        }

        boolean sifreDogruMu = this.passwordEncoder.matches(password, user.getPassword());

        if (!sifreDogruMu) {
            return new ErrorDataResult<>(null, "Hatalı şifre girdiniz!");
        }

        // şifre doğruysa token üret
        String token = jwtService.generateToken(user.getEmail(), user.getId());

        //başarılı mesajı ile tokenı gönder
        return new SuccessDataResult<>(token, "Giriş başarılı!");
    }
}

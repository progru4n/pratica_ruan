package com.ruan.frameblog.services;

import com.ruan.frameblog.models.Comment;
import com.ruan.frameblog.models.User;

import java.util.List;

public interface UserService {
    User save(User user);

    void delete(long id);

    User update(long id, User user);

    User get(long id);

    List<User> getAll();


    User get(Long id);

    User update(Long id, User user);

    void delete(Long id);
}

package com.ruan.frameblog.services;

import com.ruan.frameblog.models.Comment;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Service;

import java.util.List;


public interface CommentService {

    Comment send(Comment comment);

    Comment update(long id, Comment comment);

    void delete(long id);

    Comment save(Comment comment);

    List<Comment> getAll();

    Comment get(long id);
}

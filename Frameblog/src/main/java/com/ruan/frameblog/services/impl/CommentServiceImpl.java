package com.ruan.frameblog.services.impl;

import com.ruan.frameblog.models.Comment;
import com.ruan.frameblog.services.CommentService;
import org.springframework.amqp.core.AmqpTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import com.ruan.frameblog.services.UserService;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class CommentServiceImpl implements CommentService {
    @Autowired
    private AmqpTemplate amqpTemplate;

    @Autowired
    private UserService userService;

    @Value("${FrameBlog.rabbitmq.exchange}")
    private String exchange;

    @Value("${FrameBlog.rabbitmq.routingkey}")
    private String routingkey;

    @Override
    public Comment send(Comment comment) {
        comment.setUser(userService.get(comment.getUser().getUserId()));

        amqpTemplate.convertAndSend(exchange, routingkey, comment);
        System.out.println("Send msg = " + comment);
        return comment;
    }

    @Override
    public Comment update(long id, Comment comment) {
        return null;
    }

    @Override
    public void delete(long id) {

    }

    @Override
    public Comment save(Comment comment) {
        return null;
    }

    @Override
    public List<Comment> getAll() {
        return List.of();
    }

    @Override
    public Comment get(long id) {
        return null;
    }
}

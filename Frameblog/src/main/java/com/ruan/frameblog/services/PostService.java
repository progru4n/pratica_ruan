package com.ruan.frameblog.services;

import com.ruan.frameblog.models.Post;

import java.util.List;

public interface PostService {
    void delete(long id);

    Post update(long id, Post post);

    Post get(long id);

    List<Post> getAll();

    Post save(Post post);

    Post get(Long id);
}

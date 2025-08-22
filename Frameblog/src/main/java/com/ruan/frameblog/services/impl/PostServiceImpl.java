package com.ruan.frameblog.services.impl;

import com.ruan.frameblog.models.Post;
import com.ruan.frameblog.repositories.PostRepository;
import com.ruan.frameblog.repositories.TagRepository;
import com.ruan.frameblog.services.PostService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;

@Service
public class PostServiceImpl implements PostService {

    @Autowired
    private PostRepository postRepository;
    @Autowired
    private TagRepository tagRepository;

    @Override
    public Post save(final Post post) {
        Post existingPost = postRepository.findById(post.getPostId()).orElse(null);

        if (Objects.nonNull(existingPost)) {
            throw new RuntimeException("Existing Post");
        }

        Post entity = new Post(post.getPostId(), post.getTitle(), post.getContent(), post.getDate(), post.getUserId(), post.getTagId());
        return postRepository.save(entity);
    }

    @Override
    public void delete(long id) {

    }

    @Override
    public Post update(long id, Post post) {
        return null;
    }

    @Override
    public Post get(long id) {
        return null;
    }

    @Override
    public List<Post> getAll() {
        return postRepository.findAll();
    }

    @Override
    public Post get(final Long id) {
        return postRepository.findById(id).orElseThrow(
                () -> new EntityNotFoundException("Post not found")
        );
    }
}

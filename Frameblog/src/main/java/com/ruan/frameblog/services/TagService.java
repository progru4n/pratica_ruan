package com.ruan.frameblog.services;

import com.ruan.frameblog.models.Tag;

import java.util.List;

public interface TagService {
    void delete(long id);

    Tag update(long id, Tag tag);

    Tag get(long id);

    List<Tag> getAll();

    Tag save(Tag tag);

    Tag get(Long id);

    Tag update(Long id, Tag tag);

    void delete(Long id);
}

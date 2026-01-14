package com.blog.blog.service;

import com.blog.blog.model.Post;
import java.util.List;

public interface PostService {

    Post create(Post post);
    List<Post> findAll();
    Post findById(Long id);
    Post update(Long id, Post post);
    void delete(Long id);
}

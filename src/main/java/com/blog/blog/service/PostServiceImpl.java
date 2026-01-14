package com.blog.blog.service;

import com.blog.blog.model.Post;
import com.blog.blog.repository.PostRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PostServiceImpl implements PostService {

    private final PostRepository repository;

    public PostServiceImpl(PostRepository repository) {
        this.repository = repository;
    }

    @Override
    public Post create(Post post) {
        return repository.save(post);
    }

    @Override
    public List<Post> findAll() {
        return repository.findAll();
    }

    @Override
    public Post findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Post no encontrado"));
    }

    @Override
    public Post update(Long id, Post post) {
        Post existing = findById(id);
        existing.setTitulo(post.getTitulo());
        existing.setContenido(post.getContenido());
        return repository.save(existing);
    }

    @Override
    public void delete(Long id) {
        repository.deleteById(id);
    }
}
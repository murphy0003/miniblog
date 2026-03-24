package com.blog.manager.Controller;

import java.util.List;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.blog.manager.Models.Blog;
import com.blog.manager.Repository.BlogRepository;
import com.blog.manager.Repository.UserRepository;

@RestController
@RequestMapping("/api/blogs")
public class BlogController {
    @Autowired
    private BlogRepository blogRepository;
    @Autowired
    private UserRepository userRepository;

    @GetMapping
    public List<Blog> getAllActiveBlogs() {
        return blogRepository.findByIsDeletedFalse();
    }

    @PostMapping("/{userId}")
    public ResponseEntity<Blog> createBlog(@PathVariable UUID userId, @RequestBody Blog blog) {
        return userRepository.findById(userId)
            .map(user -> {
                blog.setCreatedBy(user);
                blog.setIsDeleted(false); 
                Blog savedBlog = blogRepository.save(blog);
                return ResponseEntity.ok(savedBlog);
            })
            .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{blogId}")
    public ResponseEntity<Blog> updateBlog(@PathVariable UUID blogId, @RequestBody Blog blogRequest) {
        return blogRepository.findById(blogId)
            .map(blog -> {
                blog.setTitle(blogRequest.getTitle());
                blog.setDescription(blogRequest.getDescription());
                Blog updatedBlog = blogRepository.save(blog);
                return ResponseEntity.ok(updatedBlog);
            })
            .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{blogId}")
    public ResponseEntity<?> softDeleteBlog(@PathVariable UUID blogId) {
        return blogRepository.findById(blogId)
            .map(blog -> {
                blog.setIsDeleted(true); 
                blogRepository.save(blog);
                return ResponseEntity.ok().build();
            })
            .orElse(ResponseEntity.notFound().build());
    }
}

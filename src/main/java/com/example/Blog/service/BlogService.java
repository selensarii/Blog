package com.example.Blog.service;

import com.example.Blog.entity.BlogPost;
import com.example.Blog.entity.User;
import com.example.Blog.repository.BlogRepository;
import com.example.Blog.repository.UserRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class BlogService {

    private final BlogRepository blogPostRepository;
    private final UserRepository userRepository; // Yazar bilgisini almak için

    public BlogService(BlogRepository blogPostRepository, UserRepository userRepository) {
        this.blogPostRepository = blogPostRepository;
        this.userRepository = userRepository;
    }

    public List<BlogPost> getAll() {
        return blogPostRepository.findAll();
    }

    public Optional<BlogPost> getById(Long id) {
        return blogPostRepository.findById(id);
    }

    // Yazarın kimliğini alarak yeni post oluşturma metodu
    public BlogPost create(BlogPost post, String username) {
        User author = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Postu oluşturan yazar bulunamadı: " + username));
        post.setAuthor(author);
        return blogPostRepository.save(post);
    }

    public BlogPost update(Long id, BlogPost newPost) {
        return blogPostRepository.findById(id).map(post -> {
            post.setTitle(newPost.getTitle());
            post.setContent(newPost.getContent());
            return blogPostRepository.save(post);
        }).orElseThrow(() -> new RuntimeException("Güncellenecek blog yazısı bulunamadı: " + id));
    }

    public void delete(Long id) {
        blogPostRepository.deleteById(id);
    }

    public List<BlogPost> search(String keyword) {
        return blogPostRepository.findByTitleContainingIgnoreCase(keyword);
    }
}
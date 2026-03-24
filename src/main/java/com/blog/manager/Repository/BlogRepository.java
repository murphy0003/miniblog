package com.blog.manager.Repository;
import java.util.List;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.blog.manager.Models.Blog;

@Repository
public interface BlogRepository extends JpaRepository<Blog, UUID> {
    List<Blog> findByIsDeletedFalse();
    List<Blog> findByCreatedBy_Id(UUID id);
}

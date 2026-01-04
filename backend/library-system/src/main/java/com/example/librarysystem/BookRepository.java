package com.example.librarysystem; // 保留你自己的包名

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface BookRepository extends JpaRepository<Book, Long> {
    // 自动生成 SQL：根据书名包含关键词查询
    List<Book> findByTitleContaining(String keyword);
}
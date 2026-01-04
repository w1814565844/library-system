package com.example.librarysystem; // 保留你自己的包名

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/books")
@CrossOrigin(origins = "*") // 允许前端网页跨域访问
public class BookController {

    @Autowired
    private BookRepository bookRepository;

    // 1. 获取图书列表 (支持 ?keyword=xxx 搜索)
    @GetMapping
    public List<Book> getBooks(@RequestParam(required = false) String keyword) {
        if (keyword != null && !keyword.isEmpty()) {
            return bookRepository.findByTitleContaining(keyword);
        }
        return bookRepository.findAll();
    }

    // 2. 借书接口
    @PostMapping("/{id}/borrow")
    public String borrowBook(@PathVariable Long id) {
        return bookRepository.findById(id).map(book -> {
            if (book.getStock() > 0) {
                book.setStock(book.getStock() - 1);
                bookRepository.save(book);
                return "success";
            } else {
                return "库存不足";
            }
        }).orElse("图书不存在");
    }
}
package kz.com.project.service.impl;

import kz.com.project.Dto.BookDto;
import kz.com.project.Dto.CartDTO;
import kz.com.project.Dto.OrderDTO;
import kz.com.project.mapper.BookMapper;
import kz.com.project.model.Book;
import kz.com.project.repository.BookRepository;
import kz.com.project.service.BookService;
import kz.com.project.service.CartService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;
    private final BookMapper bookMapper;

    @Override
    public List<BookDto> getAll() {
        return bookMapper.toDtoList(bookRepository.findAll());
    }

    @Override
    public BookDto getById(Long id) {
        return bookMapper.toDto(
                bookRepository.findById(id)
                        .orElseThrow(() -> new RuntimeException("Book not found"))
        );
    }

    @Override
    public BookDto create(BookDto dto) {
        return bookMapper.toDto(
                bookRepository.save(bookMapper.toEntity(dto))
        );
    }

    @Override
    public BookDto update(Long id, BookDto dto) {
        Book book = bookRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Book not found"));

        book.setTitle(dto.getTitle());
        book.setAuthor(dto.getAuthor());
        book.setGenre(dto.getGenre());
        book.setYear(dto.getYear());
        book.setPrice(dto.getPrice());

        if (dto.getImageUrl() != null) {
            book.setImageUrl(dto.getImageUrl());
        }

        return bookMapper.toDto(bookRepository.save(book));
    }

    @Override
    public void delete(Long id) {
        bookRepository.deleteById(id);
    }
}

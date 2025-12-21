package kz.com.project.mapper;

import kz.com.project.Dto.BookDto;
import kz.com.project.model.Book;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface BookMapper {

    BookDto toDto(Book book);
    Book toEntity(BookDto bookDto);
    List<BookDto> toDtoList(List<Book> bookList);
    List<Book> toEntityList(List<BookDto> bookDtoList);
}

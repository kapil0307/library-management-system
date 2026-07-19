package net.REST.LMS.mapper;

import net.REST.LMS.dto.BookRequestDto;
import net.REST.LMS.dto.BookResponseDto;
import net.REST.LMS.entity.Book;
import org.springframework.stereotype.Component;

@Component
public class BookMapper {

    public static Book toBook(BookRequestDto bookRequestDto) {
        return new Book(
                null,
                bookRequestDto.getTitle(),
                bookRequestDto.getAuthor(),
                bookRequestDto.getCategory(),
                bookRequestDto.getTotalCopies(),
                bookRequestDto.getTotalCopies()
        );
    }

    public BookResponseDto toResponseDto(Book book) {
        return new BookResponseDto(
                book.getBookId(),
                book.getTitle(),
                book.getAuthor(),
                book.getCategory(),
                book.getTotalCopies(),
                book.getAvailableCopies()
        );
    }
}

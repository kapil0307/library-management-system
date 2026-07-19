package net.REST.LMS.services;

import lombok.AllArgsConstructor;
import net.REST.LMS.dto.BookRequestDto;
import net.REST.LMS.dto.BookResponseDto;
import net.REST.LMS.entity.Book;
import net.REST.LMS.exception.BookNotFoundException;
import net.REST.LMS.mapper.BookMapper;
import net.REST.LMS.repository.BookRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class BookService {

    private BookMapper bookMapper;
    private BookRepo bookRepo;



    public BookResponseDto addBook(BookRequestDto requestDto) {
        Book book = BookMapper.toBook(requestDto);
        Book savedBook = bookRepo.save(book);

        return  bookMapper.toResponseDto(savedBook);
    }


    public List<BookResponseDto> gellAllBook(){
        return bookRepo.findAll().stream().map(bookMapper::toResponseDto).toList();
    }


    public BookResponseDto getBookById(Long id){
        Book book=bookRepo.findById(id)
                .orElseThrow(() -> new BookNotFoundException("Book with id: "+id+" not found"));

        return bookMapper.toResponseDto(book);
    }

    public BookResponseDto updateBookById(Long id, BookRequestDto requestDto){
        Book book= bookRepo.findById(id).
                orElseThrow(() -> new BookNotFoundException("Book with id: "+id+" not found"));

        int oldTotalCopies = book.getTotalCopies();
        int oldAvailableCopies = book.getAvailableCopies();
        int newTotalCopies = requestDto.getTotalCopies();

        int difference = newTotalCopies - oldTotalCopies;
        int newAvailableCopies = oldAvailableCopies +  difference;

        if(newAvailableCopies < 0){
            throw new IllegalArgumentException("Total copies Cannot be less than Borrowed copies");
        }

        book.setTitle(requestDto.getTitle());
        book.setAuthor(requestDto.getAuthor());
        book.setCategory(requestDto.getCategory());
        book.setTotalCopies(newTotalCopies);
        book.setAvailableCopies(newAvailableCopies);

        Book UpdatedBook = bookRepo.save(book);

        return bookMapper.toResponseDto(book);
    }

    public void deleteBookById(Long id){
        Book book = bookRepo.findById(id)
                .orElseThrow(() -> new BookNotFoundException("Book with id: "+id+" not found"));

        bookRepo.delete(book);
    }

}

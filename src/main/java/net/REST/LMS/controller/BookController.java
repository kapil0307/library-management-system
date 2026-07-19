package net.REST.LMS.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import net.REST.LMS.dto.BookRequestDto;
import net.REST.LMS.dto.BookResponseDto;
import net.REST.LMS.entity.Book;
import net.REST.LMS.services.BookService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
@RequiredArgsConstructor
public class BookController {

    private final BookService bookService;

    @PostMapping()
    public ResponseEntity<BookResponseDto> addBook(@Valid @RequestBody BookRequestDto bookRequestDto) {

        BookResponseDto bookResponse = bookService.addBook(bookRequestDto);
        return new ResponseEntity<>(bookResponse, HttpStatus.CREATED);
    }

    @GetMapping()
    public ResponseEntity<List<BookResponseDto>> findAllBooks() {
        List<BookResponseDto> allBooks= bookService.gellAllBook();

        return new ResponseEntity<>(allBooks, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<BookResponseDto> findBookById(@PathVariable Long id){
        BookResponseDto book = bookService.getBookById(id);
        return new ResponseEntity<>(book, HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<BookResponseDto> updateBookById(@PathVariable Long id,
                                                      @Valid @RequestBody BookRequestDto requestDto){

        BookResponseDto updatedBook = bookService.updateBookById(id, requestDto);
        return new ResponseEntity<>(updatedBook, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBookById(@PathVariable Long id){
        bookService.deleteBookById(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}

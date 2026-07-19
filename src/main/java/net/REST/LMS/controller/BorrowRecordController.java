package net.REST.LMS.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import net.REST.LMS.dto.BorrowRecordRequestDto;
import net.REST.LMS.dto.BorrowRecordResponseDto;
import net.REST.LMS.services.BorrowRecordService;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/borrowrecord")
@RequiredArgsConstructor
public class BorrowRecordController {

    private final BorrowRecordService borrowRecordService;

    @PostMapping
    public ResponseEntity<BorrowRecordResponseDto> addRecord(@Valid @RequestBody
                                                                 BorrowRecordRequestDto requestDto){
        BorrowRecordResponseDto record = borrowRecordService.issueBook(requestDto);
        return new ResponseEntity<>(record, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<BorrowRecordResponseDto>> getAllRecords(){
        List<BorrowRecordResponseDto> records= borrowRecordService.getAllRecords();
        return new ResponseEntity<>(records, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<BorrowRecordResponseDto> getRecordById(@PathVariable Long id){
        BorrowRecordResponseDto record = borrowRecordService.getRecordById(id);
        return new ResponseEntity<>(record, HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<BorrowRecordResponseDto> updateRecord(@PathVariable Long id){
        BorrowRecordResponseDto borrow = borrowRecordService.returnBook(id);
        return new ResponseEntity<>(borrow, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRecord(@PathVariable Long id){
        borrowRecordService.deleteRecord(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}

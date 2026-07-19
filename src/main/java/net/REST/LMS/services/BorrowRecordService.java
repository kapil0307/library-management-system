package net.REST.LMS.services;

import lombok.AllArgsConstructor;
import net.REST.LMS.dto.BorrowRecordRequestDto;
import net.REST.LMS.dto.BorrowRecordResponseDto;
import net.REST.LMS.entity.Book;
import net.REST.LMS.entity.BorrowRecord;
import net.REST.LMS.entity.Member;
import net.REST.LMS.exception.*;
import net.REST.LMS.mapper.BorrowRecordMapper;
import net.REST.LMS.repository.BookRepo;
import net.REST.LMS.repository.BorrowRecordRepo;
import net.REST.LMS.repository.MemberRepo;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Service
@AllArgsConstructor
public class BorrowRecordService {

    private final BorrowRecordRepo borrowRecordRepo;
    private final BookRepo bookRepo;
    private final MemberRepo memberRepo;
    private final BorrowRecordMapper borrowRecordMapper;

    @Transactional
    public BorrowRecordResponseDto issueBook(BorrowRecordRequestDto requestDto){

        Book book = bookRepo.findById(requestDto.getBookId())
                .orElseThrow(()-> new BookNotFoundException("Book with id "+requestDto.getBookId()+" is not availabe."));

        Member member= memberRepo.findById(requestDto.getMemberId())
                .orElseThrow(()-> new MemberNotFoundException("Member with id "+requestDto.getMemberId()+" is not availabe."));

        if(book.getAvailableCopies()<=0) {
            throw new NoAvalableCopiesFoundException("There is no available copies of this book");
        }
        boolean alreadyIssued = borrowRecordRepo.existsByBookBookIdAndMemberMemberIdAndReturnDateIsNull(book.getBookId(),
                                                                                                    member.getMemberId());

        if(alreadyIssued){
            throw new SameMemberSameBookIssuedException("The book with id "+ book.getBookId()+
                                                        " is already issued to member with id "
                                                        +member.getMemberId());
        }

            book.setAvailableCopies(book.getAvailableCopies()-1);
            bookRepo.save(book);

            BorrowRecord borrowRecord = new BorrowRecord();
            borrowRecord.setBook(book);
            borrowRecord.setMember(member);
            borrowRecord.setIssueDate(LocalDate.now());
            borrowRecord.setDueDate(requestDto.getDueDate());
            borrowRecord.setReturnDate(null);

        BorrowRecord saved= borrowRecordRepo.save(borrowRecord);
        return borrowRecordMapper.toResponseDto(saved);
    }

    public List<BorrowRecordResponseDto> getAllRecords(){
        return borrowRecordRepo.findAll().stream().map(borrowRecordMapper::toResponseDto).toList();
    }

    public BorrowRecordResponseDto getRecordById(Long id){
        BorrowRecord record = borrowRecordRepo.findById(id)
                .orElseThrow(()-> new BorrowRecordNotFoundException("Borrow record with id "+id+" not found"));
        return borrowRecordMapper.toResponseDto(record);
    }

    @Transactional
    public BorrowRecordResponseDto returnBook(Long id){

        BorrowRecord record = borrowRecordRepo.findById(id)
                .orElseThrow(()-> new BorrowRecordNotFoundException("Borrow record with id "+id+" not found"));

        if(record.getReturnDate()!=null){
            throw new BookAlreadyReturnedException("Book with borrow record id "+record.getId()+" is already returned");
        }
        Book book = record.getBook();

        record.setReturnDate(LocalDate.now());
        book.setAvailableCopies(book.getAvailableCopies()+1);

        bookRepo.save(book);
        BorrowRecord saved = borrowRecordRepo.save(record);
        return borrowRecordMapper.toResponseDto(saved);
    }

    public void deleteRecord(Long id){
        BorrowRecord record = borrowRecordRepo.findById(id)
                .orElseThrow(()->new BorrowRecordNotFoundException("Borrow record with id "+id+" not found"));
        borrowRecordRepo.delete(record);
    }

}

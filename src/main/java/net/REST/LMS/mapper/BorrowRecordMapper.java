package net.REST.LMS.mapper;

import net.REST.LMS.dto.BorrowRecordRequestDto;
import net.REST.LMS.dto.BorrowRecordResponseDto;
import net.REST.LMS.entity.Book;
import net.REST.LMS.entity.BorrowRecord;
import net.REST.LMS.entity.Member;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class BorrowRecordMapper {

    public BorrowRecord toEntity(BorrowRecordRequestDto  requestDto, Book book, Member member) {
        return new BorrowRecord(
              null,
              LocalDate.now(),
              requestDto.getDueDate(),
              null,
              book,
              member
        );
    }

    public BorrowRecordResponseDto toResponseDto(BorrowRecord borrowRecord) {
        return new BorrowRecordResponseDto(
                borrowRecord.getId(),
                borrowRecord.getIssueDate(),
                borrowRecord.getDueDate(),
                borrowRecord.getReturnDate(),
                borrowRecord.getBook().getBookId(),
                borrowRecord.getBook().getTitle(),
                borrowRecord.getMember().getMemberId(),
                borrowRecord.getMember().getMemberName()

        );
    }
}

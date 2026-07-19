package net.REST.LMS.repository;

import net.REST.LMS.entity.BorrowRecord;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BorrowRecordRepo extends JpaRepository<BorrowRecord,Long> {

    public boolean existsByBookBookIdAndMemberMemberIdAndReturnDateIsNull(Long bookId, Long memberId);
}

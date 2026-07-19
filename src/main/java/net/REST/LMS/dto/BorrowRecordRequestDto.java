package net.REST.LMS.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Future;


import java.time.LocalDate;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class BorrowRecordRequestDto {

    @NotNull(message="BookId cannot be null")
    @Positive(message = "BookId cannot be negative")
    private Long bookId;

    @NotNull(message = "MemberId cannot be null")
    @Positive(message = "MemberId cannot be negative")
    private Long memberId;

    @NotNull(message="Due Date cannot be null")
    @Future(message = "Due date must be in the future")
    private LocalDate dueDate;
}

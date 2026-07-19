package net.REST.LMS.dto;

import lombok.*;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class BookResponseDto {

    private Long id;
    private String title;
    private String author;
    private String category;
    private Integer totalCopies;
    private Integer availableCopies;

}

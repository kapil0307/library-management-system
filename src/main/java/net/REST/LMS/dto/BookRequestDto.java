package net.REST.LMS.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class BookRequestDto {

    @NotNull(message="Title cannnot be null")
    private String title;

    @NotNull(message="Author name cannot be null")
    private String author;

    @NotBlank(message ="category cannot be null")
    private String category;

    @NotNull(message = "Total copies cannot be null")
    @Positive(message ="Numbers cannot be in negative")
    private Integer totalCopies;
}

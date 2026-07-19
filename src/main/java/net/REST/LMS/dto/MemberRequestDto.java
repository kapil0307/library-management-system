package net.REST.LMS.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor

public class MemberRequestDto {

    @NotBlank(message="Member name cannot be blank")
    private String memberName;

    @NotBlank(message="Member email cannot be blank")
    @Email(message = "Enter a valid Email")
    private String memberEmail;

    @NotBlank(message = "Phone no. cannot be blank")
    @Pattern(
            regexp = "^[0-9]{10}$",
            message = "Phone number must contain exactly 10 digits"
    )
    private String memberPhone;
}

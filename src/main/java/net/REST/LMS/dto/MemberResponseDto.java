package net.REST.LMS.dto;


import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class MemberResponseDto {

    private Long memberId;
    private String memberName;
    private String memberEmail;
    private String memberPhone;
}

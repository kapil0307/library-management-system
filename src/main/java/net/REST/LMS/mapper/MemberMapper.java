package net.REST.LMS.mapper;

import net.REST.LMS.dto.MemberRequestDto;
import net.REST.LMS.dto.MemberResponseDto;
import net.REST.LMS.entity.Member;
import org.springframework.stereotype.Component;

@Component
public class MemberMapper {

    public Member toEntity(MemberRequestDto memberRequestDto) {
        return new Member(
          null,
          memberRequestDto.getMemberName(),
          memberRequestDto.getMemberEmail(),
          memberRequestDto.getMemberPhone()
        );
    }

    public MemberResponseDto toResponseDto(Member member){
        return new MemberResponseDto(
                  member.getMemberId(),
                  member.getMemberName(),
                  member.getMemberEmail(),
                  member.getMemberPhone()
        );
    }
}

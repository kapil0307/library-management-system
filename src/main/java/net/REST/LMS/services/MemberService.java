package net.REST.LMS.services;

import lombok.AllArgsConstructor;
import net.REST.LMS.dto.MemberRequestDto;
import net.REST.LMS.dto.MemberResponseDto;
import net.REST.LMS.entity.Member;
import net.REST.LMS.exception.MemberNotFoundException;
import net.REST.LMS.mapper.MemberMapper;
import net.REST.LMS.repository.MemberRepo;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class MemberService {

    private final MemberRepo memberRepo;
    private final MemberMapper memberMapper;

    public MemberResponseDto addMember(MemberRequestDto requestDto){
        Member member = memberMapper.toEntity(requestDto);
        Member savedMember = memberRepo.save(member);

        return memberMapper.toResponseDto(savedMember);
    }

    public List<MemberResponseDto> getAllMembers(){
        return memberRepo.findAll().stream().map(memberMapper::toResponseDto).toList();
    }

    public MemberResponseDto getMemberById(Long id){
        Member member = memberRepo.findById(id)
                .orElseThrow(() -> new MemberNotFoundException("Member with id: "+id+" not found"));

        return memberMapper.toResponseDto(member);
    }


    public MemberResponseDto updateMember(Long id, MemberRequestDto requestDto){
        Member member = memberRepo.findById(id)
                .orElseThrow(()->new MemberNotFoundException("Member with id: "+id+" not found"));

        member.setMemberName(requestDto.getMemberName());
        member.setMemberEmail(requestDto.getMemberEmail());
        member.setMemberPhone(requestDto.getMemberPhone());

        Member updatedMember = memberRepo.save(member);
        return memberMapper.toResponseDto(updatedMember);
    }

    public void deleteMember(Long id){
        Member member=memberRepo.findById(id)
                        .orElseThrow(()-> new MemberNotFoundException("Member with id: "+id+" not found"));
        memberRepo.delete(member);
    }
}

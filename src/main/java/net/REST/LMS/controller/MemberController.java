package net.REST.LMS.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import net.REST.LMS.dto.MemberRequestDto;
import net.REST.LMS.dto.MemberResponseDto;
import net.REST.LMS.services.MemberService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/member")
@RequiredArgsConstructor
public class MemberController {

    private final MemberService memberService;

    @PostMapping
    public ResponseEntity<MemberResponseDto> addMember(@RequestBody @Valid MemberRequestDto requestDto){
        MemberResponseDto member = memberService.addMember(requestDto);
        return new ResponseEntity<>(member, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<MemberResponseDto>> getAllMembers(){
        List<MemberResponseDto> members = memberService.getAllMembers();
        return new ResponseEntity<>(members, HttpStatus.OK);
    }

    @GetMapping("/{id}")
    public ResponseEntity<MemberResponseDto> getMemberById(@PathVariable Long id){
        MemberResponseDto member = memberService.getMemberById(id);
        return new ResponseEntity<>(member, HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<MemberResponseDto> updateMemberById(@PathVariable Long id,
                                                              @RequestBody MemberRequestDto requestDto){
        MemberResponseDto member = memberService.updateMember(id, requestDto);
        return new ResponseEntity<>(member, HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMember(@PathVariable Long id){
        memberService.deleteMember(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

}

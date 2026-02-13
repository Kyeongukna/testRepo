package com.example.demo.domain.member;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/members")
public class MemberController {

    private final MemberService memberService;

    @PostMapping
    public Long createMember(
            @RequestParam String name,
            @RequestParam String email) {

        return memberService.save(name, email);
    }
}

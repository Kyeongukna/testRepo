package com.example.demo.domain.member;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class MemberService {

    private final MemberRepository memberRepository;

    public Long save(String name, String email) {

        Member member = Member.builder()
                .name(name)
                .email(email)
                .build();

        return memberRepository.save(member).getId();
    }
}


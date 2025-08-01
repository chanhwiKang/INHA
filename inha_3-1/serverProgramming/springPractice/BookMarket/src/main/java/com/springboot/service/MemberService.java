package com.springboot.service;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import com.springboot.domain.Member;
import com.springboot.repository.MemberRepository;
import jakarta.transaction.Transactional;

import java.util.Optional;

@Service
@Transactional
@RequiredArgsConstructor
public class MemberService implements UserDetailsService {

    private final MemberRepository memberRepository;

    // 회원 저장
    public Member saveMember(Member member) {
        if (memberRepository.findByMemberId(member.getMemberId()) != null) {
            System.out.println("이미 존재하는 회원이므로 저장하지 않습니다: " + member.getMemberId());
            return null;
        }
        return memberRepository.save(member);
    }


    // memberId로 회원 가져오기
    public Member getMemberById(String memberId) {
        return memberRepository.findByMemberId(memberId);
    }

    // 회원 삭제
    public void deleteMember(String memberId) {
        Member member = memberRepository.findByMemberId(memberId);
        if (member != null) {
            memberRepository.deleteById(member.getNum());
        } else {
            throw new IllegalArgumentException("존재하지 않는 회원입니다: " + memberId);
        }
    }

    // 중복 회원 검증
    private void validateDuplicateMember(Member member) {
        boolean exists = memberRepository.findByMemberId(member.getMemberId()) != null;
        if (exists) {
            throw new IllegalStateException("이미 가입된 회원입니다: " + member.getMemberId());
        }
    }

    // Spring Security용 회원 인증
    @Override
    public UserDetails loadUserByUsername(String memberId) throws UsernameNotFoundException {
        Member member = memberRepository.findByMemberId(memberId);
        if (member == null) {
            throw new UsernameNotFoundException("사용자를 찾을 수 없습니다: " + memberId);
        }
        String authorityString = "ROLE_" + member.getRole().toString();

        return User.builder()
                .username(member.getMemberId())
                .password(member.getPassword())
                .authorities("ROLE_" + member.getRole().toString())
                .build();
        
    }
}

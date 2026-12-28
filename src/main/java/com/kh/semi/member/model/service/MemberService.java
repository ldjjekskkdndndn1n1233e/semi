package com.kh.semi.member.model.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.kh.semi.exption.DuplicateIdExcepion;
import com.kh.semi.exption.FailInsertMemberException;
import com.kh.semi.member.model.dao.MemberMapper;
import com.kh.semi.member.model.dto.MemberDto;
import com.kh.semi.member.model.vo.Member;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor

public class MemberService {
	private final MemberMapper memberMapper;
	private final PasswordEncoder passwordEncoder;
	//1추적이 쉽다: 값이 정해지는 곳이 생성자 한곳이 생성자 한군데
	//2. 만들다 만 객체가 없다 .final 필드는 생성자에서 채워줘야 컴파일이 가능 구동시점에 문제을 파악 할수있음
	
	//3.다른곳에 넘겨줘도 안전함
	//4.동시의 써도 안전함
	
	@Transactional(readOnly = true)//전부 성공하거나 전부 취소
	public void insertMember(MemberDto member) {
		int count = memberMapper.countByMemberId(member.getMemberID());
		
		if(count > 0) {
			throw new DuplicateIdExcepion("이미 존재하는 아이디 입니다.");
			/*
			 * @Transactional 없이 실행: 예외가 발생해도DB에 회원이 저장
			 *  @Transactional 붙이고 실행
			 */
		}
		
		/*Member m = Member.builder()
				.memberId(member.getGetMemberId())
				.memberPwd(passwordEncoder.encode(member.getMemberPwd()))
				.member(member.getMemberName())
				.role("ROLE_USER")
				.build();
				
		*/
		Member m = Member.create(member.getMemberID(),
				passwordEncoder.encode(member.getMemberPwd()),
				member.getMemberName());
		/*
		 * 일                      어디서                      이유
		 * ------------------------------------------------------------------------------
		 * 아이디 중복 검사            service                   DB를 다녀봐야 알수있음
		 * ------------------------------------------------------------------------------
		 * 비밀번호 암호화             service         PasswordEncorder는 스프링 빈이라member가 가질수 없음
		 * -----------------------------------------------------------------------------------
		 * 새회원은 ROLE_USER         Domain      자기값으로만 정해지는 규칙
		 * -----------------------------------------------------------------------------------
		 * 
		 * 
		 */
		
		int result = memberMapper.insertMember(m);
		
		if(result <1 ) {
			throw new FailInsertMemberException("일부로 낸 예외");
		}
		
		
		
		}
	//public void aaa() {
		//insertMember(null);
	//}
	

	

}

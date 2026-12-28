package com.kh.semi.member.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kh.semi.member.model.dto.MemberDto;
import com.kh.semi.member.model.service.MemberService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/api/members")
@RequiredArgsConstructor
public class MemberController {
	private final MemberService memberService;
	
	@PostMapping
	public ResponseEntity<Void> insertMember(@Valid @RequestBody MemberDto memberDto){
		log.info("{}",memberService.getClass());
		memberService.insertMember(memberDto);
		return ResponseEntity.status(201).build();
	}
	/*
	 * 로그인 -> 인증<Authentication
	 * 서버는 DB까지가서 시용자가 입력한 아이디가 테이블 컬럼에 존재하는지 검증
	 * 아이디가 존재하면 사용자의 정보를 조회하여 서비스로 반환
	 * 사용자가 입력한 비번 평문과 디비에서 조회에온 비번 암호를 일치하면 서버메모리(http session)에 저장
	 * 
	 * 인증된 사용자의 다음 요청은 반드시 그 사용자의 세션이 살아있는같은 서버 인스턴트로 돌아온다 클라이언트는 쿠키를 자동으로 실어 보낼 능력이있다
	 * 서버가 두대로 늘어나면 무었이 무너질까?
	 * 처리량엔 한계 => 
	 * 좋은 서버 로 바꾸거나(오답), 두개로 만들거나=> 스티키세션
	 * 부하 불견형
	 * 인스턴스 장애에대한 직접 노출
	 * 무중단 배포도 어려움
	 * 
	 * 브라우저가 아닌 클라이언트
	 * 모바일앱 (ios/Android):UrlSession OkHttp(CookieJar)->앱이 종료되거나 다시 설치 되면 쿠키 저장소가 초기화
	 * 분리매포된 spa (react vue)->origin이 다름 (프로토콜 도메인 포트가 모두같음)
	 * 
	 * 
	 * 원인: 서버가 클라이언트의 정보를 들고있음 
	 * 인증된 사용자의 정보를 서버에서 보관하지 말자 > 모든 요청이 자기스스로를 증명하게 만들자 토큰기반인증방식
	 */

}

package com.kh.semi.auth.model.service;



import java.util.Map;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.core.token.TokenService;
import org.springframework.stereotype.Service;

//import com.kh.semi.auth.model.dto.LoginResponseDto;
//import com.kh.semi.auth.model.vo.CustomUserDetails;
//import com.kh.semi.exception.CustomAuthenticationException;
import com.kh.semi.exption.model.dto.LoginRequestDto;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class AuthService {

	private final AuthenticationManager authenticationManager;
	//private final TokenService tokenService;
	
	/*
	public LoginResponseDto login(@Valid LoginRequestDto lrd) {
		// 로그인(인증 / Authentication)
		
		// 아이디, 비밀번호를 받음
		// 1. 유효성 검증(아이디 / 비밀번호 값이 들어왔는가, 영어숫자인가, 글자수가 OK) -> @Valid가 대체
		// 2. 아이디가 SEMI_MEMBER 테이블에 MEMBER_ID컬럼에 들어있는 아이디인가?  <- Spring Security가 대신 해줌
		// 3. 조회해온 비밀빈호 컬럼의 값이 사용자가 입력한 평문으로 만든 값이 맞는가?
		
		Authentication auth = null;
		try {
		auth = authenticationManager.authenticate(
							  new UsernamePasswordAuthenticationToken(
									  								  lrd.getMemberId(), lrd.getMemberPwd()
									  								 )
										  		 );
		} catch(AuthenticationException e) {
			throw new CustomAuthenticationException("아이디 또는 비밀번호가 일치하지 않습니다.");
		}
		
		CustomUserDetails user = (CustomUserDetails)auth.getPrincipal();
		log.info("로그인에 성공한 회원의 아이디 : {}, 이름 : {}", user.getUsername(), user.getMemberName());
	
		Map<String, String> tokens = tokenService.getTokens(user);
	
		// 토큰 반환 + 로그인에 성공한 사용자의 정보를 같이 반환
		
		return LoginResponseDto.builder()
							   .memberId(user.getUsername())
							   .memberName(user.getMemberName())
							   .role(user.getAuthorities().iterator().next().getAuthority())
							   .accessToken(tokens.get("accessToken"))
							   .refreshToken(tokens.get("refreshToken"))
							   .build();
	
	}
*/
	
}

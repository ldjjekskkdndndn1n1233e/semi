package com.kh.semi.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

	@Bean
	public SecurityFilterChain securityFilterChain(HttpSecurity http) {
		/*
		 * 구버전 http.formLogin().disable().and().build();
		 * return http.formLogin(new Customizer<FormLoginConfigurer<HttpSecurity>>() {
		 *
		 *     @Override
		 *     public void customize(FormLoginConfigurer<HttpSecurity> t) {
		 *         t.disable();
		 *     }
		 * }).build();
		 */
		/*
		 * return http.formLogin(t -> t.disable())
		 *            .formLogin(AbstractHttpConfigurer::disable)
		 *            .httpBasic(basic -> basic.disable())
		 *            .httpBasic(AbstractHttpConfigurer::disable)
		 *            .csrf(c -> c.disable())
		 *            .csrf(AbstractHttpConfigurer::disable)
		 *            .build();
		 */
		return http.formLogin(AbstractHttpConfigurer::disable)
				   .httpBasic(AbstractHttpConfigurer::disable)
				   .csrf(AbstractHttpConfigurer::disable)
				   .build();
	}

	@Bean
	public AuthenticationManager authenticationManager(
			AuthenticationConfiguration authenticationConfiguration) throws Exception {
		return authenticationConfiguration.getAuthenticationManager();
	}

	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();

		// 1 월 5일 평가 문항 공개
		/*
		 * 기간: 12/23(수) ~ 1/5(화)
		 * 발표: 1/5 화
		 * 주제 기술스택: 수업시간에 배운거 내용안은 완전 자유 안배운거 X
		 * AI가능
		 *
		 * [최소조건]
		 * 로그인
		 * 핵심기능 1개의 CRUD
		 *
		 * 참고사항 기능이 많다고 추가 점수 안줌
		 *
		 * [발표]
		 * 1인당 최대 5분
		 * 시연 + 핵심기능의 흐름 설명 1개만  발표 금지어=> 다들 아시는 것처럼, 수업시간에 한대로
		 * 답변 금지어 => AI가 해줬어요 수업시간에 이렇게했어요
		 *
		 * 질의 응답 => 채점 기준
		 * 공통질문
		 * 이 기준의 요청이 들어와서 응답이 나갈떄 까지 설명해 보세요
		 * 이기술을 왜 골랐고 다른 선택지는 없었나요
		 * 가이드 잡기 도메인 지식
		 * 사용자가 해야할 딱한가지의 행동만 정하기
		 *
		 * 문자으로 정의=> 나의 서비스는 누가+ 무슨 불편+ 이렇게 해결한다
		 *
		 * 프로세스 생각하기=> 회원가입 => 로그인=>전체보기=> 인풋요소 검색=> 상세보기
		 *
		 * 딱필요한거만 고르기 => 인풋 요소 검색=>상세보기
		 * SAA자격증
		 * 
		 * 이상한 요청이와도 버틸수있는지 왜이렇게 됬는지
		 * 
		 * 남의 글 수정 삭제
		 * 없는 글 이미삭제된 글을 수정 삭제
		 * 제목을 비우거나 공백만 보내면 400을 응답한다
		 * 파일없이 수정 요청을 보내도기존 첨부파일을 존재한다
		 * 애러가발새레도 500페이지가 아니라 이유의 담긴 메세지를 응답한다\
		 * 삭제요청이 DB까지 가는 흐름을 코드없이 설명할수있어야한다
		 * 작성자 확인을 왜 하면단이 아니라 서버에서 하는지에 대해 설면할수있다
		 */
	}
}


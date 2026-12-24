package com.kh.semi.member.model.vo;

import java.sql.Date;

import org.springframework.security.crypto.password.PasswordEncoder;

import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class Member {
	private String memberId;
	private String memberPwd;
	private String memberName;
	private String status;
	private Date createDate;
	private String role;
	
	//암호화 => encryption => 복호화 
	// 비밀번호 =>encryption X, Hashing O
	// ???=> encode =>넓은 의미로 바꾼다
	//해싱 => Hashing
	
	public static Member create(String memberId, String hashedPwd,String memberName) {
		return Member.builder()
				.memberId(memberId)
				.memberPwd(hashedPwd)
				.memberName(memberName)
				.role("ROLE_USER")
				.build();
	}
	
	
	
	
	}



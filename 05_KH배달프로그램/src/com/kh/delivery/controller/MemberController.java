package com.kh.delivery.controller;

import com.kh.delivery.dto.DeliMember;
import com.kh.delivery.service.MemberService;

public class MemberController {

	public int idCheck(String memberId) {
		return new MemberService().idCheck(memberId);
	}
	
	public int signUp(DeliMember member) {
		return new MemberService().signUp(member);
	}


	public DeliMember login(String memberId, String memberPwd) {
		return new MemberService().login(memberId, memberPwd);

	}
}

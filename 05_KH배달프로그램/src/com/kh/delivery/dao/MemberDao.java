package com.kh.delivery.dao;

import java.util.HashMap;
import java.util.Map;

import org.apache.ibatis.session.SqlSession;

import com.kh.delivery.dto.DeliMember;

public class MemberDao {
	
	public int idCheck(SqlSession session, String memberId) {
		 return session.selectOne("memberMapper.idcheck", memberId);
	}
	
	public int signUp(SqlSession session, DeliMember member) {
		return session.insert("memberMapper.signUp", member);
	}


	public DeliMember login(SqlSession session, String memberId, String memberPwd) {

	    Map<String, String> login = new HashMap<>();
	    login.put("memberId", memberId);
	    login.put("memberPwd", memberPwd);

	    return session.selectOne("memberMapper.login", login);
	}

}

package com.kh.delivery.service;

import org.apache.ibatis.session.SqlSession;

import com.kh.delivery.common.Template;
import com.kh.delivery.dao.MemberDao;
import com.kh.delivery.dto.DeliMember;

public class MemberService {

	public int idCheck(String memberId) {
		SqlSession session = Template.getSqlSession();
		int result = new MemberDao().idCheck(session, memberId);
		session.close();
		return result;
	}

	public int signUp(DeliMember member) {
		SqlSession session = Template.getSqlSession();
		int result = new MemberDao().signUp(session, member);
		if(result > 0) {
		    session.commit();
		}
		session.close();
		return result;
	}
	
		public DeliMember login(String memberId, String memberPwd) {
		SqlSession session = Template.getSqlSession();
		DeliMember dm = new MemberDao().login(session, memberId, memberPwd);
		session.close();
		return dm;
	}
	
}

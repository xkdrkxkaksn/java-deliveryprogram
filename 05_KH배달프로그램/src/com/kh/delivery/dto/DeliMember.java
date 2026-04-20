package com.kh.delivery.dto;

import java.sql.Date;

public class DeliMember {
	private String memberNo;
	private String memberId;
	private String memberPwd;
	private String memberName;
	private String address;
	private Date enrollDate;
	
	public DeliMember() {}

	public DeliMember(String memberId, String memberPwd, String memberName, String address) {
	    this.memberId = memberId;
	    this.memberPwd = memberPwd;
	    this.memberName = memberName;
	    this.address = address;
	}
	
	public DeliMember(String memberNo, String memberId, String memberPwd, String memberName, String address,
			Date enrollDate) {
		super();
		this.memberNo = memberNo;
		this.memberId = memberId;
		this.memberPwd = memberPwd;
		this.memberName = memberName;
		this.address = address;
		this.enrollDate = enrollDate;
	}

	public String getMemberNo() {
		return memberNo;
	}

	public void setMemberNo(String memberNo) {
		this.memberNo = memberNo;
	}

	public String getMemberId() {
		return memberId;
	}

	public void setMemberId(String memberId) {
		this.memberId = memberId;
	}

	public String getMemberPwd() {
		return memberPwd;
	}

	public void setMemberPwd(String memberPwd) {
		this.memberPwd = memberPwd;
	}

	public String getMemberName() {
		return memberName;
	}

	public void setMemberName(String memberName) {
		this.memberName = memberName;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}

	public Date getEnrollDate() {
		return enrollDate;
	}

	public void setEnrollDate(Date enrollDate) {
		this.enrollDate = enrollDate;
	}

	@Override
	public String toString() {
		return "DeliMember [memberNo=" + memberNo + ", memberId=" + memberId + ", memberPw=" + memberPwd
				+ ", memberName=" + memberName + ", address=" + address + ", enrollDate=" + enrollDate + "]";
	}


}

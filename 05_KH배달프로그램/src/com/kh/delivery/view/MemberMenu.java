package com.kh.delivery.view;

import java.util.Scanner;
import com.kh.delivery.controller.MemberController;
import com.kh.delivery.dto.DeliMember;
import com.kh.member.exception.MemberIdToLargeException;


public class MemberMenu {
	private Scanner sc = new Scanner(System.in);
	private MemberController mc = new MemberController();
	private DeliMember dm = null;
	
	public void mainMenu() {
		while(true) {
			System.out.println();
			System.out.println("☆ 회원 기능 서비스에 오신 것을 환영합니다 ☆");
			if(dm != null) {
				System.out.println("0. 로그아웃");
			} else {
			System.out.println("1. 회원가입");
			System.out.println("2. 로그인");
			}
			System.out.println("9. 프로그램 종료");
			System.out.println("원하시는 메뉴를 선택해주세요 >");
			System.out.println();
			String menu = sc.nextLine();
			

			if(dm != null) {
				switch(menu) {
				case "0" : logout(); break;
				case "9" : System.out.println("프로그램 종료합니다. 다음에 또 만나요:)"); sc.close(); return;
				}
			} else {
			switch(menu) {
			case "1" : signUp(); break;
			case "2" : login(); break;
			case "9" : System.out.println("프로그램 종료합니다. 다음에 또 만나요:)"); sc.close(); return; 
			default : System.out.println("없는 메뉴입니다. 다시 선택해주세요!");
		  }	
		}
	  }
	}

	private void logout() {
		dm = null;
		System.out.println("로그아웃 실행합니다.");
	}

	private void signUp() {
		System.out.println("===== 회원가입 서비스 =====");
		String memberId;
		
		while(true) {
			System.out.println("사용하실 아이디를 입력해주세요 > ");
			memberId = sc.nextLine();
			if(mc.idCheck(memberId) == 0) {
				break;
					}
			System.out.println(memberId + "는 이미 존재하는 아이디입니다:( 다시 입력해주세요!");
			}
		
		System.out.println("사용하실 비밀번호를 입력해주세요 > ");
		String memberPwd = sc.nextLine();
		System.out.println("사용하실 이름을 입력해주세요 > ");
		String memberName = sc.nextLine();
		System.out.print("주소를 입력해주세요 > ");
		String address = sc.nextLine();
		try {
			int result = mc.signUp(new DeliMember(memberId, memberPwd, memberName, address));
		
			if(result > 0) {
				System.out.println("회원가입에 성공하셨습니다:)");
			} else {
				System.out.println("회원가입에 실패하셨습니다:(");
			} 
		} catch(MemberIdToLargeException e) {
			System.out.println("아이디가 너무 깁니다. 짧게 다시 시도해주세요!");
      }		
   }


	private void login() {

	    if(dm != null) {
	        System.out.println("이미 로그인 되어 있습니다. 먼저 로그아웃 해주세요!");
	        return;
	    }

	    System.out.println("===== 로그인 서비스 =====");

	    System.out.print("아이디를 입력해주세요 > ");
	    String memberId = sc.nextLine();

	    System.out.print("비밀번호를 입력해주세요 > ");
	    String memberPwd = sc.nextLine();

	    dm = mc.login(memberId, memberPwd);

	    if(dm != null) {
	        System.out.println("로그인에 성공했습니다.");
	        System.out.println(dm.getMemberName() + "님 환영합니다!");
	    } else {
	        System.out.println("아이디 또는 비밀번호가 일치하지 않습니다. 다시 시도해주세요!");
	    }
	}

}

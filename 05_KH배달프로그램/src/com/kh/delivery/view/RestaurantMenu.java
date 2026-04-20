package com.kh.delivery.view;

import java.util.List;
import java.util.Scanner;

import com.kh.delivery.controller.RestaurantController;
import com.kh.delivery.dto.Menu;
import com.kh.delivery.dto.Restaurant;

public class RestaurantMenu {
	private Scanner sc = new Scanner(System.in);
	private RestaurantController rc = new RestaurantController();

	public void mainMenu() {
		while(true) {
			System.out.println();
			System.out.println("★ 가게 / 메뉴 관리 시스템에 오신 걸 환영합니다 ★");
			System.out.println("1. 가게 목록 전체 조회하기");
			System.out.println("2. 카테고리별 가게 목록 조회하기");
			System.out.println("3. 가게별 상세 메뉴 조회하기");
			System.out.println("9. 프로그램 종료하기");
			System.out.println("원하시는 메뉴를 선택해주세요 > ");
			String menu = sc.nextLine();
		
			switch(menu) {
			case "1" : findAll(); break;
			case "2" : findByCategory(); break;
			case "3" : selectMenuByRestaurant(); break;
			case "9" : System.out.println("프로그램을 종료합니다. 또 만나요:)"); sc.close(); return;
			}
		}
	}

	private void findAll() {
		System.out.println();
		System.out.println("===== 가게 목록 전체 조회 서비스 =====");
		System.out.println();
		
		List<Restaurant> restaurants = rc.findAll();
		
		if(restaurants.isEmpty()) {
			System.out.println("조회 결과가 존재하지 않습니다:(");
		} else {
			for(Restaurant restaurant : restaurants) {
				System.out.println("가게번호 : " + restaurant.getRestNo()
								+ ", 가게이름 : " + restaurant.getRestName()
								+ ", 카테고리 : " + restaurant.getCategory()
								+ ", 최소주문금액 : " + restaurant.getMinPrice() + "원"
								+ ", 배달비 : " + restaurant.getDeliveryFee() + "원");	
		    }
	    }
	}		
	
	private void findByCategory() {
	    System.out.println();
	    System.out.println("===== 카테고리별 가게 목록 조회 서비스 =====");
	    System.out.print("검색하실 가게의 카테고리를 입력해주세요 > ");

	    String category = sc.nextLine();

	    if (category == null || category.trim().isEmpty()) {
	        System.out.println("카테고리를 입력해주세요!");
	        return;
	    }

	    List<Restaurant> list = rc.findByCategory(category);

	    if (list == null || list.isEmpty()) {
	        System.out.println("조회하신 가게가 존재하지 않습니다:(");
	        return;
	    }

	    for (Restaurant restaurant : list) {
	        System.out.println(restaurant.getCategory() + "의 가게 정보");
	        System.out.println(" 가게번호 | " + restaurant.getRestNo());
	        System.out.println(" 가게이름 | " + restaurant.getRestName());
	        System.out.println(" 최소비용 | " + restaurant.getMinPrice() + "원");
	        System.out.println(" 배달비용 | " + restaurant.getDeliveryFee() + "원");
	        System.out.println("----------------------");
	    }
	}
	
	private void selectMenuByRestaurant() {
	    System.out.print("메뉴를 조회하실 가게 번호를 입력해주세요 > ");

	    try {
	        String input = sc.nextLine();

	        if (input == null || input.trim().isEmpty()) {
	            System.out.println("값을 입력해주세요!");
	            return;
	        }

	        int restaurantNo = Integer.parseInt(input.trim());

	        List<Menu> list = rc.selectMenuByRestaurant(restaurantNo);

	        if (list.isEmpty()) {
	            System.out.println("해당 가게의 메뉴가 존재하지 않습니다:(");
	            return;
	        }
	        System.out.println("===== 가게별 상세 메뉴 목록 =====");
	        for (Menu menu : list) {
	            System.out.println(
	                menu.getMenuNo()
	                + " | " + menu.getMenuName()
	                + " | " + menu.getPrice() + "원"
	                + " | " + menu.getSoldout()
	            );
	        }
	    } catch (NumberFormatException e) {
	        System.out.println("숫자만 입력해주세요!");
	    }
	}



}

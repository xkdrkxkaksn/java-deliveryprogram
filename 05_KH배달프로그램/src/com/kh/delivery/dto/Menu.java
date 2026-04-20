package com.kh.delivery.dto;

public class Menu {
	private String menuNo;
	private String restNo;
	private String menuName;
	private int price;
	private char soldout;

	public Menu() {}

	public Menu(String menuNo, String restNo, String menuName, int price, char soldout) {
		this.menuNo = menuNo;
		this.restNo = restNo;
		this.menuName = menuName;
		this.price = price;
		this.soldout = soldout;
	}

	public String getMenuNo() {
		return menuNo;
	}

	public void setMenuNo(String menuNo) {
		this.menuNo = menuNo;
	}

	public String getRestNo() {
		return restNo;
	}

	public void setRestNo(String restNo) {
		this.restNo = restNo;
	}

	public String getMenuName() {
		return menuName;
	}

	public void setMenuName(String menuName) {
		this.menuName = menuName;
	}

	public int getPrice() {
		return price;
	}

	public void setPrice(int price) {
		this.price = price;
	}

	public char getSoldout() {
		return soldout;
	}

	public void setSoldout(char soldout) {
		this.soldout = soldout;
	}

	@Override
	public String toString() {
		return "Menu [menuNo=" + menuNo + ", restNo=" + restNo + ", menuName=" + menuName + ", price=" + price
				+ ", soldout=" + soldout + "]";
	}
	

}

package com.kh.delivery.controller;

import java.util.List;

import com.kh.delivery.dto.Menu;
import com.kh.delivery.dto.Restaurant;
import com.kh.delivery.service.RestaurantService;

public class RestaurantController {

	public List<Restaurant> findAll() {
		return new RestaurantService().findAll();
	}

	public List<Restaurant> findByCategory(String category) {
		return new RestaurantService().findByCategory(category);
	}

	public List<Menu> selectMenuByRestaurant(int restaurantNo) {
		return new RestaurantService().selectMenuByRestaurant(restaurantNo);
	}

}

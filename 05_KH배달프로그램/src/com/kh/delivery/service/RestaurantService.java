package com.kh.delivery.service;

import java.util.List;

import org.apache.ibatis.session.SqlSession;
import com.kh.delivery.common.Template;
import com.kh.delivery.dao.RestaurantDao;
import com.kh.delivery.dto.Menu;
import com.kh.delivery.dto.Restaurant;

public class RestaurantService {

	public List<Restaurant> findAll() {
		SqlSession session = Template.getSqlSession();
		List<Restaurant> restaurants = new RestaurantDao().findAll(session);
		session.close();
		return restaurants;
		}
	
	public List<Restaurant> findByCategory(String category) {
		SqlSession session = Template.getSqlSession();
		List<Restaurant> restaurant = new RestaurantDao().findByCategory(session, category);
		session.close();
		return restaurant;
		
	}

	public List<Menu> selectMenuByRestaurant(int restaurantNo) {
		SqlSession session = Template.getSqlSession();
		List<Menu> list = new RestaurantDao().selectMenuByRestaurant(session, restaurantNo);
		session.close();
		return list;
	}


}

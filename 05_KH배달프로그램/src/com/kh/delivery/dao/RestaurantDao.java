package com.kh.delivery.dao;

import java.util.List;

import org.apache.ibatis.session.SqlSession;

import com.kh.delivery.dto.Menu;
import com.kh.delivery.dto.Restaurant;

public class RestaurantDao {

	public List<Restaurant> findAll(SqlSession session) {
		return session.selectList("restaurantMapper.findAll");
	}

	public List<Restaurant> findByCategory(SqlSession session, String category) {
		return session.selectOne("restaurantMapper.findByCategory", category);
	}

	public List<Menu> selectMenuByRestaurant(SqlSession session, int restaurantNo) {
		return session.selectList("restaurantMapper.selectMenuByRestaurant", restaurantNo);
	}

}

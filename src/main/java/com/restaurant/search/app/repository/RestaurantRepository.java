package com.restaurant.search.app.repository;

import java.util.List;

import com.restaurant.search.app.entity.Restaurant;

public interface RestaurantRepository {

  List<Restaurant> selectByNameWildcard(String restaurantName);
}

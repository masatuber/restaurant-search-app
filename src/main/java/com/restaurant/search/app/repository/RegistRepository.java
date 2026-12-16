package com.restaurant.search.app.repository;

import com.restaurant.search.app.entity.Review;

public interface RegistRepository {
  // DBの登録用にメソッド用意
  void add(Review review);
}

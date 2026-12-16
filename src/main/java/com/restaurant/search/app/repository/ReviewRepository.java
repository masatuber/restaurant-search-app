package com.restaurant.search.app.repository;

import java.util.List;

import com.restaurant.search.app.entity.Review;

public interface ReviewRepository {
  // DBの登録用にメソッド用意
  void add(Review review);

  // DBからレビュー一覧を取得する抽象メソッド
  List<Review> selectByRestaurantId(int restaurantId);

  // DBのレビュー情報を更新する抽象メソッド
  void update(Review review);

  // DBのレビュー情報1レコードを削除する抽象メソッド,レビューIDのみ渡せるが拡張性など考えてレビューオブジェクトを渡す
  void delete(Review review);
}

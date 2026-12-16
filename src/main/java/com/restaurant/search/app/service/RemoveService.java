package com.restaurant.search.app.service;

import com.restaurant.search.app.entity.Review;

public interface RemoveService {
// インフラ層のDBレコード削除処理を行う抽象メソッド
  void remove(Review review);
}

package com.restaurant.search.app.service;

import com.restaurant.search.app.entity.Review;

public interface EditService {
  // 業務処理でDTOのレビュ-.javaを元に実際のインフラ層のDB更新を呼び出すメソッド定義
  void edit(Review review);
}

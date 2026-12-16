package com.restaurant.search.app.service;

import org.springframework.stereotype.Service;

import com.restaurant.search.app.entity.Review; // レビューjavaから
import com.restaurant.search.app.repository.RegistRepository; // レポジトリから
//初期コンストラクタ生成用のインポート
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class RegistServiceImpl implements RegistService {
  private final RegistRepository repository; // インタフェースRegistRepository型の変数

  @Override
  public void regist(Review review) {
    repository.add(review);
  }
}

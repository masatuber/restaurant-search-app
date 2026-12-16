package com.restaurant.search.app.service;

import org.springframework.stereotype.Service;

import com.restaurant.search.app.entity.Review;
import com.restaurant.search.app.repository.ReviewRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class RemoveServiceImpl implements RemoveService {
// インタフェースのReviewRepository型で変数をDIしつつ定義
  private final ReviewRepository repository;

  @Override
  public void remove(Review review) {
// レポジトリのデリート抽象メソッドを呼ぶ
    repository.delete(review);
  }
}

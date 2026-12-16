package com.restaurant.search.app.service;

import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;

import com.restaurant.search.app.entity.Review;
import com.restaurant.search.app.repository.ReviewRepository;



@Service
@RequiredArgsConstructor
public class EditServiceImpl implements EditService {
  private final ReviewRepository repository;
//  EditServiceのインタフェースにあるメソッドオーバーライド
  @Override
  public void edit(Review review) {
// DIされているアップデートメソッドの実行
    repository.update(review);
  }
}

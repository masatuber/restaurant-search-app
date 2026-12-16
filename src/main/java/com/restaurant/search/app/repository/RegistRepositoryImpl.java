// レポジトリはDB連携を集約する
package com.restaurant.search.app.repository;

import org.springframework.stereotype.Repository;
import com.restaurant.search.app.entity.Review; // エンティティレビューからメソッドオーバーライドするから引数も同じのため

@Repository
public class RegistRepositoryImpl implements RegistRepository {
  @Override
  public  void add(Review review) {
    System.out.println("登録でレビュ、オーバーライド");
    System.out.println(review);
  }
}

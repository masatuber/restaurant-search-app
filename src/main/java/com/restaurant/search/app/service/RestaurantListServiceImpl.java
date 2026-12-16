package com.restaurant.search.app.service;
// javaファイルimport
import org.springframework.stereotype.Service;
import com.restaurant.search.app.entity.Restaurant;
import com.restaurant.search.app.repository.RestaurantRepository;
// データ操作などのインポート
import java.util.List;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class RestaurantListServiceImpl implements RestaurantListService {
// RestaurantRepository.javaのDIを設定
  public final RestaurantRepository repository;
  @Override
  public List<Restaurant> findByNameWildcard(String restaurantName) {
/*
DIされているレポジトリのセレクトバイネームワイルドカードメソッドに引数で受け取ったリストラントnameをそのまま渡す
*/
    List<Restaurant> list = repository.selectByNameWildcard(restaurantName);

    return list;
  }
}

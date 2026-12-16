package com.restaurant.search.app.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
// モデルAttributeのインポート
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
// フォームクラスのジャバファイルのインポート
import com.restaurant.search.app.form.ReviewRegistForm;

@Controller
public class ReviewController {
// レビュー登録画面表示リクエスト
  @GetMapping("/show-review-form")
  public String showReviewForm() {
    return "regist-review";
  }

// レビュー登録の登録画面
  @PostMapping("/regist-review")

// 関数の仮引数には ReviewRegistForm.java のフィールド定義が渡される
  public String registReview(@ModelAttribute ReviewRegistForm form) {
    // フォームの仮引数の中身,フォームオブジェクトのtoString()が呼出しされて確認できる
    System.out.println(form);
    return "confirm-regist-review";
  }
}

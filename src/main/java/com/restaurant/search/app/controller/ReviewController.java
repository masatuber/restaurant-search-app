package com.restaurant.search.app.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
// バリデーションのインポート
import org.springframework.validation.annotation.Validated;
import org.springframework.validation.BindingResult;
// モデルAttributeのインポート
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
// フォームクラスのジャバファイルのインポート
import com.restaurant.search.app.form.ReviewRegistForm;

@Controller
public class ReviewController {
  // レビュー登録画面表示リクエスト
  @GetMapping("/show-review-form")
  public String showReviewForm(@ModelAttribute ReviewRegistForm form) {
    return "regist-review";
  }

  // 登録画面からの戻り
  @PostMapping("/show-review-form-ret")
  public String showReviewFormRet(@ModelAttribute ReviewRegistForm form) {
    // 仮引数にモデルアノテーションあるのはJava の規定値で初期化されてMOdelに格納されるため
    return "regist-review";
  }

  // レビュー登録の登録画面
  @PostMapping("/regist-review")

  // 関数の仮引数には ReviewRegistForm.java のフィールド定義が渡される
  public String registReview(@Validated @ModelAttribute ReviewRegistForm form,
      BindingResult result) { // バインディングリザルトもインポートする,バリデーションの結果に使用

// 入力エラーがある場合にはレビュー登録画面に戻る
        if (result.hasErrors()) {
          return "regist-review";
        }

    // フォームの仮引数の中身,フォームオブジェクトのtoString()が呼出しされて確認できる
    System.out.println(form);

    // 正常はレビュー登録画面に遷移
    return "confirm-regist-review";
  }

  // レビュー登録リクエスト,登録確認画面
  @PostMapping("/confirm-regist-review")
  // アノテーションない理由：modelに格納する用途でなく、引数で受け取ったフォームを使用する
  // 入力結果の5項目をフォームオブジェクトで受取るため
  // 完了のメッセージをモデル経由で次のHTMLに渡したいからモデル引数を用意
  public String confirmRegistReview(@Validated ReviewRegistForm form, BindingResult result,
    Model model) {
    
      // 入力エラーがある場合はレビュー登録画面に戻す
      if (result.hasErrors()) {
        return "regist-review";
      }


    // 属性名はMSG 値は文字列をモデルに保存させる
    model.addAttribute("msg", "レビュー登録が完了しました。");
    return "complete-regist-review";
  }
}

package com.restaurant.search.app.controller;

import org.springframework.stereotype.Controller;

// バリデーションインポート
import org.springframework.validation.BindingResult;
import org.springframework.validation.annotation.Validated;

// モデルAttributeのインポート
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

// フォームクラスのジャバファイルのインポート
import com.restaurant.search.app.form.ReviewRemoveForm;
import com.restaurant.search.app.service.RemoveService;
import com.restaurant.search.app.entity.Review; //class Reviewのエンティティ

// DIコンストラクタ省略する時は下記インポート利用
import lombok.RequiredArgsConstructor;
import org.springframework.web.servlet.mvc.support.RedirectAttributes; // フラッシュスコープする時に使用

@Controller
@RequiredArgsConstructor
public class RemoveController {
// 削除用のサービスでインタフェースを定義
  private final RemoveService service;

// レビュー 削除リクエスト
@PostMapping("/remove-review")
// 関数の仮引数には ReviewEditForm.java のフィールド定義が渡される
  public String removeReview(@Validated @ModelAttribute ReviewRemoveForm form, BindingResult result) {

    // 項目内容にエラーがある場合には 例外を発生させる
		if (result.hasErrors()) {
      // メソッドに不正な値や期待に合わない引数が渡されたときに発生する実行時例外（RuntimeException のサブクラス）です
			throw new IllegalArgumentException("**removeReview()**");
		}
// 正常な場合にレビュー削除確認画面に遷移する
    return "confirm-remove-review";
  }

  // レビュー削除リクエスト,削除確認画面からのリクエスト
  @PostMapping("/confirm-remove-review")
  public String confirmRemoveReview(@Validated ReviewRemoveForm form, BindingResult result, RedirectAttributes redirectAttributes) {

	// 項目内容にエラーがある場合には 例外を発生させる
		if (result.hasErrors()) {
			throw new IllegalArgumentException("**confirmRemoveReview()**");
		}

    // ここにはフォーム内容を保持しDB削除処理が入る, DTOのレビューにフォームで渡された内容を詰めかえる
    Review r = new Review(); // 削除用のDTO生成
    // Mysqlで自動採番されるのがReviewIdだが、更新する時のキーとしてゲットしてきている
    r.setReviewId(form.getReviewId());
    r.setRestaurantId(form.getRestaurantId()); // 店舗IDをセットし、ゲットで取得する
    r.setUserId(form.getUserId());
    r.setVisitDate(form.getVisitDate());
    r.setRating(form.getRating());
    r.setComment(form.getComment());

    // DIされたインタフェース型のクラスのリムーブ抽象メソッドを呼び、詰め替えたDTOを渡す
    service.remove(r);

    /*  __________________フラッシュスコープにdata渡す説明
    org.springframework.web.servlet.mvc.support.RedirectAttributes はmodelのインタフェース拡張したもの。
    引数に渡されるときはオブジェクトのインスタンスとして振る舞う、オブジェクトに対してメソッドを呼ぶ
    */
    redirectAttributes.addFlashAttribute("msg", "(レビュー削除)");

    return  "redirect:/complete";
  }
}

package com.example.demo.form;
// sql Dateはデータベース（SQL）の DATE 型（年・月・日のみ）を扱うためのクラス
import java.sql.Date;

// （ロンボク）Javaの定型コード（getter/setterやコンストラクタ）をアノテーションの付与だけでコンパイル時に自動生成、簡単に書くためのライブラリ
import lombok.Data;

// レビュー登録用のフォームクラス定義
@Data
public class ReviewRegistForm {
  private Integer restaurantId;
  private String userId;
  private Date visiDate;
  private Integer rating;
  private String comment;
  // Integer（ラッパークラス）nullを扱える
}
// 次回はフォームバリデーション
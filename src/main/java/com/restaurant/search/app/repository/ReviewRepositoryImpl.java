// レポジトリはDB連携を集約する
package com.restaurant.search.app.repository;

import org.springframework.stereotype.Repository;
import com.restaurant.search.app.entity.Review; // エンティティレビューからメソッドオーバーライドするから引数も同じのため
import lombok.RequiredArgsConstructor;

// 配列関係のインポート
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
// DBのインポート
import org.springframework.jdbc.core.JdbcTemplate;
import java.sql.Date;

@Repository
@RequiredArgsConstructor // 初期化のコンストラクタ自動生成
public class ReviewRepositoryImpl implements ReviewRepository {
  private final JdbcTemplate jdbcTemplate; // 初期化のコンストラクが付与されてフィールドの値がDIされる

  @Override                       // DBの登録用に追加する抽象メソッドをオーバーライドする(レビューレポジトリから)
  public void add(Review review) {
    String sql = " INSERT INTO t_review " +
        " (restaurant_id, user_id, visit_date, rating, comment) " +
        "VALUES(?, ?, ?, ?, ?)";
    // ?はプレースホルダーで後からプログラムで値を設定するという意味

// データベースのデータを変更する SQLを実行するメソッド
// メソッド名は update だが INSERT や DELETE にも使う：CRUD ごとに別メソッドがあるわけではないため、渡す SQL の種類で処理を判断
    jdbcTemplate.update(sql,
      // プレースホルダーに設定する値, DTOのReview型 reviewからgetterで値を取得してアップデートに渡す
        review.getRestaurantId(),
        review.getUserId(),
        review.getVisitDate(),
        review.getRating(),
        review.getComment());

  }

  @Override                                                   // DBからレビュー一覧を取得する(レビューレポジトリから)
  public List<Review> selectByRestaurantId(int restaurantId) {

    String sql = 
        " SELECT            " + 
        " review_id,        " + 
        " restaurant_id,    " + 
        " user_id,          " + 
        " visit_date,       " + 
        " rating,           " + 
        " comment           " + 
        " FROM              " +  // t_レビューのテーブル名指定
        " t_review          " + 
        " WHERE             " +  // 条件に合う行（レコード）を絞る
        " restaurant_id = ? " +  // プレースホルダーのため後でコード内で指定する
        " ORDER BY          " +  // 検索結果を特定の列の値で並び替える,ASC（昇順）, DESC（降順）
        " visit_date DESC,  " + 
        " review_id ASC     ";

/*  
SQLで検索したプレースホルダーの部分、引数で受け取ったrestaurantId,
リスト変数に格納, クエリフォーリストはJDBCテンプレートにあるメソッド
キー          値
" review_id"  5 のマップオブジェクトがレビュー件数分リスト形式で変数リストに返ることになる
*/
    List<Map<String, Object>> list = jdbcTemplate.queryForList(sql, restaurantId);

// 値取得→結果の格納
    List<Review> result = new ArrayList<Review>();  // 結果の初期化（アレイリスト）
//  繰返し,拡張for
    for(Map<String, Object> one : list) {
      Review review = new Review();
      // セッターで値の設定、ゲットメソッドはキー名指定で取得、
      review.setReviewId((int)one.get("review_id"));
      // Map<String, Object> の get() メソッドが、戻り値を Object 型として返す仕様のためキャストする
      review.setRestaurantId((int)one.get("restaurant_id"));
      review.setUserId((String)one.get("user_id"));
      review.setVisitDate((Date)one.get("visit_date"));
      review.setRating((int)one.get("rating"));
      review.setComment((String)one.get("comment"));

      // 初期化した結果の変数にレビューを追加する
      result.add(review);
    }

    return result;
  }

  @Override                         // レビュー一覧のDB更新のSQL
  public void update(Review review) {
    // SQLを記述
    String sql = 
            " UPDATE          " +  // SQLはアップデート文
            " t_review        " +
            " SET             " +  // UPDATE 文でどの列をどんな値に書き換えるかを指定する部分（設定）「UPDATE テーブル名 SET 列名1 = 値1, 列名2 = 値2 WHERE 条件;」
            " user_id = ?,    " +
            " visit_date = ?, " +
            " rating = ?,     " +
            " comment = ?     " +
            " WHERE           " +  // 更新対象レコードの条件指定
            " review_id = ?   " ;  // プライマリキーのレビューIDで対象の1レコードを指定、重複なく一意に特定するための列、例（社員番号、社員IDなど
    
            // SQL自体を実行
            jdbcTemplate.update(sql,
                // プレースホルダーの設定値、entityレビューからゲッターで値を取得する
                review.getUserId(),
                review.getVisitDate(),
                review.getRating(),
                review.getComment(),
                review.getReviewId()
            );
  }

  @Override                          // 削除用の抽象メソッドを、オーバーライドしてSQLの問い合わせ開始する
  public void delete(Review review) {
  
    String sql = 
        " DELETE        " +  // デリート文はレコードの削除
        " FROM          " +  // テーブル指定
        " t_review      " +
        " WHERE         " +  // 削除対象のレコード条件を指定する
        " review_id = ? " ;

    //  DIされているJDBCのアップデートメソッドにSQLを渡して実行する, ゲッターはプレースホルダーのプライマリキーを取得し、渡す
    jdbcTemplate.update(sql, review.getReviewId());

  }

}

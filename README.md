## Java Spring Boot レストラン検索アプリ
  飲食店のレビュー登録、お店一覧を提供するアプリです。

9日間でのアプリ開発で使用感がよくない部分があります。

## アプリのURL
https://restaurant-search-app-production.up.railway.app/top

### 機能について 
DBに追加、読取、更新、削除、CRUDがメイン機能です。

### ファイルの責務分離について
Controller・Service・Repositoryに分けたレイヤー構造を実装

### バージョン情報
Javaのバージョン 17、springframework.boot  4.2.0

### 使用した依存関係について
```text
Thymeleaf：HTMLテンプレートエンジン
spring-boot-starter-webmvc Spring MVC：Webアプリケーション機能
Validation：入力値のバリデーション機能
spring-boot-devtool DevTools：開発時の自動再起動機能
Lombok：getter/setterなどの自動生成
spring-boot-starter-data-jdbc JDBC
spring-boot-starter-aspectj   AOP →Aspect-Oriented Programming
```

## 未実装について

①ユーザーログイン機能

②テストコード（単体テスト）未実施

## パッケージ構造（フォルダ構造）

```bush
├─src
│  ├─main
│  │  ├─java
│  │  │  └─com
│  │  │      └─restaurant
│  │  │          └─search
│  │  │              └─app
│  │  │                  ├─aop
│  │  │                  ├─controller
│  │  │                  ├─entity
│  │  │                  ├─form
│  │  │                  ├─repository
│  │  │                  └─service
│  │  └─resources
│  │      ├─static
│  │      │  └─css
│  │      └─templates
│  └─test
│      └─java
│          └─com
│              └─restaurant
│                  └─search
│                      └─app
└─target
    ├─classes
    │  ├─com
    │  │  └─restaurant
    │  │      └─search
    │  │          └─app
    │  │              ├─aop
    │  │              ├─controller
    │  │              ├─entity
    │  │              ├─form
    │  │              ├─repository
    │  │              └─service
    │  ├─css
    │  ├─static
    │  │  └─css
    │  └─templates
    ├─generated-sources
    │  └─annotations
    ├─generated-test-sources
    │  └─test-annotations
    └─test-classes
        └─com
            └─restaurant
                └─search
                    └─app
```
# Between Archive App

Between から届くメッセージ通知を自動でアーカイブし、アプリ内で閲覧・コピーできる Android アプリの試作です。

## 主な機能

- Between アプリの通知内容を自動で保存
- アーカイブ一覧の閲覧
- メッセージ内容のワンタップコピー
- アーカイブの全削除

## 実装メモ

- `BetweenNotificationListener` が通知を監視し、Between のパッケージ名に一致する通知のみを保存します。
- 保存先は Room データベースです。
- UI は Jetpack Compose で構成しています。

## 動作させるための手順

1. Android Studio でプロジェクトを開く
2. 実機/エミュレータでアプリを起動
3. 通知アクセスの許可を有効化（Android の設定 → 通知アクセス）

> Between のパッケージ名が異なる場合は、`BetweenNotificationListener.BETWEEN_PACKAGE_NAME` を変更してください。

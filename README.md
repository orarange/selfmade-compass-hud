# Compass HUD

自作ツールサーバー用のツール（NeoForge・Minecraft 1.21.1、ゲームに入れる mod）。

画面の左上に、次の2つを出します。

- 向いている方角（北・北東・東…の8方向と、角度）
- ゲームの中の時刻（日の出が 6:00）

## 使い方

ランチャーのツール一覧で「Compass HUD」を選んで遊ぶだけです。F1 で表示を消すと、一緒に消えます。

## 中身

- `src/main/java/io/github/orarange/compasshud/CompassHud.java` だけです
- 通信・ファイルの読み書き・サーバーへのパケットの送信はしません。画面に文字を描くだけです

はじめての mod キット（https://github.com/orarange/selfmade-starter-mod ）から作りました。

## ライセンス

MIT

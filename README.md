# crdv-plugin-text-zoom-fix

Android の WebView の文字倍率（textZoom）を 100% に固定する Cordova プラグイン。
OS の「フォントサイズ」設定でアプリ内の文字が大きくなり、レイアウトが崩れるのを防ぐ。

- 対象: Android のみ（iOS は px 指定の文字なら OS の文字サイズの影響を受けない）
- JS API なし。起動時に自動で実行される（`onload=true`）

## インストール

package.json（Monaca）

```json
"crdv-plugin-text-zoom-fix": "git+https://github.com/ys0512/crdv-plugin-text-zoom-fix"
```

`cordova.plugins` にも `"crdv-plugin-text-zoom-fix": {}` を追加する。

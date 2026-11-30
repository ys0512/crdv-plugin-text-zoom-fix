package com.timetable.stella.textzoomfix;

import android.view.View;
import android.webkit.WebView;

import org.apache.cordova.CordovaPlugin;

/**
 * Android の WebView は、OS の「フォントサイズ」設定を textZoom として文字に掛ける。
 * そのままだとアプリの文字が大きくなりレイアウトが崩れるため、起動時に 100% に固定する。
 * （iOS の WKWebView は px 指定の文字なら OS の文字サイズの影響を受けないので対象外）
 * JS からの呼び出しは不要（plugin.xml の onload=true で起動時に実行）。
 */
public class TextZoomFixPlugin extends CordovaPlugin {

    @Override
    protected void pluginInitialize() {
        cordova.getActivity().runOnUiThread(new Runnable() {
            @Override
            public void run() {
                try {
                    View view = webView.getView();
                    if (view instanceof WebView) {
                        ((WebView) view).getSettings().setTextZoom(100);
                    }
                } catch (Exception e) {
                    // 失敗しても起動は止めない（OS の文字サイズが効いたままになるだけ）
                }
            }
        });
    }
}

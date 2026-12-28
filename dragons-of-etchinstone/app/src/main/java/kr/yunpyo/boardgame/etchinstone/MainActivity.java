package kr.yunpyo.boardgame.etchinstone;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.graphics.Color;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.Toast;

/**
 * 《에친스톤의 용들》 — 오프라인 Android WebView 래퍼.
 *
 * · assets/www/index.html (세로 화면 최적화된 단일 HTML 게임)을 file:// 로 읽는다.
 * · 인터넷 권한 없이 완전 오프라인 실행, localStorage(게임 저장)는 WebView 가 유지한다.
 * · 세로 고정(manifest), 상태바·내비게이션바 칩임 방지(fitsSystemWindows + 테마 색).
 * · 뒤로가기: WebView 히스토리가 있으면 뒤로, 없으면 "한 번 더 누르면 종료" 안내.
 */
public class MainActivity extends Activity {

    private static final String START_URL = "file:///android_asset/www/index.html";
    private static final String ASSET_PREFIX = "/android_asset/";
    private static final int THEME_BG = Color.parseColor("#12100E");
    private static final int THEME_STATUS = Color.parseColor("#12100E");
    private static final int THEME_NAV = Color.parseColor("#0B0A09");
    private static final long EXIT_CONFIRM_MS = 2000L;

    private WebView webView;
    private long lastBackAt = 0L;

    @SuppressLint("SetJavaScriptEnabled")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // 게임 화면이 켜져 있는 동안에는 화면이 꺼지지 않게 한다.
        getWindow().addFlags(WindowManager.LayoutParams.FLAG_KEEP_SCREEN_ON);
        setContentView(R.layout.activity_main);

        Window window = getWindow();
        window.setStatusBarColor(THEME_STATUS);
        window.setNavigationBarColor(THEME_NAV);

        webView = findViewById(R.id.webview);
        webView.setBackgroundColor(THEME_BG);
        webView.setOverScrollMode(View.OVER_SCROLL_NEVER);
        webView.setVerticalScrollBarEnabled(false);
        webView.setHorizontalScrollBarEnabled(false);

        WebSettings s = webView.getSettings();
        s.setJavaScriptEnabled(true);
        s.setDomStorageEnabled(true);
        s.setDatabaseEnabled(true);
        s.setAllowFileAccess(true);
        s.setAllowFileAccessFromFileURLs(true);
        s.setAllowUniversalAccessFromFileURLs(false);
        s.setMixedContentMode(WebSettings.MIXED_CONTENT_NEVER_ALLOW);
        s.setLoadWithOverviewMode(true);
        s.setUseWideViewPort(true);
        s.setSupportZoom(false);
        s.setBuiltInZoomControls(false);
        s.setDisplayZoomControls(false);
        s.setMediaPlaybackRequiresUserGesture(false);
        s.setTextZoom(100);

        // 오프라인 전용: android_asset 안의 파일만 허용한다.
        webView.setWebViewClient(new WebViewClient() {
            @Override
            public boolean shouldOverrideUrlLoading(WebView view, WebResourceRequest request) {
                return !isAssetUrl(request.getUrl());
            }

            @SuppressWarnings("deprecation")
            @Override
            public boolean shouldOverrideUrlLoading(WebView view, String url) {
                return !isAssetUrl(Uri.parse(url));
            }
        });

        if (savedInstanceState == null || webView.restoreState(savedInstanceState) == null) {
            webView.loadUrl(START_URL);
        }
    }

    private boolean isAssetUrl(Uri uri) {
        if (uri == null) return false;
        return "file".equals(uri.getScheme())
                && uri.getPath() != null
                && uri.getPath().startsWith(ASSET_PREFIX);
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        super.onSaveInstanceState(outState);
        if (webView != null) {
            webView.saveState(outState);
        }
    }

    @Override
    protected void onPause() {
        super.onPause();
        if (webView != null) {
            webView.onPause();
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        if (webView != null) {
            webView.onResume();
        }
    }

    @Override
    protected void onDestroy() {
        if (webView != null) {
            webView.destroy();
            webView = null;
        }
        super.onDestroy();
    }

    @SuppressWarnings("deprecation")
    @Override
    public void onBackPressed() {
        if (webView != null && webView.canGoBack()) {
            webView.goBack();
            return;
        }
        long now = System.currentTimeMillis();
        if (now - lastBackAt < EXIT_CONFIRM_MS) {
            super.onBackPressed();
            return;
        }
        lastBackAt = now;
        Toast.makeText(this, "한 번 더 누르면 앱이 종료됩니다", Toast.LENGTH_SHORT).show();
    }
}

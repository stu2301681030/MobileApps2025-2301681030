package com.example.travelapp.Activities;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ImageView;
import androidx.activity.OnBackPressedCallback;
import androidx.appcompat.app.AppCompatActivity;
import com.example.travelapp.R;

public class MapsWebActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_maps_web);

        String location = getIntent().getStringExtra("location");
        WebView webView = findViewById(R.id.mapWebView);
        ImageView btnBack = findViewById(R.id.btnBackFromMap);

        WebSettings webSettings = webView.getSettings();
        webSettings.setJavaScriptEnabled(true);
        webSettings.setDomStorageEnabled(true);
        webSettings.setGeolocationEnabled(true); // Включваме GPS поддръжка за браузъра
        webSettings.setDatabaseEnabled(true);

        // Маскираме се като десктоп браузър понякога помага за бутоните,
        // но тук използваме актуален мобилен User Agent
        webSettings.setUserAgentString("Mozilla/5.0 (Linux; Android 13) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/114.0.0.0 Mobile Safari/537.36");

        webView.setWebChromeClient(new WebChromeClient()); // Помага за изскачащи прозорци и разрешения

        webView.setWebViewClient(new WebViewClient() {
            @Override
            public boolean shouldOverrideUrlLoading(WebView view, String url) {
                // Ако линкът е нормален уеб адрес, го отваряме в WebView
                if (url.startsWith("http://") || url.startsWith("https://")) {
                    // Проверка дали линкът не съдържа специфична команда за Google Maps
                    if (url.contains("maps.google.com") || url.contains("google.com/maps")) {
                        // Ако е чист линк към карти, го оставяме
                        return false;
                    }
                    return false;
                }

                // Ако линкът е intent://, google.navigation: или друг системен протокол
                try {
                    Intent intent = Intent.parseUri(url, Intent.URI_INTENT_SCHEME);
                    if (intent != null) {
                        // Опитваме се да намерим приложение, което да го отвори (Google Maps)
                        if (getPackageManager().resolveActivity(intent, 0) != null) {
                            startActivity(intent);
                            return true;
                        }

                        // Ако е линк тип "intent", но няма приложение, пробваме да вземем резервния URL
                        String fallbackUrl = intent.getStringExtra("browser_fallback_url");
                        if (fallbackUrl != null) {
                            view.loadUrl(fallbackUrl);
                            return true;
                        }
                    }
                } catch (Exception e) {
                    // Ако нищо друго не помогне, пробваме стандартно отваряне
                    try {
                        Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
                        startActivity(intent);
                        return true;
                    } catch (Exception ex) {
                        return true;
                    }
                }
                return true;
            }
        });

        if (location != null && !location.isEmpty()) {
            // Използваме директен линк за търсене, който активира бутоните по-добре
            String mapUrl = "https://www.google.com/maps/search/?api=1&query=" + Uri.encode(location);
            webView.loadUrl(mapUrl);
        }

        btnBack.setOnClickListener(v -> finish());

        OnBackPressedCallback callback = new OnBackPressedCallback(true) {
            @Override
            public void handleOnBackPressed() {
                if (webView.canGoBack()) {
                    webView.goBack();
                } else {
                    finish();
                }
            }
        };
        getOnBackPressedDispatcher().addCallback(this, callback);
    }
}
package com.you45rtgffcfe.financeutility;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class SplashActivity extends AppCompatActivity {

    private TextView appNameText;
    private final String appName = "Finance Utility";
    private int index = 0;
    private final long delay = 150;
    private final Handler handler = new Handler(Looper.getMainLooper());

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        appNameText = findViewById(R.id.appNameText);
        animateText();
    }

    private final Runnable characterAdder = new Runnable() {
        @Override
        public void run() {
            if (index < appName.length()) {
                appNameText.append(String.valueOf(appName.charAt(index++)));
                handler.postDelayed(this, delay);
            } else {
                // After animation is complete, wait a bit and then start MainActivity
                handler.postDelayed(() -> {
                    startActivity(new Intent(SplashActivity.this, MainActivity.class));
                    finish();
                }, 1000);
            }
        }
    };

    private void animateText() {
        handler.post(characterAdder);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        // Remove any pending callbacks to prevent memory leaks
        handler.removeCallbacks(characterAdder);
    }
}

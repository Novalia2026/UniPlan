package com.nova.uniplan;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;

/**
 * Layar pertama yang tampil selama 3 detik, lalu pindah ke halaman Login.
 */
public class SplashActivity extends AppCompatActivity {

    private static final long DURASI_SPLASH = 3000; // 3 detik (dalam milidetik)

    private final Handler handler = new Handler(Looper.getMainLooper());
    private final Runnable pindahKeLogin = new Runnable() {
        @Override
        public void run() {
            startActivity(new Intent(SplashActivity.this, LoginActivity.class));
            finish(); // supaya splash tidak muncul lagi saat tombol back ditekan
        }
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        // animasi muncul pelan-pelan (fade in) untuk logo dan teks
        View konten = findViewById(R.id.splashContent);
        konten.setAlpha(0f);
        konten.animate().alpha(1f).setDuration(900).start();

        handler.postDelayed(pindahKeLogin, DURASI_SPLASH);
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        handler.removeCallbacks(pindahKeLogin); // hindari pindah halaman kalau activity sudah ditutup
    }
}

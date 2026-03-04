package com.publicservice.app.activities;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.OvershootInterpolator;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import com.publicservice.app.R;

public class SplashActivity extends AppCompatActivity {

    private static final int SPLASH_DURATION_MS = 3000;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        CardView   logoCard    = findViewById(R.id.iv_logo_card);
        TextView   appName     = findViewById(R.id.tv_app_name);
        TextView   tagline     = findViewById(R.id.tv_tagline);
        ProgressBar spinner    = findViewById(R.id.progress_bar);
        TextView   loadingText = findViewById(R.id.tv_loading);

        // ── Start everything invisible ──────────────────────────────────────
        logoCard.setAlpha(0f);
        logoCard.setScaleX(0.6f);
        logoCard.setScaleY(0.6f);
        appName.setAlpha(0f);
        tagline.setAlpha(0f);
        spinner.setAlpha(0f);
        loadingText.setAlpha(0f);

        // ── Logo: fade-in + elastic scale ───────────────────────────────────
        ObjectAnimator logoAlpha  = ObjectAnimator.ofFloat(logoCard, View.ALPHA,  0f, 1f);
        ObjectAnimator logoScaleX = ObjectAnimator.ofFloat(logoCard, View.SCALE_X, 0.6f, 1f);
        ObjectAnimator logoScaleY = ObjectAnimator.ofFloat(logoCard, View.SCALE_Y, 0.6f, 1f);

        AnimatorSet logoAnim = new AnimatorSet();
        logoAnim.playTogether(logoAlpha, logoScaleX, logoScaleY);
        logoAnim.setDuration(700);
        logoAnim.setInterpolator(new OvershootInterpolator(1.3f));

        // ── Text: fade-in with slight upward slide ──────────────────────────
        appName.setTranslationY(20f);
        tagline.setTranslationY(20f);

        ObjectAnimator nameAlpha = ObjectAnimator.ofFloat(appName, View.ALPHA, 0f, 1f);
        ObjectAnimator nameY     = ObjectAnimator.ofFloat(appName, View.TRANSLATION_Y, 20f, 0f);
        ObjectAnimator tagAlpha  = ObjectAnimator.ofFloat(tagline, View.ALPHA, 0f, 1f);
        ObjectAnimator tagY      = ObjectAnimator.ofFloat(tagline, View.TRANSLATION_Y, 20f, 0f);

        AnimatorSet textAnim = new AnimatorSet();
        textAnim.playTogether(nameAlpha, nameY, tagAlpha, tagY);
        textAnim.setDuration(500);
        textAnim.setInterpolator(new DecelerateInterpolator());

        // ── Spinner + loading text ──────────────────────────────────────────
        ObjectAnimator spinnerAlpha  = ObjectAnimator.ofFloat(spinner,     View.ALPHA, 0f, 1f);
        ObjectAnimator loadingAlpha  = ObjectAnimator.ofFloat(loadingText, View.ALPHA, 0f, 1f);
        AnimatorSet spinnerAnim = new AnimatorSet();
        spinnerAnim.playTogether(spinnerAlpha, loadingAlpha);
        spinnerAnim.setDuration(400);

        // ── Chain: logo → text → spinner ────────────────────────────────────
        AnimatorSet fullAnim = new AnimatorSet();
        fullAnim.play(logoAnim)
                .before(textAnim);
        fullAnim.play(textAnim)
                .before(spinnerAnim);
        fullAnim.setStartDelay(200);
        fullAnim.start();

        // ── Navigate to MainActivity after 3 seconds ────────────────────────
        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            Intent intent = new Intent(SplashActivity.this, MainActivity.class);
            startActivity(intent);
            overridePendingTransition(android.R.anim.fade_in, android.R.anim.fade_out);
            finish();
        }, SPLASH_DURATION_MS);
    }
}

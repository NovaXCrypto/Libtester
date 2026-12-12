package com.ebgames.majesti;

import android.app.Activity;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import ir.tapsell.mediation.Tapsell;
import ir.tapsell.mediation.ad.AdStateListener;
import ir.tapsell.mediation.ad.request.RequestResultListener;
import ir.tapsell.mediation.ad.show.AdShowCompletionState;

public class MainActivity extends Activity {
    private static final String TAG = "MajestiDash";
    private static final String ZONE_ID = "690baa8bc424f72658802e1e";
    private Button showButton;
    private TextView statusView;
    private String loadedAdId;
    private boolean loading;
    private boolean sdkReady;
    private final Handler handler = new Handler(Looper.getMainLooper());
    private final Runnable initTimeout = () -> {
        if (!sdkReady) {
            Log.e(TAG, "Tapsell initialization timeout: callback not received");
            statusView.setText("راه‌اندازی تپسل پاسخ نداد؛ کلید برنامه و اتصال را بررسی کنید.");
            showButton.setEnabled(true);
            showButton.setText("تلاش دوباره");
        }
    };

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().setStatusBarColor(Color.rgb(10, 15, 30));
        getWindow().setNavigationBarColor(Color.rgb(10, 15, 30));
        createUi();
        statusView.setText("در حال راه‌اندازی SDK تپسل...");
        Tapsell.setInitializationListener(() -> runOnUiThread(() -> {
            handler.removeCallbacks(initTimeout);
            Log.i(TAG, "Tapsell initialization complete");
            Tapsell.setUserConsent(this, true);
            sdkReady = true;
            statusView.setText("SDK آماده شد؛ دریافت تبلیغ...");
            requestAd();
        }));
        Log.i(TAG, "Calling Tapsell.initialize()");
        Tapsell.initialize();
        handler.postDelayed(initTimeout, 20000);
    }

    private void createUi() {
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setGravity(Gravity.CENTER);
        root.setPadding(dp(26), dp(40), dp(26), dp(32));
        root.setBackgroundColor(Color.rgb(10, 15, 30));
        setContentView(root);

        TextView mark = text("M", 28, Color.WHITE, true);
        mark.setGravity(Gravity.CENTER);
        mark.setBackground(shape(0xFF7657F6, 22, 0));
        LinearLayout.LayoutParams markParams = new LinearLayout.LayoutParams(dp(72), dp(72));
        markParams.bottomMargin = dp(22);
        root.addView(mark, markParams);

        TextView brand = text("MAJESTI DASH", 15, 0xFFB9B8FF, true);
        brand.setGravity(Gravity.CENTER);
        root.addView(brand);

        TextView title = text("تبلیغ، با یک لمس", 29, Color.WHITE, true);
        title.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams titleParams = new LinearLayout.LayoutParams(-1, -2);
        titleParams.topMargin = dp(16);
        root.addView(title, titleParams);

        TextView subtitle = text("نمایش تبلیغ بینابینی تپسل", 15, 0xFF9BA8C5, false);
        subtitle.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams subtitleParams = new LinearLayout.LayoutParams(-1, -2);
        subtitleParams.topMargin = dp(10);
        root.addView(subtitle, subtitleParams);

        LinearLayout card = new LinearLayout(this);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setGravity(Gravity.CENTER);
        card.setPadding(dp(22), dp(26), dp(22), dp(24));
        card.setBackground(shape(0xFF151E35, 24, 0xFF283654));
        LinearLayout.LayoutParams cardParams = new LinearLayout.LayoutParams(-1, -2);
        cardParams.topMargin = dp(38);
        root.addView(card, cardParams);

        TextView tag = text("TAPSELL  •  INTERSTITIAL", 12, 0xFF9DABCD, true);
        tag.setGravity(Gravity.CENTER);
        card.addView(tag);

        statusView = text("در حال آماده‌سازی تبلیغ...", 14, 0xFFD8DDF0, false);
        statusView.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams statusParams = new LinearLayout.LayoutParams(-1, -2);
        statusParams.topMargin = dp(20);
        card.addView(statusView, statusParams);

        showButton = new Button(this);
        showButton.setText("نمایش تبلیغ");
        showButton.setTextSize(17);
        showButton.setTextColor(Color.WHITE);
        showButton.setAllCaps(false);
        showButton.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        showButton.setBackground(shape(0xFF7657F6, 16, 0));
        showButton.setMinHeight(dp(58));
        showButton.setPadding(dp(18), 0, dp(18), 0);
        showButton.setEnabled(false);
        showButton.setOnClickListener(this::showAd);
        LinearLayout.LayoutParams buttonParams = new LinearLayout.LayoutParams(-1, dp(58));
        buttonParams.topMargin = dp(24);
        card.addView(showButton, buttonParams);

        TextView footer = text("MAJESTI DASH  |  ANDROID", 11, 0xFF667493, true);
        footer.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams footerParams = new LinearLayout.LayoutParams(-1, -2);
        footerParams.topMargin = dp(32);
        root.addView(footer, footerParams);
    }

    private void requestAd() {
        if (!sdkReady || loading || loadedAdId != null) return;
        loading = true;
        showButton.setEnabled(false);
        showButton.setText("در حال بارگذاری...");
        statusView.setText("در حال ارسال درخواست تبلیغ...");
        Log.i(TAG, "Requesting interstitial. Zone: " + ZONE_ID);
        Tapsell.requestInterstitialAd(ZONE_ID, new RequestResultListener() {
            @Override
            public void onSuccess(String adId) {
                Log.i(TAG, "Interstitial request succeeded");
                runOnUiThread(() -> {
                    loadedAdId = adId;
                    loading = false;
                    showButton.setEnabled(true);
                    showButton.setText("نمایش تبلیغ");
                    statusView.setText("تبلیغ آماده نمایش است.");
                });
            }

            @Override
            public void onFailure(String message) {
                Log.e(TAG, "Interstitial request failed: " + message);
                runOnUiThread(() -> {
                    loading = false;
                    showButton.setEnabled(true);
                    showButton.setText("تلاش دوباره");
                    statusView.setText("خطای دریافت تبلیغ: " + message);
                });
            }
        });
    }

    private void showAd(View view) {
        if (loadedAdId == null) {
            requestAd();
            return;
        }
        String adId = loadedAdId;
        loadedAdId = null;
        showButton.setEnabled(false);
        showButton.setText("در حال نمایش...");
        Tapsell.showInterstitialAd(adId, this, new AdStateListener.Interstitial() {
            @Override
            public void onAdImpression() {
                runOnUiThread(() -> statusView.setText("تبلیغ در حال نمایش است."));
            }

            @Override
            public void onAdClicked() {
                runOnUiThread(() -> statusView.setText("روی تبلیغ کلیک شد."));
            }

            @Override
            public void onAdClosed(AdShowCompletionState completionState) {
                runOnUiThread(() -> {
                    statusView.setText(completionState == AdShowCompletionState.COMPLETED
                            ? "نمایش تبلیغ کامل شد." : "تبلیغ بسته شد.");
                    showButton.setEnabled(true);
                    showButton.setText("بارگذاری تبلیغ بعدی");
                    requestAd();
                });
            }

            @Override
            public void onAdFailed(String message) {
                Log.e(TAG, "Interstitial show failed: " + message);
                runOnUiThread(() -> {
                    statusView.setText("خطای نمایش تبلیغ: " + message);
                    showButton.setEnabled(true);
                    showButton.setText("تلاش دوباره");
                    requestAd();
                });
            }
        });
    }

    private TextView text(String value, int size, int color, boolean bold) {
        TextView view = new TextView(this);
        view.setText(value);
        view.setTextSize(size);
        view.setTextColor(color);
        view.setTypeface(Typeface.DEFAULT, bold ? Typeface.BOLD : Typeface.NORMAL);
        return view;
    }

    private GradientDrawable shape(int color, int radius, int stroke) {
        GradientDrawable drawable = new GradientDrawable();
        drawable.setColor(color);
        drawable.setCornerRadius(dp(radius));
        if (stroke != 0) drawable.setStroke(dp(1), stroke);
        return drawable;
    }

    private int dp(int value) {
        return (int) (value * getResources().getDisplayMetrics().density + 0.5f);
    }
}
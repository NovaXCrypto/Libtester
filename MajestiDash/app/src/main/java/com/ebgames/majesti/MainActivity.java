package com.ebgames.majesti;

import android.app.Activity;
import android.os.Bundle;
import android.util.Log;
import android.view.Gravity;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import ir.tapsell.mediation.Tapsell;
import ir.tapsell.mediation.ad.AdStateListener;
import ir.tapsell.mediation.ad.request.RequestResultListener;
import ir.tapsell.mediation.ad.show.AdShowCompletionState;

public class MainActivity extends Activity {
    private static final String TAG="MajestiDash";
    private static final String ZONE_ID="690baa8bc424f72658802e1e";
    private TextView status;
    private Button requestButton,showButton;
    private String adId;

    @Override
    protected void onCreate(Bundle state) {
        super.onCreate(state);
        LinearLayout root=new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setGravity(Gravity.CENTER);
        root.setPadding(24,24,24,24);
        root.setBackgroundColor(0xFF101828);
        status=new TextView(this);
        status.setTextColor(0xFFFFFFFF);
        status.setTextSize(16);
        status.setGravity(Gravity.CENTER);
        status.setText("برای شروع، دریافت تبلیغ را بزنید");
        requestButton=new Button(this);
        requestButton.setText("دریافت تبلیغ");
        showButton=new Button(this);
        showButton.setText("نمایش تبلیغ");
        showButton.setEnabled(false);
        root.addView(status,new LinearLayout.LayoutParams(-1,-2));
        root.addView(requestButton,new LinearLayout.LayoutParams(-1,-2));
        root.addView(showButton,new LinearLayout.LayoutParams(-1,-2));
        setContentView(root);
        requestButton.setOnClickListener(v->requestAd());
        showButton.setOnClickListener(v->showAd());
    }

    private void requestAd() {
        requestButton.setEnabled(false);
        showButton.setEnabled(false);
        status.setText("در حال دریافت تبلیغ...");
        Log.d(TAG,"requestInterstitialAd: "+ZONE_ID);
        Tapsell.requestInterstitialAd(ZONE_ID,new RequestResultListener() {
            @Override
            public void onSuccess(String id) {
                if(isDestroyed()) return;
                runOnUiThread(()->{
                    adId=id;
                    status.setText("تبلیغ دریافت شد.");
                    requestButton.setEnabled(true);
                    showButton.setEnabled(true);
                });
                Log.d(TAG,"onSuccess: "+id);
            }
            @Override
            public void onFailure(String message) {
                if(isDestroyed()) return;
                runOnUiThread(()->{
                    status.setText("خطا در دریافت: "+message);
                    requestButton.setEnabled(true);
                });
                Log.e(TAG,"onFailure: "+message);
            }
        });
    }

    private void showAd() {
        if(adId==null) return;
        String id=adId;
        adId=null;
        showButton.setEnabled(false);
        Tapsell.showInterstitialAd(id,this,new AdStateListener.Interstitial() {
            @Override
            public void onAdClosed(AdShowCompletionState state) {
                Log.d(TAG,"onAdClosed: "+state);
                runOnUiThread(()->{
                    status.setText("تبلیغ بسته شد.");
                    requestButton.setEnabled(true);
                });
            }
            @Override
            public void onAdImpression() {
                Log.d(TAG,"onAdImpression");
            }
            @Override
            public void onAdClicked() {
                Log.d(TAG,"onAdClicked");
            }
            @Override
            public void onAdFailed(String message) {
                Log.e(TAG,"onAdFailed: "+message);
                runOnUiThread(()->{
                    status.setText("خطای نمایش: "+message);
                    requestButton.setEnabled(true);
                });
            }
        });
    }
}
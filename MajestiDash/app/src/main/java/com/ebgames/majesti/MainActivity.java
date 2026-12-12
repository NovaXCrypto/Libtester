package com.ebgames.majesti;

import android.app.Activity;
import android.os.Bundle;
import android.util.Log;
import android.view.Gravity;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import ir.tapsell.plus.AdRequestCallback;
import ir.tapsell.plus.AdShowListener;
import ir.tapsell.plus.TapsellPlus;
import ir.tapsell.plus.TapsellPlusInitListener;
import ir.tapsell.plus.model.AdNetworkError;
import ir.tapsell.plus.model.AdNetworks;
import ir.tapsell.plus.model.TapsellPlusAdModel;
import ir.tapsell.plus.model.TapsellPlusErrorModel;

public class MainActivity extends Activity {
    private static final String TAG="MajestiDash";
    private static final String ZONE_ID="690baa8bc424f72658802e1e";
    private TextView status;
    private Button requestButton,showButton;
    private String responseId;
    private boolean initialized;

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
        status.setText("در حال راه‌اندازی تپسل پلاس...");
        requestButton=new Button(this);
        requestButton.setText("دریافت تبلیغ");
        requestButton.setEnabled(false);
        showButton=new Button(this);
        showButton.setText("نمایش تبلیغ");
        showButton.setEnabled(false);
        root.addView(status,new LinearLayout.LayoutParams(-1,-2));
        root.addView(requestButton,new LinearLayout.LayoutParams(-1,-2));
        root.addView(showButton,new LinearLayout.LayoutParams(-1,-2));
        setContentView(root);
        requestButton.setOnClickListener(v->requestAd());
        showButton.setOnClickListener(v->showAd());
        initializeTapsell();
    }

    private void initializeTapsell() {
        TapsellPlus.initialize(this,BuildConfig.TAPSELL_PLUS_APP_KEY,new TapsellPlusInitListener() {
            @Override
            public void onInitializeSuccess(AdNetworks networks) {
                initialized=true;
                Log.d(TAG,"Initialize success: "+networks.name());
                runOnUiThread(()->{
                    status.setText("تپسل پلاس آماده است.");
                    requestButton.setEnabled(true);
                });
            }
            @Override
            public void onInitializeFailed(AdNetworks networks,AdNetworkError error) {
                Log.e(TAG,"Initialize failed: "+networks.name()+" / "+error.getErrorMessage());
                runOnUiThread(()->status.setText("خطای راه‌اندازی: "+error.getErrorMessage()));
            }
        });
        TapsellPlus.setDebugMode(Log.DEBUG);
    }

    private void requestAd() {
        if(!initialized) return;
        requestButton.setEnabled(false);
        showButton.setEnabled(false);
        responseId=null;
        status.setText("در حال دریافت تبلیغ...");
        Log.d(TAG,"Request interstitial: "+ZONE_ID);
        TapsellPlus.requestInterstitialAd(this,ZONE_ID,new AdRequestCallback() {
            @Override
            public void response(TapsellPlusAdModel model) {
                super.response(model);
                if(isFinishing()||isDestroyed()) return;
                responseId=model.getResponseId();
                Log.d(TAG,"Ad response received");
                runOnUiThread(()->{
                    status.setText("تبلیغ دریافت شد.");
                    requestButton.setEnabled(true);
                    showButton.setEnabled(true);
                });
            }
            @Override
            public void error(@NonNull String message) {
                if(isFinishing()||isDestroyed()) return;
                Log.e(TAG,"Request error: "+message);
                runOnUiThread(()->{
                    status.setText("خطا در دریافت: "+message);
                    requestButton.setEnabled(true);
                });
            }
        });
    }

    private void showAd() {
        if(responseId==null) return;
        String id=responseId;
        responseId=null;
        showButton.setEnabled(false);
        requestButton.setEnabled(false);
        TapsellPlus.showInterstitialAd(this,id,new AdShowListener() {
            @Override
            public void onOpened(TapsellPlusAdModel model) {
                super.onOpened(model);
                Log.d(TAG,"Ad opened");
                runOnUiThread(()->status.setText("تبلیغ در حال نمایش است."));
            }
            @Override
            public void onClosed(TapsellPlusAdModel model) {
                super.onClosed(model);
                Log.d(TAG,"Ad closed");
                runOnUiThread(()->{
                    status.setText("تبلیغ بسته شد.");
                    requestButton.setEnabled(true);
                });
            }
            @Override
            public void onError(TapsellPlusErrorModel error) {
                super.onError(error);
                Log.e(TAG,"Show error: "+error);
                runOnUiThread(()->{
                    status.setText("خطای نمایش: "+error);
                    requestButton.setEnabled(true);
                });
            }
        });
    }
}
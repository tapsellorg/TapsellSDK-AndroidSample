package ir.tapsell.sample.activities.navideAds;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import ir.tapsell.sample.R;
import ir.tapsell.sample.model.ZoneType;
import ir.tapsell.sample.utils.Tools;
import ir.tapsell.sample.utils.ZoneSpinner;
import ir.tapsell.sdk.TapsellAdRequestListener;
import ir.tapsell.sdk.nativeads.TapsellNativeBannerManager;
import ir.tapsell.sdk.nativeads.TapsellNativeBannerViewManager;

public class NativeBannerActivity extends AppCompatActivity implements View.OnClickListener {

    private final static String TAG = "NativeBannerActivity";
    private Button btnShow;
    private TapsellNativeBannerViewManager nativeBannerViewManager;
    private String adId = null;
    private String zoneId;
    private TextView tvLog;
    private ZoneSpinner zoneSpinner;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_native_banner);
        initView();
    }

    private void initView() {
        zoneSpinner = new ZoneSpinner(this, ZoneType.NATIVE);

        FrameLayout adContainer = findViewById(R.id.adContainer);
        Button btnRequest = findViewById(R.id.btnRequest);
        btnShow = findViewById(R.id.btnShow);
        tvLog = findViewById(R.id.tvLog);

        btnRequest.setOnClickListener(this);
        btnShow.setOnClickListener(this);

        nativeBannerViewManager = new TapsellNativeBannerManager.Builder()
                .setParentView(adContainer)
                .setContentViewTemplate(R.layout.tapsell_content_banner_ad_template)
                .inflateTemplate(this);
    }

    @Override
    public void onClick(View v) {
        int id = v.getId();
        if (id == R.id.btnRequest) {
            requestNativeBannerAd();
        } else if (id == R.id.btnShow) {
            showAd();
        }
    }

    private void requestNativeBannerAd() {
        final String zoneId = zoneSpinner.selectedZone().id;
        TapsellNativeBannerManager.getAd(this, zoneId,
                new TapsellAdRequestListener() {
                    @Override
                    public void onAdAvailable(String adId) {
                        Log.d(TAG, "onResponse");

                        if (Tools.isActivityDestroyed(NativeBannerActivity.this)) {
                            return;
                        }

                        tvLog.append("\nonAdAvailable");
                        NativeBannerActivity.this.adId = adId;
                        NativeBannerActivity.this.zoneId = zoneId;
                        btnShow.setEnabled(true);
                    }

                    @Override
                    public void onError(String message) {
                        if (Tools.isActivityDestroyed(NativeBannerActivity.this)) {
                            return;
                        }

                        Log.d(TAG, "onFailed" + message);
                        tvLog.append("\nonFailed " + message);
                    }
                });
    }

    private void showAd() {
        if (adId == null) {
            return;
        }

        TapsellNativeBannerManager.bindAd(
                this,
                nativeBannerViewManager,
                zoneId,
                adId);

        btnShow.setEnabled(false);
    }
}

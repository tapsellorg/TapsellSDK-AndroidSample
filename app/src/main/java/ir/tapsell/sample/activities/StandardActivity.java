package ir.tapsell.sample.activities;

import android.os.Bundle;
import android.util.Log;

import androidx.appcompat.app.AppCompatActivity;

import ir.tapsell.sample.R;
import ir.tapsell.sample.model.ZoneType;
import ir.tapsell.sample.utils.ZoneSpinner;
import ir.tapsell.sdk.bannerads.TapsellBannerType;
import ir.tapsell.sdk.bannerads.TapsellBannerView;
import ir.tapsell.sdk.bannerads.TapsellBannerViewEventListener;

public class StandardActivity extends AppCompatActivity {

    private static final String TAG = "StandardActivity";
    private TapsellBannerView tapsellBannerView;
    private ZoneSpinner zoneSpinner;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_standard);

        zoneSpinner = new ZoneSpinner(this, ZoneType.BANNER);

        tapsellBannerView = findViewById(R.id.bannerView);
        tapsellBannerView.setEventListener(new TapsellBannerViewEventListener() {
            @Override
            public void onNoAdAvailable() {

                Log.e("onNoAdAvailable", "called!");
            }

            @Override
            public void onNoNetwork() {

                Log.e(TAG, "onNoNetwork");
            }

            @Override
            public void onError(String errorMessage) {

                Log.e(TAG, "onError" + errorMessage);
            }

            @Override
            public void onRequestFilled() {

                Log.e(TAG, "onRequestFilled");
            }

            @Override
            public void onHideBannerView() {

                Log.e(TAG, "onHideBannerView");
            }

            @Override
            public void onAdClicked() {
                Log.d(TAG, "onAdClicked");
            }
        });

        zoneSpinner.setOnZoneSelectedListener(zone ->
                tapsellBannerView.loadAd(StandardActivity.this, zone.id, TapsellBannerType.BANNER_320x50));
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        tapsellBannerView.destroy();
    }
}

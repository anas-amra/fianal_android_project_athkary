package com.example.test;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;

import com.android.volley.Request;
import com.android.volley.toolbox.JsonObjectRequest;
import com.example.test.api.AppController;

import org.json.JSONObject;

public class prayer_times extends AppCompatActivity {

    ImageView ivBack;
    TextView tvRefresh;

    TextView tvLocation, tvDate;
    TextView tvFajr, tvSunrise, tvDhuhr, tvAsr, tvMaghrib, tvIsha;

    ProgressBar progress;
    TextView tvError;

    String city = "Gaza";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_prayer_times);

        ivBack = findViewById(R.id.iv_back);
        tvRefresh = findViewById(R.id.tv_refresh);

        tvLocation = findViewById(R.id.tv_location);
        tvDate = findViewById(R.id.tv_date);

        tvFajr = findViewById(R.id.tv_fajr);
        tvSunrise = findViewById(R.id.tv_sunrise);
        tvDhuhr = findViewById(R.id.tv_dhuhr);
        tvAsr = findViewById(R.id.tv_asr);
        tvMaghrib = findViewById(R.id.tv_maghrib);
        tvIsha = findViewById(R.id.tv_isha);

        progress = findViewById(R.id.progress);
        tvError = findViewById(R.id.tv_error);

        ivBack.setOnClickListener(v -> finish());
        tvRefresh.setOnClickListener(v -> fetchPrayerTimes());

        fetchPrayerTimes();
    }

    private void fetchPrayerTimes() {

        showLoading(true);
        showError(false, "");

        // رابط حسب المدينة
        String url;
        if (city.equals("Gaza")) {
            tvLocation.setText("المدينة: غزة");
            url = AppController.PRAYER_TIMES_GAZA;
        } else {
            tvLocation.setText("المدينة: القدس");
            url = AppController.PRAYER_TIMES_JERUSALEM;
        }

        JsonObjectRequest request = new JsonObjectRequest(
                Request.Method.GET,
                url,
                null,
                response -> {
                    try {
                        JSONObject data = response.getJSONObject("data");

                        String readableDate = data.getJSONObject("date").getString("readable");
                        tvDate.setText("التاريخ: " + readableDate);

                        JSONObject timings = data.getJSONObject("timings");

                        tvFajr.setText(cleanTime(timings.getString("Fajr")));
                        tvSunrise.setText(cleanTime(timings.getString("Sunrise")));
                        tvDhuhr.setText(cleanTime(timings.getString("Dhuhr")));
                        tvAsr.setText(cleanTime(timings.getString("Asr")));
                        tvMaghrib.setText(cleanTime(timings.getString("Maghrib")));
                        tvIsha.setText(cleanTime(timings.getString("Isha")));

                        showLoading(false);

                    } catch (Exception e) {
                        showLoading(false);
                        showError(true, "خطأ في قراءة البيانات");
                    }
                },
                error -> {
                    // إذا غزة فشلت نجرب القدس تلقائيًا
                    if (city.equals("Gaza")) {
                        city = "Jerusalem";
                        fetchPrayerTimes();
                    } else {
                        showLoading(false);
                        showError(true, "مشكلة في الاتصال بالإنترنت");
                    }
                }
        );

        //  requestQueue من AppController
        AppController.getInstance().addToRequestQueue(request);
    }

    private String cleanTime(String time24) {

        if (time24 == null || time24.equals("")) return "--:--";

        // إزالة أي نص زائد مثل (IST)
        int spaceIndex = time24.indexOf(" ");
        if (spaceIndex > 0) {
            time24 = time24.substring(0, spaceIndex);
        }

        try {
            String[] parts = time24.split(":");
            int hour = Integer.parseInt(parts[0]);
            String minute = parts[1];

            String period = "ص";

            if (hour >= 12) {
                period = "م";
            }

            hour = hour % 12;
            if (hour == 0) hour = 12;

            return hour + ":" + minute + " " + period;

        } catch (Exception e) {
            return time24;
        }
    }


    private void showLoading(boolean show) {
        progress.setVisibility(show ? View.VISIBLE : View.GONE);
    }

    private void showError(boolean show, String msg) {
        tvError.setVisibility(show ? View.VISIBLE : View.GONE);
        tvError.setText(msg);
    }
}

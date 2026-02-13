package com.example.test;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.Button;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.example.test.db.AzkarDBHelper;

public class elec_sebha extends AppCompatActivity {

    TextView counterTextView;
    RelativeLayout btnTasbeeh;
    Button btnReset;

    AzkarDBHelper db;
    String uid;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_elec_sebha);

        counterTextView = findViewById(R.id.counterTextView);
        btnTasbeeh = findViewById(R.id.btnTasbeeh);
        btnReset = findViewById(R.id.btnReset);

        db = new AzkarDBHelper(this);

        //  جلب uid الحقيقي بعد تسجيل الدخول
        uid = getSharedPreferences("user", MODE_PRIVATE)
                .getString("uid", null);

        // حماية إضافية
        if (uid == null) {
            finish();
            return;
        }

        //  عند فتح الصفحة: جلب القيمة من DB
        int counter = db.getTasbeehCount(uid);
        counterTextView.setText(String.valueOf(counter));

        //  زر التسبيح: UPDATE +1
        btnTasbeeh.setOnClickListener(view -> {
            int newValue = db.incrementTasbeeh(uid);
            counterTextView.setText(String.valueOf(newValue));
        });

        //  زر Reset: UPDATE = 0
        btnReset.setOnClickListener(view -> {
            db.resetTasbeeh(uid);
            counterTextView.setText("0");
        });
    }
}

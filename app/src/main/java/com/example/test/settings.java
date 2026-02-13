package com.example.test;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

import com.example.test.fragments.TextSizeFragment;
import android.content.Intent;
import com.google.firebase.auth.FirebaseAuth;


public class settings extends AppCompatActivity {
    Button btnLogout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_settings);


        btnLogout = findViewById(R.id.btnLogout);

        btnLogout.setOnClickListener(v -> {

                    // 1 تسجيل الخروج من Firebase
                    FirebaseAuth.getInstance().signOut();

                    // 2 حذف uid من SharedPreferences
                    getSharedPreferences("user", MODE_PRIVATE)
                            .edit()
                            .remove("uid")
                            .apply();

                    // 3 الرجوع لصفحة تسجيل الدخول
                    Intent intent = new Intent(settings.this, EmailPasswordActivity.class);
                    //يمنع الرجوع بزر Back إلى MainActivity
                    //يمسح كل الـ Activities السابقة من الـ Stack
                    intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                    startActivity(intent);
                });

        Button btn_textSize_settings =findViewById(R.id.btn_textSize_settings);

        FrameLayout frame_Layout = findViewById(R.id.frame_layout);

        btn_textSize_settings.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                TextSizeFragment textSizeFragment = new TextSizeFragment();
                FragmentManager myFragmentManager = getSupportFragmentManager();
                FragmentTransaction myFragmentTransaction = myFragmentManager.beginTransaction();
                myFragmentTransaction.replace(R.id.frame_layout,textSizeFragment);
                myFragmentTransaction.addToBackStack("TextSize");
                myFragmentTransaction.commit();

            }
        });


    }
}
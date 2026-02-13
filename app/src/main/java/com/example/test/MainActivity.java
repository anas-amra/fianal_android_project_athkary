package com.example.test;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.Toast;

import com.example.test.adapters.AthkarRecyclerAdapter;
import com.example.test.db.AzkarDBHelper;
import com.example.test.models.Athkar;
import com.example.test.models.Category;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    RecyclerView rv;
    ArrayList<Category> categoryList;

    AthkarRecyclerAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        AzkarDBHelper db = new AzkarDBHelper(this);

        if (!db.hasCategories()) {
            db.insertCategory("أذكار الصباح", R.drawable.sun);
            db.insertCategory("أذكار المساء", R.drawable.crescentmoon64);
            db.insertCategory("دعاء السفر", R.drawable.travel);
            db.insertCategory("دعاء الذهاب للمسجد", R.drawable.mosque);
            db.insertCategory("دعاء الاستيقاظ", R.drawable.alarmclock);
            db.insertCategory("دعاء قبل النوم", R.drawable.sleep);
            db.insertCategory("تسابيح", R.drawable.carpet);
            db.insertCategory("مسبحة إلكترونية", R.drawable.tasbih);
            db.insertCategory("أذكار الصلاة", R.drawable.pray);
            db.insertCategory("بعد الصلاة", R.drawable.pray2);
            db.insertCategory("سماع الأذان", R.drawable.adzan);
            db.insertCategory("دعاء الاستخارة", R.drawable.pray4);
            db.insertCategory("صلاة الجنازة", R.drawable.casket);
            db.insertCategory("دعاء قضاء الدين", R.drawable.loan);
            db.insertCategory("أوقات الصلاة", R.drawable.pray_time);

        }


        rv = findViewById(R.id.rv_athkar);

        categoryList = db.getAllCategories();

        adapter = new AthkarRecyclerAdapter(categoryList, MainActivity.this);

        rv.setLayoutManager(new GridLayoutManager(MainActivity.this, 2));
        rv.setAdapter(adapter);

        adapter.setOnItemClickListener(position -> {

            Category item = categoryList.get(position);

            switch (item.getId()) {
                case 1:
                    startActivity(new Intent(this, morning.class));
                    break;
                case 2:
                    startActivity(new Intent(this, evening.class));
                    break;
                case 3:
                    startActivity(new Intent(this, travel.class));
                    break;

                case 15:
                    startActivity(new Intent(this, prayer_times.class));
                    break;

                case 4:
                    startActivity(new Intent(this, mosque.class));
                    break;

                case 5:
                    startActivity(new Intent(this, wake_up.class));
                    break;

                case 6:
                    startActivity(new Intent(this, sleep_pray.class));
                    break;

                case 7:
                    startActivity(new Intent(this, tasbeeh.class));
                    break;

                case 8:
                    startActivity(new Intent(this, elec_sebha.class));
                    break;

                case 9:
                    startActivity(new Intent(this, athkar_pray.class));
                    break;

                case 10:
                    startActivity(new Intent(this, after_pray.class));
                    break;

                case 11:
                    startActivity(new Intent(this, athan.class));
                    break;

                case 12:
                    startActivity(new Intent(this, istekhara.class));
                    break;

                case 13:
                    startActivity(new Intent(this, casket.class));
                    break;

                case 14:
                    startActivity(new Intent(this, loan.class));
                    break;
            }
        });

        ImageView iv_settings = findViewById(R.id.iv_settings);
        iv_settings.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent settings_intent = new Intent(MainActivity.this, settings.class);
                startActivity(settings_intent);
                Toast.makeText(MainActivity.this, "الاعدادات", Toast.LENGTH_SHORT).show();
            }
        });
    }
}

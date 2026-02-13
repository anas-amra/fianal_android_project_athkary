package com.example.test.db;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import com.example.test.models.AthkarModel;
import com.example.test.models.Category;
import com.example.test.models.TasbeehProgress;

import android.content.ContentValues;
import android.database.Cursor;
import java.util.ArrayList;


public class AzkarDBHelper extends SQLiteOpenHelper {

    private static final String DB_NAME = "azkar_db";
    private static final int DB_VERSION = 1;

    public AzkarDBHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // Create tables
        db.execSQL(Category.CREATE_TABLE);
        db.execSQL(AthkarModel.CREATE_TABLE);
        db.execSQL(TasbeehProgress.CREATE_TABLE);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // Simple way (early development): drop and recreate
        db.execSQL("DROP TABLE IF EXISTS " + AthkarModel.TABLE_NAME);
        db.execSQL("DROP TABLE IF EXISTS " + Category.TABLE_NAME);
        db.execSQL("DROP TABLE IF EXISTS " + TasbeehProgress.TABLE_NAME);
        onCreate(db);
    }

//============================= categories ================================

    // 1) فحص هل جدول categories فيه بيانات
    public boolean hasCategories() {
        SQLiteDatabase db = getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT COUNT(*) FROM " + Category.TABLE_NAME, null);
        boolean hasData = false;
        if (cursor.moveToFirst()) {
            int count = cursor.getInt(0);
            hasData = count > 0;
        }
        cursor.close();
        return hasData;
    }

    // 2) Insert category
    public long insertCategory(String name, int iconRes) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(Category.COL_NAME, name);
        values.put(Category.COL_ICON_RES, iconRes);
        return db.insert(Category.TABLE_NAME, null, values);
    }

    // 3) Get all categories
    public ArrayList<Category> getAllCategories() {
        ArrayList<Category> list = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();

        Cursor cursor = db.rawQuery(
                "SELECT * FROM " + Category.TABLE_NAME + " ORDER BY " + Category.COL_ID + " ASC",
                null
        );

        if (cursor.moveToFirst()) {
            do {
                int id = cursor.getInt(cursor.getColumnIndexOrThrow(Category.COL_ID));
                String name = cursor.getString(cursor.getColumnIndexOrThrow(Category.COL_NAME));
                int iconRes = cursor.getInt(cursor.getColumnIndexOrThrow(Category.COL_ICON_RES));

                list.add(new Category(id, name, iconRes));
            } while (cursor.moveToNext());
        }

        cursor.close();
        return list;
    }
//============================= incrementTasbeeh ================================
    // 1) هل يوجد سجل للمستخدم؟
    private boolean hasTasbeehRow(String uid) {
        SQLiteDatabase db = getReadableDatabase();
        Cursor c = db.rawQuery(
                "SELECT " + TasbeehProgress.COL_UID + " FROM " + TasbeehProgress.TABLE_NAME +
                        " WHERE " + TasbeehProgress.COL_UID + "=?",
                new String[]{uid}
        );
        boolean exists = c.moveToFirst();
        c.close();
        return exists;
    }

    // 2) إنشاء سجل أول مرة (INSERT)
    private void createTasbeehRow(String uid) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(TasbeehProgress.COL_UID, uid);
        values.put(TasbeehProgress.COL_TOTAL, 0);
        values.put(TasbeehProgress.COL_LAST_UPDATED, System.currentTimeMillis());
        db.insert(TasbeehProgress.TABLE_NAME, null, values);
    }

    // 3) جلب العداد (SELECT) + إذا مش موجود يعمل INSERT تلقائيًا
    public int getTasbeehCount(String uid) {
        if (!hasTasbeehRow(uid)) {
            createTasbeehRow(uid);
        }

        SQLiteDatabase db = getReadableDatabase();
        Cursor c = db.rawQuery(
                "SELECT " + TasbeehProgress.COL_TOTAL + " FROM " + TasbeehProgress.TABLE_NAME +
                        " WHERE " + TasbeehProgress.COL_UID + "=?",
                new String[]{uid}
        );

        int count = 0;
        if (c.moveToFirst()) {
            count = c.getInt(0);
        }
        c.close();
        return count;
    }

    // 4) تحديث العداد (UPDATE) +1
    public int incrementTasbeeh(String uid) {
        int current = getTasbeehCount(uid); // يضمن وجود السجل
        int newValue = current + 1;

        SQLiteDatabase db = getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(TasbeehProgress.COL_TOTAL, newValue);
        values.put(TasbeehProgress.COL_LAST_UPDATED, System.currentTimeMillis());

        db.update(
                TasbeehProgress.TABLE_NAME,
                values,
                TasbeehProgress.COL_UID + "=?",
                new String[]{uid}
        );

        return newValue;
    }

    // 5) Reset العداد (UPDATE = 0)
    public void resetTasbeeh(String uid) {
        getTasbeehCount(uid); // يضمن وجود السجل

        SQLiteDatabase db = getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(TasbeehProgress.COL_TOTAL, 0);
        values.put(TasbeehProgress.COL_LAST_UPDATED, System.currentTimeMillis());

        db.update(
                TasbeehProgress.TABLE_NAME,
                values,
                TasbeehProgress.COL_UID + "=?",
                new String[]{uid}
        );
    }


}

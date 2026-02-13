package com.example.test.models;

public class AthkarModel {

    public static final String TABLE_NAME = "athkar";
    public static final String COL_ID = "id";
    public static final String COL_CATEGORY_ID = "category_id";
    public static final String COL_TITLE = "title";
    public static final String COL_BODY = "body";
    public static final String COL_REPEAT = "repeat_count";

    public static final String CREATE_TABLE =
            "CREATE TABLE " + TABLE_NAME + " ("
                    + COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                    + COL_CATEGORY_ID + " INTEGER NOT NULL, "
                    + COL_TITLE + " TEXT NOT NULL, "
                    + COL_BODY + " TEXT NOT NULL, "
                    + COL_REPEAT + " INTEGER NOT NULL DEFAULT 1, "
                    + "FOREIGN KEY(" + COL_CATEGORY_ID + ") REFERENCES "
                    + Category.TABLE_NAME + "(" + Category.COL_ID + ")"
                    + ");";

    private int id;
    private int categoryId;
    private String title;
    private String body;
    private int repeatCount;

    public AthkarModel() {}

    public AthkarModel(int id, int categoryId, String title, String body, int repeatCount) {
        this.id = id;
        this.categoryId = categoryId;
        this.title = title;
        this.body = body;
        this.repeatCount = repeatCount;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getCategoryId() { return categoryId; }
    public void setCategoryId(int categoryId) { this.categoryId = categoryId; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getBody() { return body; }
    public void setBody(String body) { this.body = body; }

    public int getRepeatCount() { return repeatCount; }
    public void setRepeatCount(int repeatCount) { this.repeatCount = repeatCount; }
}

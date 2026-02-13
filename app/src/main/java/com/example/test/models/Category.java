package com.example.test.models;

public class Category {

    // Table & Columns
    public static final String TABLE_NAME = "categories";
    public static final String COL_ID = "id";
    public static final String COL_NAME = "name";
    public static final String COL_ICON_RES = "icon_res";

    // Create table query
    public static final String CREATE_TABLE =
            "CREATE TABLE " + TABLE_NAME + " ("
                    + COL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
                    + COL_NAME + " TEXT NOT NULL, "
                    + COL_ICON_RES + " INTEGER NOT NULL"
                    + ");";

    private int id;
    private String name;
    private int iconRes;

    public Category() {}

    public Category(int id, String name, int iconRes) {
        this.id = id;
        this.name = name;
        this.iconRes = iconRes;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getIconRes() { return iconRes; }
    public void setIconRes(int iconRes) { this.iconRes = iconRes; }
}

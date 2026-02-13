package com.example.test.models;

public class TasbeehProgress {

    public static final String TABLE_NAME = "tasbeeh_progress";
    public static final String COL_UID = "uid";
    public static final String COL_TOTAL = "total_count";
    public static final String COL_LAST_UPDATED = "last_updated";

    public static final String CREATE_TABLE =
            "CREATE TABLE " + TABLE_NAME + " ("
                    + COL_UID + " TEXT PRIMARY KEY, "
                    + COL_TOTAL + " INTEGER NOT NULL DEFAULT 0, "
                    + COL_LAST_UPDATED + " INTEGER"
                    + ");";

    private String uid;
    private int totalCount;
    private long lastUpdated;

    public TasbeehProgress() {}

    public TasbeehProgress(String uid, int totalCount, long lastUpdated) {
        this.uid = uid;
        this.totalCount = totalCount;
        this.lastUpdated = lastUpdated;
    }

    public String getUid() { return uid; }
    public void setUid(String uid) { this.uid = uid; }

    public int getTotalCount() { return totalCount; }
    public void setTotalCount(int totalCount) { this.totalCount = totalCount; }

    public long getLastUpdated() { return lastUpdated; }
    public void setLastUpdated(long lastUpdated) { this.lastUpdated = lastUpdated; }
}

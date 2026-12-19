package com.example.attendanceapp;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {

    public DatabaseHelper(Context context) {
        super(context, "attendance.db", null, 2);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {

        db.execSQL("CREATE TABLE students (" +
                "id TEXT PRIMARY KEY, " +
                "name TEXT NOT NULL)");

        createAttendanceTable(db);
    }

    private void createAttendanceTable(SQLiteDatabase db) {

        db.execSQL("CREATE TABLE IF NOT EXISTS attendance (" +
                "student_id TEXT NOT NULL, " +
                "date TEXT NOT NULL, " +
                "status INTEGER NOT NULL, " +
                "PRIMARY KEY(student_id, date), " +
                "FOREIGN KEY(student_id) REFERENCES students(id) " +
                "ON DELETE CASCADE)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db,
                          int oldVersion, int newVersion) {

        if (oldVersion < 2) {
            createAttendanceTable(db);
        }
    }

    @Override
    public void onConfigure(SQLiteDatabase db) {
        super.onConfigure(db);
        db.setForeignKeyConstraintsEnabled(true);
    }
}
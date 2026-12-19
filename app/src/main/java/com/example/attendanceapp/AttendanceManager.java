package com.example.attendanceapp;

import android.content.Context;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

public class AttendanceManager {

    // more than this = student gets an alert
    public static final int ABSENCE_LIMIT = 3;

    private final DatabaseHelper dbHelper;

    public AttendanceManager(Context context) {
        dbHelper = new DatabaseHelper(context);
    }

    public boolean saveAttendance(String studentId,
                                  String date,
                                  boolean present) {

        SQLiteDatabase db = dbHelper.getWritableDatabase();

        ContentValues values = new ContentValues();

        values.put("student_id", studentId);
        values.put("date", date);
        values.put("status", present ? 1 : 0);

        long result = db.insertWithOnConflict(
                "attendance",
                null,
                values,
                SQLiteDatabase.CONFLICT_REPLACE
        );

        return result != -1;
    }

    public boolean getAttendance(String studentId, String date) {

        SQLiteDatabase db = dbHelper.getReadableDatabase();

        try (Cursor cursor = db.rawQuery(
                "SELECT status FROM attendance " +
                        "WHERE student_id = ? AND date = ?",
                new String[]{studentId, date})) {

            if (cursor.moveToFirst()) {
                return cursor.getInt(0) == 1;
            }
        }

        return false;
    }

    public int getAbsenceCount(String studentId) {

        SQLiteDatabase db = dbHelper.getReadableDatabase();

        try (Cursor cursor = db.rawQuery(
                "SELECT COUNT(*) FROM attendance " +
                        "WHERE student_id = ? AND status = 0",
                new String[]{studentId})) {

            if (cursor.moveToFirst()) {
                return cursor.getInt(0);
            }
        }

        return 0;
    }
}

package com.example.attendanceapp;

import android.content.Context;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.util.ArrayList;

public class StudentManager {

    private final DatabaseHelper dbHelper;

    public StudentManager(Context context) {
        dbHelper = new DatabaseHelper(context);
    }

    public boolean addStudent(String id, String name) {

        id = id.trim();
        name = name.trim();

        if (id.isEmpty() || name.isEmpty()) {
            return false;
        }

        SQLiteDatabase db = dbHelper.getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put("id", id);
        values.put("name", name);

        long result = db.insertWithOnConflict(
                "students",
                null,
                values,
                SQLiteDatabase.CONFLICT_IGNORE
        );

        return result != -1;
    }

    public boolean removeStudent(String id) {

        SQLiteDatabase db = dbHelper.getWritableDatabase();

        int result = db.delete(
                "students",
                "id = ?",
                new String[]{id.trim()}
        );

        return result > 0;
    }

    public ArrayList<Student> getStudents() {

        ArrayList<Student> students = new ArrayList<>();

        SQLiteDatabase db = dbHelper.getReadableDatabase();

        try (Cursor cursor = db.rawQuery(
                "SELECT id, name FROM students ORDER BY name",
                null)) {

            while (cursor.moveToNext()) {

                String id = cursor.getString(0);
                String name = cursor.getString(1);

                students.add(new Student(id, name));
            }
        }

        return students;
    }
}

package com.example.attendanceapp;

/** One notification that was sent to a student. */
public class NoteItem {
    public int id;
    public int studentId;
    public String name;
    public String code;
    public int count;
    public long time;
    public String message;
    /** true only if the Android notification was really shown (not saved to the log) */
    public boolean shown = false;

    public NoteItem(int id, int studentId, String name, String code, int count, long time, String message) {
        this.id = id;
        this.studentId = studentId;
        this.name = name;
        this.code = code;
        this.count = count;
        this.time = time;
        this.message = message;
    }
}

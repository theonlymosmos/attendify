package com.example.attendanceapp;

import android.app.DatePickerDialog;
import android.graphics.Color;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.TypefaceSpan;
import android.util.Log;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

public class AttendanceActivity extends AppCompatActivity {

    StudentManager studentManager;
    AttendanceManager attendanceManager;

    ArrayList<Student> students;

    ListView studentList;
    Button saveButton;
    TextView dateText;

    String date;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_attendance);

        studentManager = new StudentManager(this);
        attendanceManager = new AttendanceManager(this);

        studentList = findViewById(R.id.studentList);
        saveButton = findViewById(R.id.saveButton);
        dateText = findViewById(R.id.dateText);

        date = new SimpleDateFormat(
                "yyyy-MM-dd", Locale.US
        ).format(new Date());

        dateText.setText(date);

        loadStudents();

        saveButton.setOnClickListener(v -> saveAttendance());
        dateText.setOnClickListener(v -> pickDate());
    }

    // so we can take attendance for other days too
    private void pickDate() {
        Calendar c = Calendar.getInstance();

        new DatePickerDialog(this, (view, year, month, day) -> {
            date = String.format(Locale.US, "%04d-%02d-%02d", year, month + 1, day);
            dateText.setText(date);
            loadStudents(); // show what was saved for that day
        }, c.get(Calendar.YEAR), c.get(Calendar.MONTH), c.get(Calendar.DAY_OF_MONTH)).show();
    }

    private void loadStudents() {

        students = studentManager.getStudents();

        ArrayList<CharSequence> names = new ArrayList<>();

        for (Student student : students) {
            String name = student.getName().toUpperCase();
            SpannableString row = new SpannableString(name + "\nID " + student.getId());

            // ID line: smaller, gray, monospace
            int start = name.length() + 1;
            int end = row.length();
            row.setSpan(new TypefaceSpan("monospace"), start, end, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
            row.setSpan(new ForegroundColorSpan(Color.parseColor("#4A4A4A")), start, end, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
            row.setSpan(new RelativeSizeSpan(0.85f), start, end, Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);

            names.add(row);
        }

        ArrayAdapter<CharSequence> adapter = new ArrayAdapter<>(
                this,
                R.layout.item_check,
                names
        );

        studentList.setAdapter(adapter);
        studentList.setChoiceMode(ListView.CHOICE_MODE_MULTIPLE);

        for (int i = 0; i < students.size(); i++) {

            boolean status = attendanceManager.getAttendance(
                    students.get(i).getId(), date
            );

            studentList.setItemChecked(i, status);
        }

        saveButton.setEnabled(!students.isEmpty());

        if (students.isEmpty()) {
            Toast.makeText(this,
                    "No students registered",
                    Toast.LENGTH_SHORT).show();
        }
    }

    private void saveAttendance() {

        int present = 0;
        int absent = 0;
        int failed = 0;

        for (int i = 0; i < students.size(); i++) {

            Student student = students.get(i);

            boolean status = studentList.isItemChecked(i);

            boolean saved = attendanceManager.saveAttendance(
                    student.getId(),
                    date,
                    status
            );

            if (!saved) {
                failed++;
                continue;
            }

            if (status) {
                present++;
            } else {
                absent++;
            }
        }

        String message = "Attendance Saved!"
                + "\nPresent: " + present
                + "\nAbsent: " + absent;

        if (failed > 0) {
            message = "Some records failed to save"
                    + "\nPresent: " + present
                    + "\nAbsent: " + absent
                    + "\nFailed: " + failed;
        }

        Toast.makeText(this,
                message,
                Toast.LENGTH_LONG).show();

        notifyAbsentStudents();
    }

    // feature 4: notification for anyone with more than 3 absences
    private void notifyAbsentStudents() {
        for (Student student : students) {
            int count = attendanceManager.getAbsenceCount(student.getId());

            if (count > AttendanceManager.ABSENCE_LIMIT) {
                String msg = count + " absences and counting. One more skip and the course credit "
                        + "is on the line, time to talk to your instructor.";

                int id = student.getId().hashCode(); // number id for the notification
                NoteItem note = new NoteItem(id, id, student.getName(), student.getId(),
                        count, System.currentTimeMillis(), msg);

                boolean shown = NotificationHelper.show(this, note);
                Log.d("Absence", "notify " + student.getName() + " (" + count + " absences) shown=" + shown);
            }
        }
    }
}
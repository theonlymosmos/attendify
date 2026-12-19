package com.example.attendanceapp;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private StudentManager manager;
    private AttendanceManager attendanceManager;

    private EditText studentName;
    private EditText studentId;
    private TextView studentCount;
    private TextView riskCount;
    private TextView emptyText;
    private LinearLayout studentsContainer;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        manager = new StudentManager(this);
        attendanceManager = new AttendanceManager(this);

        studentName = findViewById(R.id.studentName);
        studentId = findViewById(R.id.studentId);
        studentCount = findViewById(R.id.studentCount);
        riskCount = findViewById(R.id.riskCount);
        emptyText = findViewById(R.id.emptyText);
        studentsContainer = findViewById(R.id.studentsContainer);

        Button addButton = findViewById(R.id.addButton);
        Button removeButton = findViewById(R.id.removeButton);

        addButton.setOnClickListener(v -> addStudent());
        removeButton.setOnClickListener(v -> removeStudent());
        Button attendanceButton = findViewById(R.id.attendanceButton);

        attendanceButton.setOnClickListener(v -> {
            Intent intent = new Intent(
                    MainActivity.this,
                    AttendanceActivity.class
            );
            startActivity(intent);
        });

        Button listButton = findViewById(R.id.listButton);
        listButton.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, StudentListActivity.class)));

        askNotificationPermission();
    }

    // android 13+ needs the user to allow notifications
    private void askNotificationPermission() {
        if (Build.VERSION.SDK_INT >= 33
                && ContextCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS)
                != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.POST_NOTIFICATIONS}, 1);
        }
    }

    // refresh when coming back from attendance screen
    @Override
    protected void onResume() {
        super.onResume();
        updateStudentsList();
    }

    private void addStudent() {

        String name = studentName.getText().toString().trim();
        String id = studentId.getText().toString().trim();

        if (name.isEmpty() || id.isEmpty()) {
            Toast.makeText(this,
                    "Please fill all fields",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        if (manager.addStudent(id, name)) {

            Toast.makeText(this,
                    "Student added successfully",
                    Toast.LENGTH_SHORT).show();

            studentName.setText("");
            studentId.setText("");

            updateStudentsList();

        } else {

            Toast.makeText(this,
                    "Student ID already exists",
                    Toast.LENGTH_SHORT).show();
        }
    }

    private void removeStudent() {

        String id = studentId.getText().toString().trim();

        if (id.isEmpty()) {
            Toast.makeText(this,
                    "Enter Student ID to remove",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        confirmDelete(id);
    }

    private void confirmDelete(String id) {

        AlertDialog removeDialog = new AlertDialog.Builder(this, R.style.BrutDialog)
                .setTitle("Remove student " + id + "?")
                .setMessage("Their attendance will be deleted too.")
                .setNegativeButton("Keep", null)
                .setPositiveButton("Remove", (dialog, which) -> {

                    if (manager.removeStudent(id)) {

                        Toast.makeText(this,
                                "Student removed successfully",
                                Toast.LENGTH_SHORT).show();

                        studentId.setText("");
                        studentName.setText("");

                        updateStudentsList();

                    } else {

                        Toast.makeText(this,
                                "Student not found",
                                Toast.LENGTH_SHORT).show();
                    }

                }).create();

        removeDialog.show();
        // outlined block + red Remove button, same style as the app
        removeDialog.getWindow().setBackgroundDrawableResource(R.drawable.card_white);
        removeDialog.getButton(AlertDialog.BUTTON_POSITIVE).setTextColor(getColor(R.color.red_ink));
        removeDialog.getButton(AlertDialog.BUTTON_NEGATIVE).setTextColor(getColor(R.color.ink));
    }

    private void updateStudentsList() {

        studentsContainer.removeAllViews();

        ArrayList<Student> students = manager.getStudents();
        int atRisk = 0;

        for (Student student : students) {

            int absences = attendanceManager.getAbsenceCount(student.getId());

            View row = getLayoutInflater().inflate(R.layout.item_student, studentsContainer, false);
            StudentRow.bind(row, student, absences);

            if (absences > AttendanceManager.ABSENCE_LIMIT) {
                atRisk++;
            }

            row.setOnClickListener(v -> confirmDelete(student.getId()));

            studentsContainer.addView(row);
        }

        studentCount.setText(String.valueOf(students.size()));
        riskCount.setText(String.valueOf(atRisk));
        emptyText.setVisibility(students.isEmpty() ? View.VISIBLE : View.GONE);
    }
}

package com.example.attendanceapp;

import android.os.Bundle;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

// feature 1: see list of students
public class StudentListActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_student_list);

        StudentManager studentManager = new StudentManager(this);
        AttendanceManager attendanceManager = new AttendanceManager(this);

        LinearLayout listContainer = findViewById(R.id.listContainer);
        TextView countText = findViewById(R.id.countText);
        TextView emptyText = findViewById(R.id.emptyText);

        ArrayList<Student> students = studentManager.getStudents();

        for (Student student : students) {
            int absences = attendanceManager.getAbsenceCount(student.getId());

            View row = getLayoutInflater().inflate(R.layout.item_student, listContainer, false);
            StudentRow.bind(row, student, absences);

            listContainer.addView(row);
        }

        countText.setText(students.size() + " STUDENTS REGISTERED");
        emptyText.setVisibility(students.isEmpty() ? View.VISIBLE : View.GONE);
    }
}

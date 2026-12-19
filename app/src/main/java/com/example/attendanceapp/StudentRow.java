package com.example.attendanceapp;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

// fills one item_student row (used by main screen + student list)
public class StudentRow {

    public static void bind(View row, Student student, int absences) {
        ((TextView) row.findViewById(R.id.name)).setText(student.getName());
        ((TextView) row.findViewById(R.id.id)).setText("ID " + student.getId());

        LinearLayout badge = row.findViewById(R.id.badge);
        TextView count = row.findViewById(R.id.absences);
        ImageView skull = row.findViewById(R.id.skull);

        count.setText(String.valueOf(absences));

        // over 3 absences = danger zone: red tilted badge + skull
        if (absences > AttendanceManager.ABSENCE_LIMIT) {
            badge.setBackgroundResource(R.drawable.badge_red);
            badge.setRotation(-6);
            skull.setVisibility(View.VISIBLE);
        }
    }
}

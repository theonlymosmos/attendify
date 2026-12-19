# Product

<!-- impeccable:product-schema 1 -->

## Platform

android

## Users
An instructor or TA, on their own phone, in a lecture hall. They take attendance quickly at the start or end of class, often standing, with students waiting.

## Product Purpose
Attendify is a student attendance app built for a Wireless & Mobile Networks course project at Cairo University (IT department). It covers 4 required features: see the list of students, add and remove students, take attendance, and notify students with more than 3 absences. Success means marking a whole class in seconds and spotting at-risk students right away.

## Operating Context
- Used once or twice per lecture, one class at a time.
- Demoed to a TA at the project discussion, on an emulator or a phone.
- Built by a team of students. Each member must be able to explain their part.

## Capabilities and Constraints
- Java + XML Views only (Android Studio), at the level of Labs 1–3: layouts, findViewById, explicit and implicit Intents, action bar, app chooser. No new libraries or advanced techniques.
- Data lives in SQLite (`students`, `attendance` tables). A student's absence count is the number of days marked absent.
- Absence limit: more than 3 triggers a notification (a real Android notification, from the teammate's NotificationHelper).
- Student IDs are numeric text (for example `20235042`).

## Brand Commitments
- App name: "Attendify", subtitle "Smart Attendance System" (chosen by the team).
- Made for Cairo University. No official university logo or crest is in the repo; don't fabricate one.

## Evidence on Hand
No real student data in the repo. Demo data is typed in during testing.

## Product Principles
- Speed in class beats decoration: the main tasks are one tap away.
- At-risk students (more than 3 absences) must stand out without hunting.
- Every screen stays explainable by a student at lab level.

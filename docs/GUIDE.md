# Attendify: discussion guide

A quick map from every screen to the code behind it. Open the project in Android Studio and follow along. Paths are under `app/src/main/`; line numbers match the code on `main`.

## Who did what

| Part | Owner | Main files |
|---|---|---|
| 1. See the list of students | Mousa Mohamed Mousa | `StudentListActivity.java`, `activity_student_list.xml` |
| 2. Add / remove students | _(teammate, role 2)_ | `StudentManager.java`, `MainActivity.java` (add/remove), `DatabaseHelper.java` |
| 3. Take attendance | Mohamed Raafat (and the integration) | `AttendanceActivity.java`, `AttendanceManager.java` |
| 4. Notify students with more than 3 absences | _(teammate, role 4)_ | `NotificationHelper.java`, `NoteItem.java` |
| Integration of 4, date picker, GUI, logo, testing | Mousa Mohamed Mousa | see below |

## 1. Main screen

<img src="screens/main.png" width="230" align="right">

- **Layout:** `res/layout/activity_main.xml`, with a `ScrollView` holding a vertical `LinearLayout` (Lab 2).
- **Stats:** `MainActivity.updateStudentsList()` (`MainActivity.java:166`) counts the students and how many have more than 3 absences.
- **Buttons → screens:** explicit Intents (Lab 1).
  - `MainActivity.java:56` opens `AttendanceActivity`
  - `MainActivity.java:65` opens `StudentListActivity`
- **Notification permission** (Android 13+): `askNotificationPermission()`, `MainActivity.java:71`.

<br clear="right">

## Feature 1: Student list

<img src="screens/student_list.png" width="230" align="right">

- `StudentListActivity.java:16` loads every student with `StudentManager.getStudents()` and their absences with `AttendanceManager.getAbsenceCount()`.
- Each row is inflated from `res/layout/item_student.xml` and filled by `StudentRow.bind()` (`StudentRow.java:11`).
- More than 3 absences → red tilted badge + skull (`StudentRow.java`, the `if` with `ABSENCE_LIMIT`).

<br clear="right">

## Feature 2: Add / remove

<img src="screens/main_form.png" width="230" align="right">

- **Add:** `MainActivity.addStudent()` (`MainActivity.java:86`) reads the two `EditText`s and calls `StudentManager.addStudent()` (`StudentManager.java:18`).
  - Empty fields → Toast.
  - Duplicate ID → `CONFLICT_IGNORE` makes the insert fail → Toast "Student ID already exists".
- **Remove:** type the ID and press REMOVE, or tap a student row.
  - `confirmDelete()` (`MainActivity.java:131`) shows a confirm dialog.
  - `StudentManager.removeStudent()` (`StudentManager.java:43`) deletes the student.
  - Their attendance is deleted too: `ON DELETE CASCADE` (`DatabaseHelper.java:31`).

<br clear="right">

<img src="screens/remove_dialog.png" width="230">

## Feature 3: Take attendance

<img src="screens/attendance.png" width="230" align="right">

- `AttendanceActivity.loadStudents()` (`AttendanceActivity.java:74`) fills a `ListView` in multiple-choice mode. Ticked means present.
- **Tap the date** → `DatePickerDialog` (`AttendanceActivity.java:64`), so attendance can be taken for any day.
- **Save** → `saveAttendance()` (`AttendanceActivity.java:121`) stores one row per student per day.
  - `AttendanceManager.saveAttendance()` uses `CONFLICT_REPLACE` (`AttendanceManager.java:35`).
  - So saving the same day twice updates the record; it never counts twice.

<br clear="right">

## Feature 4: Notifications (more than 3 absences)

<img src="screens/notifications.png" width="230" align="right">

- After every save, `notifyAbsentStudents()` (`AttendanceActivity.java:170`) runs.
- For each student, `AttendanceManager.getAbsenceCount()` (`AttendanceManager.java:58`) counts their absent days.
- If the count is more than `ABSENCE_LIMIT = 3` (`AttendanceManager.java:11`), `NotificationHelper.show()` sends a real Android notification.
  - The notification is created in `NotificationHelper.java:33`; the channel in `createChannel()`.
  - The permission is declared in `AndroidManifest.xml:6`.

<br clear="right">

## Data (SQLite)

`DatabaseHelper.java` creates two tables:

```
students   (id TEXT PRIMARY KEY, name TEXT)
attendance (student_id, date, status 1/0, PRIMARY KEY(student_id, date))  -- deleted with its student
```

Absences = `SELECT COUNT(*) FROM attendance WHERE student_id = ? AND status = 0`.

## Lab mapping

| Lab | Used for |
|---|---|
| Lab 1: activities, `EditText`, `Button`, `findViewById`, explicit `Intent` | every screen, and the main screen's buttons |
| Lab 2: XML layouts (`LinearLayout`), `strings.xml` resources | all layouts; all text lives in `res/values/strings.xml` |
| Extra (not in the labs) | SQLite, `ListView`, `DatePickerDialog`, notifications |

## GUI and identity

- **Style:** "bold blocks" (neo-brutalist). Thick black outlines, hard shadows, loud flat colors. Chosen to feel Gen Z and stand out from the usual blue student-project look.
- **Logo:** the team's own mark, a lime calendar-check with the slogan *Show Up. Move Forward.* The wordmark is `res/drawable-nodpi/logo_wordmark.png`; the app icon is in `res/mipmap-*`.
- **Colors** (`res/values/colors.xml`), one job each:
  - lime = main action and "present"
  - yellow = secondary actions and tags
  - blue = total students
  - pink = danger zone
  - red = over the limit
- **Font:** Archivo Black (`res/font/archivo_black.ttf`) for titles and buttons, Roboto for body text, monospace for student IDs.
- **How the blocks are made:** XML only (`res/drawable`). Each block is a `layer-list`: a black rectangle shifted down-right (the shadow), with the colored rectangle with a 3dp black stroke on top. Buttons use a `selector`: when pressed, the block slides onto its shadow (`btn_lime.xml`, `brut_lime_pressed.xml`).
- **Danger zone (playful warning):** a red tilted badge with a skull (`badge_red.xml`, `ic_skull.xml`), and "Danger zone" notifications.
- Full design system: [`DESIGN.md`](../DESIGN.md).

## Run the demo

1. Android Studio → **File → Open** → this folder → **Run ▶**.
2. Allow notifications.
3. Add a few students.
4. Take attendance on 4 different days (tap the date) without ticking one student.
5. That student gets a "Danger zone" notification.

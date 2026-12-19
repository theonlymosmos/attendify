<p align="center">
  <img src="docs/logo.png" width="420" alt="Attendify">
</p>

<p align="center"><b>Take attendance in seconds. Catch students before they disappear.</b><br>
Android app · Wireless &amp; Mobile Networks course · Cairo University</p>

<p align="center">
  <img src="docs/screens/main.png" width="260" alt="Main screen">
  &nbsp;
  <img src="docs/screens/student_list.png" width="260" alt="Student list">
</p>


**[Download the APK](https://github.com/theonlymosmos/attendify/releases/latest/download/Attendify.apk)** · **Docs:** [Code guide](docs/GUIDE.md) · [Design system](DESIGN.md)

## Features

| # | Feature | Where |
|---|---------|-------|
| 1 | See the list of students, with each one's absence count | `StudentListActivity` |
| 2 | Add / remove students (asks before deleting) | `MainActivity` + `StudentManager` |
| 3 | Take attendance for any day (tap the date to change it) | `AttendanceActivity` + `AttendanceManager` |
| 4 | Notification for any student with **more than 3 absences** | `NotificationHelper` (called after saving attendance) |

## How it works

```
MainActivity ──Intent──▶ AttendanceActivity ──save──▶ SQLite ──>3 absences?──▶ notification
     │
     └──Intent──▶ StudentListActivity
```

- **Storage:** SQLite (`DatabaseHelper`), two tables: `students(id, name)` and `attendance(student_id, date, status)`. Deleting a student deletes their attendance too.
- **Absences** = number of days marked absent (`AttendanceManager.getAbsenceCount`). Over `ABSENCE_LIMIT = 3` means danger zone.
- **Notification:** real Android notification (channel + `POST_NOTIFICATIONS` permission on Android 13+).
- Built only with lab material: XML layouts, `findViewById`, explicit Intents, `ListView`, Toasts, dialogs.

## Run it

1. Android Studio → **File → Open** → this folder, then wait for Gradle sync.
2. Press **Run ▶** on an emulator or your phone (USB debugging on).
3. Allow notifications when asked.

## Look

Neo-brutalist "bold blocks": thick black outlines, hard shadows, loud colors, and buttons that drop when you press them. Students over 3 absences get a tilted red skull badge. Font: Archivo Black (OFL).

| Ink | Paper | Blue | Pink | Lime | Yellow | Red |
|---|---|---|---|---|---|---|
| `#111111` | `#F5F0E6` | `#4D7CFF` | `#FF5C8A` | `#B6FF3B` | `#FFE14D` | `#FF3B30` |

All styling is in `res/drawable` (XML shapes) and `res/values` (colors, theme, strings).

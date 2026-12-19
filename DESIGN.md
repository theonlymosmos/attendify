---
name: Attendify
description: Sticker-bold attendance roll call for an instructor's phone in a bright lecture hall.
colors:
  ink: "#111111"
  ink-soft: "#4A4A4A"
  paper: "#F5F0E6"
  white: "#FFFFFF"
  lime: "#B6FF3B"
  yellow: "#FFE14D"
  blue: "#4D7CFF"
  pink: "#FF5C8A"
  red: "#FF3B30"
  red-ink: "#C8102E"
typography:
  display:
    fontFamily: "Archivo Black (res/font/archivo_black.ttf)"
    fontSize: "40sp"
    fontWeight: 900
    lineHeight: 0.85
  stat:
    fontFamily: "Archivo Black"
    fontSize: "44sp"
    fontWeight: 900
  headline:
    fontFamily: "Archivo Black"
    fontSize: "22sp"
    fontWeight: 900
  title:
    fontFamily: "Archivo Black"
    fontSize: "15sp"
    fontWeight: 900
  button:
    fontFamily: "Archivo Black"
    fontSize: "16sp"
    fontWeight: 900
  label:
    fontFamily: "Archivo Black"
    fontSize: "12sp"
    fontWeight: 900
  body:
    fontFamily: "Roboto (system sans-serif)"
    fontSize: "15sp"
    fontWeight: 400
  helper:
    fontFamily: "Roboto (system sans-serif)"
    fontSize: "13sp"
    fontWeight: 400
  mono-id:
    fontFamily: "monospace"
    fontSize: "13sp"
    fontWeight: 400
rounded:
  block: "6dp"
spacing:
  row-gap: "10dp"
  stack-gap: "12dp"
  block-gap: "16dp"
  screen: "20dp"
  danger-gap: "24dp"
  section: "32dp"
components:
  button-primary:
    backgroundColor: "{colors.lime}"
    textColor: "{colors.ink}"
    typography: "{typography.button}"
    rounded: "{rounded.block}"
    height: "64dp"
  button-secondary:
    backgroundColor: "{colors.white}"
    textColor: "{colors.ink}"
    typography: "{typography.button}"
    rounded: "{rounded.block}"
    height: "64dp"
  button-add:
    backgroundColor: "{colors.yellow}"
    textColor: "{colors.ink}"
    typography: "{typography.button}"
    rounded: "{rounded.block}"
    height: "64dp"
  button-remove:
    backgroundColor: "{colors.white}"
    textColor: "{colors.red-ink}"
    typography: "{typography.button}"
    rounded: "{rounded.block}"
    height: "64dp"
  stat-card-total:
    backgroundColor: "{colors.blue}"
    textColor: "{colors.ink}"
    typography: "{typography.stat}"
    rounded: "{rounded.block}"
    padding: "12dp 18dp 17dp 14dp"
  stat-card-danger:
    backgroundColor: "{colors.pink}"
    textColor: "{colors.ink}"
    typography: "{typography.stat}"
    rounded: "{rounded.block}"
    padding: "12dp 18dp 17dp 14dp"
  student-row:
    backgroundColor: "{colors.white}"
    textColor: "{colors.ink}"
    typography: "{typography.title}"
    rounded: "{rounded.block}"
    padding: "12dp 18dp 16dp 16dp"
    height: "72dp"
  absence-badge:
    backgroundColor: "{colors.white}"
    textColor: "{colors.ink}"
    rounded: "{rounded.block}"
    padding: "4dp 10dp"
  absence-badge-danger:
    backgroundColor: "{colors.red}"
    textColor: "{colors.ink}"
    rounded: "{rounded.block}"
    padding: "4dp 10dp"
  tag:
    backgroundColor: "{colors.yellow}"
    textColor: "{colors.ink}"
    typography: "{typography.label}"
    rounded: "{rounded.block}"
    padding: "6dp 15dp 9dp 12dp"
  input:
    backgroundColor: "{colors.white}"
    textColor: "{colors.ink}"
    typography: "{typography.body}"
    rounded: "{rounded.block}"
    padding: "0 14dp"
    height: "56dp"
  check-box:
    backgroundColor: "{colors.white}"
    rounded: "{rounded.block}"
    size: "32dp"
  check-box-on:
    backgroundColor: "{colors.lime}"
    rounded: "{rounded.block}"
    size: "32dp"
---

# Design System: Attendify

## Overview
**Creative North Star: "The Sticker-Bold Roll Call"**

Attendify looks like a sheet of loud stickers stuck onto off-white paper. Every important thing is a flat color block with a thick black outline and a hard black shadow, so it reads instantly across a bright lecture hall with a phone held at arm's length. It deliberately rejects the soft blue Material dashboard that most student projects ship: no gradients, no blurred shadows, no pastel cards.

The look is built entirely from XML shape drawables (`layer-list` + `selector`), so every piece can be explained at lab level: one rectangle for the shadow, one rectangle on top for the face. Light theme only, on purpose.

**Key Characteristics:**
- Off-white paper ground, ink outlines (3dp), hard offset shadows with no blur.
- Five loud block colors, each with one job.
- Archivo Black uppercase for anything you need to see at a glance; Roboto for sentences.
- Buttons physically "drop" onto their shadow when pressed.
- Danger is shown with red, a skull, and a tilt, never with color alone.

## Colors
A loud, flat palette on warm paper: every color is a block, and every block has an ink outline.

### Primary
- **Ink** (#111111): all text, all outlines, all shadows, list dividers, the skull and tick icons.
- **Lime** (#B6FF3B): the main action (TAKE ATTENDANCE, SAVE ATTENDANCE) and the ticked "present" box. Lime means "go / yes".

### Secondary
- **Yellow** (#FFE14D): secondary actions (ADD, the date picker) and sticker tags.
- **Blue** (#4D7CFF): the total-students stat card only.
- **Pink** (#FF5C8A): the danger-zone stat card only.

### Alarm
- **Red** (#FF3B30): the absence badge of a student over the limit (more than 3). Nothing else.
- **Red Ink** (#C8102E): text color for destructive actions (REMOVE button, remove-dialog accent).

### Neutral
- **Paper** (#F5F0E6): window and status-bar background on every screen, and the launcher icon background.
- **White** (#FFFFFF): cards, student rows, inputs, the neutral STUDENT LIST button, plain badges, dialogs.
- **Ink Soft** (#4A4A4A): helper text, input hints, and student IDs.

### Named Rules
**The One Job Rule.** Each block color has one meaning: lime = go/present, yellow = secondary action or tag, blue = class total, pink = danger count, red = this student is over the limit. A new screen reuses a color only for the same meaning.

**The Ink Everything Rule.** Text on every block is ink (#111111); white text never appears on a color block.

## Typography
**Display Font:** Archivo Black (bundled in `res/font/archivo_black.ttf`), a single heavy weight that looks like sticker lettering.
**Body Font:** the system sans (Roboto) for sentences, hints, and helper text.
**ID Font:** system monospace, only for student IDs so the digits line up.

### Hierarchy
- **Display** (Archivo Black, 40sp, line spacing x0.85): stacked two-line screen titles ("TAKE / ATTENDANCE", "STUDENT / LIST").
- **Stat** (Archivo Black, 44sp): the big numbers in the stat cards.
- **Headline** (Archivo Black, 22sp): section headings on the main screen (STUDENTS, ADD / REMOVE). The date button uses 20sp.
- **Button** (Archivo Black, 16sp, all caps): every slab button.
- **Title** (Archivo Black, 15sp, all caps): student names in rows and in the attendance checklist. Badge counts use 18sp.
- **Label** (Archivo Black, 12sp, uppercase): stat captions and sticker tags.
- **Body** (Roboto, 15sp, ink): empty-state messages. Inputs use 16sp.
- **Helper** (Roboto, 13sp, ink soft): one-line instructions under a control.
- **Mono ID** (monospace, 13sp, ink soft): "ID 20230011".

**The Shout And Talk Rule.** Archivo Black shouts names, numbers, and actions; Roboto talks in full sentences. Never set a sentence in Archivo Black.

## Layout
- Single vertical column, 20dp padding on every screen. Main and student-list screens scroll; the attendance screen pins the SAVE button at the bottom and lets the checklist take the remaining height.
- Vertical rhythm: 16dp between major blocks, 12dp between stacked buttons, 10dp between student rows, 32dp before a new section heading.
- Stat cards sit side by side at equal width with 16dp between them.
- Touch targets are big for standing use: buttons 64dp tall, inputs 56dp, student rows and checklist rows at least 72dp.
- **The Keep Your Distance Rule.** The destructive REMOVE button sits 24dp away from ADD, wider than any other gap, so a rushed thumb doesn't hit it.

## Elevation & Depth
Flat color with hard, solid ink shadows. No blur, no Material elevation (`stateListAnimator` is null on buttons).

**Shadow Vocabulary** (a second ink rectangle offset right and down, drawn in the `layer-list`):
- **5dp:** large blocks: slab buttons and stat cards.
- **4dp:** white cards: student rows, empty-state card, attendance list, dialog.
- **3dp:** small stickers: the yellow tag and the red danger badge.
- **None:** inputs, the plain absence badge, check boxes.

**The Drop Rule.** A pressed button moves its face down-right by the shadow offset (5dp) and the shadow disappears, so the slab looks pushed into the page. Every new button gets a `_pressed` drawable and a `selector`.

**The Bigger Block, Bigger Shadow Rule.** Shadow offset follows size: 5dp, 4dp, 3dp, as above. Don't invent other offsets.

## Shapes
- One corner radius everywhere: 6dp. Slightly softened, still blocky.
- One outline width everywhere: 3dp ink stroke. List dividers inside a card are 2dp ink.
- Tilt is a signal: the yellow tag on the main screen is rotated -2 degrees, and a danger badge is rotated -6 degrees. Normal content is never tilted.

## Components
### Slab Buttons
Chunky, loud, and pushable. 64dp tall, full width (or half width in the ADD/REMOVE pair), Archivo Black 16sp all caps in ink, 6dp corners, 3dp outline, 5dp hard shadow (`BrutButton` style plus a `btn_*` selector).
- **Primary (lime):** the one main action on a screen.
- **Secondary (white):** navigation (STUDENT LIST).
- **Add / date (yellow):** secondary actions.
- **Remove (white face, red-ink text):** destructive.
- **Pressed:** the face drops onto its shadow (The Drop Rule).

### Stat Cards
Big number on a color block: blue for total students, pink for the danger-zone count with a skull icon next to the caption. 44sp number over a 12sp label, 5dp shadow.

### Student Row (signature component)
White card, 4dp shadow, min 72dp. Name in Archivo Black caps, ID in monospace ink soft, absence badge on the right. Filled by `StudentRow.bind()`, shared by the main screen and the student list.

### Absence Badge (signature component)
- **Normal:** white box, 3dp outline, no shadow, count in Archivo Black 18sp.
- **Danger (more than 3 absences):** red block, 3dp shadow, skull icon before the count, tilted -6 degrees. Three signals at once (color, icon, tilt), so it is clear even without color vision.

### Sticker Tag
Small yellow block, 3dp shadow, Archivo Black 12sp. Holds real information: the university affiliation under the logo (tilted -2 degrees) or the class count on the student list.

### Attendance Checklist
Rows inside one white card with 2dp ink dividers. Each row is a name plus a 32dp check box: empty white box = absent, lime box with an ink tick = present.

### Inputs
White box, 3dp ink outline, 6dp corners, 56dp tall, 14dp side padding, ink text, ink-soft hint. No underline, no floating label.

### Dialog
Remove-student dialog uses `BrutDialog`: white card background with 4dp shadow, ink text, red-ink accent buttons.

### Logo and Icon
The Attendify wordmark (`drawable-nodpi/logo_wordmark.png`) and the calendar-check launcher mark were supplied by the team. The launcher is an adaptive icon: paper background plus that mark. Use them as supplied; don't redraw them.

## Do's and Don'ts
### Do:
- **Do** build every new block as a `layer-list`: ink shadow rectangle, then a colored face with a 3dp ink stroke and 6dp corners.
- **Do** give every new button a pressed drawable where the face drops 5dp onto its shadow.
- **Do** keep text on color blocks in ink (#111111).
- **Do** use lime (#B6FF3B) for the single main action on a screen.
- **Do** show at-risk students with red + skull + tilt together.
- **Do** keep buttons 64dp and rows at least 72dp tall.
- **Do** keep REMOVE 24dp away from ADD.

### Don't:
- **Don't** use blurred shadows, Material elevation, or gradients.
- **Don't** add a dark theme; the app is light only for bright lecture halls.
- **Don't** use blue or pink for anything except their stat cards, or red for anything except an over-limit badge.
- **Don't** use white text on a color block.
- **Don't** set sentences, hints, or helper text in Archivo Black.
- **Don't** tilt anything that isn't a sticker tag or a danger badge.
- **Don't** put a sticker tag above a heading as a decorative label; a tag must carry real information.
- **Don't** fabricate a Cairo University logo or crest.

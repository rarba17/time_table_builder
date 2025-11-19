A Swing-based Java application to manage classrooms, courses, instructors, and automate the creation of a weekly timetable with manual and auto-scheduling support.

Features

CRUD UIs for => :

-> Classrooms (capacity, AV, computers, lab)
-> Courses (code, name, total students, lectures, labs)
-> Instructors (ID, name, department)
-> Course Components (breakdown of lecture/lab hours with assigned instructor)

Manual Scheduling =>

-> Assign sessions (course component + room + day + slot) with real-time conflict detection:
-> No double-booked rooms
-> No instructor teaching two sessions at the same time
-> No same course overlapping

Auto-Scheduling Wizard =>

-> Generates a full timetable suggestion using a greedy algorithm
-> Enforces a one-day gap policy for lectures of the same course
-> Navigate suggestions with Next/Prev
-> Apply a suggestion to the master schedule

Persistence =>

-> Import/export CSV for classrooms, courses, instructors, and saved timetables
-> Save/load auto-generated or manually built timetables

Compilation & Execution

1. Navigate to the project root:
    cd TimeTableApp
    
2. Compile all Java source files into an out/ directory:
    mkdir -p out
    javac -d out src/model/*.java src/service/*.java src/ui/*.java

3. Run the application:
    java -cp out ui.MainDashboard
    
The main dashboard will appear, giving access to classroom, course, instructor management as well as manual and auto scheduling.

Usage =>

->  Manage Data: Use the top‑level dashboards to add/edit/delete classrooms, courses, instructors, and course components.

-> Build Timetable Manually: Open the Timetable Builder, click Assign Session to place sessions, then Save or Load.

-> Auto‑Generate Timetable: Open the Auto‑Scheduling Wizard, click Generate, browse suggestions, and Apply your chosen plan.

Extending =>

-> Add CSV import/export for course components

-> Enhance the auto-scheduler with heuristic or backtracking

-> Implement additional institution-specific policies or preferences




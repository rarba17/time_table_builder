package service;

import model.CourseComponent;
import model.Classroom;
import model.Course;
import model.Instructor;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class DataManager {
    // Singleton instance
    private static DataManager instance = new DataManager();

    // In‑memory storage
    private List<Classroom> classrooms = new ArrayList<>();
    private List<Course>    courses    = new ArrayList<>();
    private List<Instructor> instructors = new ArrayList<>();
        // === Course‑Component mappings (lectures & labs) ===
    private List<CourseComponent> courseComponents = new ArrayList<>();

    /** Return all lecture/lab component definitions */
    public List<CourseComponent> getCourseComponents() {
        return courseComponents;
    }

    /** Add a new lecture/lab component */
    public void addCourseComponent(CourseComponent cc) {
        courseComponents.add(cc);
    }


    // Private constructor
    private DataManager() { }

    /** Returns the singleton DataManager */
    public static DataManager getInstance() {
        return instance;
    }

    // === Classroom CRUD ===
    public List<Classroom> getClassrooms() {
        return classrooms;
    }
    public void addClassroom(Classroom c) {
        classrooms.add(c);
    }
    public void removeClassroom(Classroom c) {
        classrooms.remove(c);
    }

    public void loadClassrooms(File csv) throws IOException {
        classrooms.clear();
        try (BufferedReader r = new BufferedReader(new FileReader(csv))) {
            String line;
            while ((line = r.readLine()) != null) {
                String[] f = line.split(",");
                classrooms.add(new Classroom(
                    f[0],
                    Integer.parseInt(f[1]),
                    f[2].equalsIgnoreCase("yes"),
                    f[3].equalsIgnoreCase("yes"),
                    f[4].equalsIgnoreCase("yes")
                ));
            }
        }
    }

    public void saveClassrooms(File csv) throws IOException {
        try (PrintWriter w = new PrintWriter(csv)) {
            for (Classroom c : classrooms) {
                w.printf("%s,%d,%s,%s,%s%n",
                    c.getId(),
                    c.getCapacity(),
                    c.hasAV()      ? "yes" : "no",
                    c.hasComputers()? "yes" : "no",
                    c.isLab()      ? "yes" : "no"
                );
            }
        }
    }

    // === Course CRUD ===
    public List<Course> getCourses() {
        return courses;
    }
    public void addCourse(Course c) {
        courses.add(c);
    }
    public void removeCourse(Course c) {
        courses.remove(c);
    }
    public void loadCourses(File csv) throws IOException {
        courses.clear();
        try (BufferedReader r = new BufferedReader(new FileReader(csv))) {
            String line;
            while ((line = r.readLine()) != null) {
                String[] f = line.split(",");
                courses.add(new Course(
                    f[0],
                    f[1],
                    Integer.parseInt(f[2]),
                    Integer.parseInt(f[3]),
                    Integer.parseInt(f[4])
                ));
            }
        }
    }
    public void saveCourses(File csv) throws IOException {
        try (PrintWriter w = new PrintWriter(csv)) {
            for (Course c : courses) {
                w.printf("%s,%s,%d,%d,%d%n",
                    c.getCode(),
                    c.getName(),
                    c.getTotStudents(),
                    c.getLectures(),
                    c.getLabs()
                );
            }
        }
    }

    // === Instructor CRUD ===
    public List<Instructor> getInstructors() {
        return instructors;
    }
    public void addInstructor(Instructor i) {
        instructors.add(i);
    }
    public void removeInstructor(Instructor i) {
        instructors.remove(i);
    }
    public void loadInstructors(File csv) throws IOException {
        instructors.clear();
        try (BufferedReader r = new BufferedReader(new FileReader(csv))) {
            String line;
            while ((line = r.readLine()) != null) {
                String[] f = line.split(",");
                instructors.add(new Instructor(
                    f[0], f[1], f[2]
                ));
            }
        }
    }
    public void saveInstructors(File csv) throws IOException {
        try (PrintWriter w = new PrintWriter(csv)) {
            for (Instructor i : instructors) {
                w.printf("%s,%s,%s%n",
                    i.getId(),
                    i.getName(),
                    i.getDepartment()
                );
            }
        }
    }
}


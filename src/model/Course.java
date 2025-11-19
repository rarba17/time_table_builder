package model;

public class Course {
    private String code;
    private String name;
    private int totStudents;
    private int lectures;
    private int labs;

    public Course(String code, String name, int totStudents, int lectures, int labs) {
        this.code = code;
        this.name = name;
        this.totStudents = totStudents;
        this.lectures = lectures;
        this.labs = labs;
    }

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getTotStudents() { return totStudents; }
    public void setTotStudents(int totStudents) { this.totStudents = totStudents; }

    public int getLectures() { return lectures; }
    public void setLectures(int lectures) { this.lectures = lectures; }

    public int getLabs() { return labs; }
    public void setLabs(int labs) { this.labs = labs; }
}


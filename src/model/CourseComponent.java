package model;
public class CourseComponent {
    private String courseCode;
    private String type;       // "Lecture" or "Lab"
    private int hours;         // sessions required
    private String instructorId;
    public CourseComponent(String courseCode, String type, int hours, String instructorId) {
        this.courseCode=courseCode; this.type=type; this.hours=hours; this.instructorId=instructorId;
    }
    public String getCourseCode(){return courseCode;}    public void setCourseCode(String c){courseCode=c;}
    public String getType(){return type;}                public void setType(String t){type=t;}
    public int getHours(){return hours;}                 public void setHours(int h){hours=h;}
    public String getInstructorId(){return instructorId;}public void setInstructorId(String i){instructorId=i;}
}

package model;
public class Session {
    private String courseCode, componentType, instructorId, classroomId, day;
    private int slot;
    public Session(String courseCode,String componentType,String instructorId,String classroomId,String day,int slot){
        this.courseCode=courseCode;this.componentType=componentType;this.instructorId=instructorId;
        this.classroomId=classroomId;this.day=day;this.slot=slot;
    }
    public String getCourseCode(){return courseCode;} public String getComponentType(){return componentType;}
    public String getInstructorId(){return instructorId;} public String getClassroomId(){return classroomId;}
    public String getDay(){return day;} public int getSlot(){return slot;}
}


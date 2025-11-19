package service;
import model.Session; import model.CourseComponent;
import java.util.*; import java.io.*;
public class TimetableManager {
    private static TimetableManager instance=new TimetableManager();
    public static TimetableManager getInstance(){return instance;}
    private List<Session> sessions=new ArrayList<>();
    private List<List<Session>> suggestions=new ArrayList<>(); int suggestionIndex=-1;
    public List<Session> getSessions(){return sessions;}
    public boolean addSession(Session s){ if(hasConflict(s)) return false; sessions.add(s); return true; }
    private boolean hasConflict(Session s){
        for(Session x: sessions){
            if(x.getDay().equals(s.getDay()) && x.getSlot()==s.getSlot()){
                if(x.getClassroomId().equals(s.getClassroomId())) return true;
                if(x.getInstructorId().equals(s.getInstructorId())) return true;
                if(x.getCourseCode().equals(s.getCourseCode())) return true;
            }
        } return false;
    }
    public void clear(){sessions.clear();}
    public void saveSessions(File f)throws IOException{try(PrintWriter w=new PrintWriter(f)){for(Session s:sessions)
                w.printf("%s,%s,%s,%s,%s,%d\n",s.getCourseCode(),s.getComponentType(),s.getInstructorId(),s.getClassroomId(),s.getDay(),s.getSlot());}}
    public void loadSessions(File f)throws IOException{clear();try(BufferedReader r=new BufferedReader(new FileReader(f))){String l;while((l=r.readLine())!=null){String[]t=l.split(",");
                sessions.add(new Session(t[0],t[1],t[2],t[3],t[4],Integer.parseInt(t[5])));}}}
    public void generateSuggestions(List<String> days,List<Integer> slots,List<CourseComponent> comps,List<String> roomIds){
        suggestions.clear();Map<String,String> lastDay=new HashMap<>();List<Session> plan=new ArrayList<>();int di=0;
        for(CourseComponent c:comps){for(int h=0;h<c.getHours();h++){String day=days.get(di%days.size());
                if(c.getType().equals("Lecture") && lastDay.containsKey(c.getCourseCode())) di++;
                if(c.getType().equals("Lecture")) lastDay.put(c.getCourseCode(),day);
                int slot=slots.get(h%slots.size()); String room=roomIds.get((di+h)%roomIds.size());
                plan.add(new Session(c.getCourseCode(),c.getType(),c.getInstructorId(),room,day,slot)); di++;}}
        suggestions.add(plan); suggestionIndex=0;
    }
    public List<Session> currentSuggestion(){return suggestionIndex<0?Collections.emptyList():suggestions.get(suggestionIndex);}
    public void next(){if(suggestionIndex+1<suggestions.size()) suggestionIndex++;}
    public void prev(){if(suggestionIndex-1>=0) suggestionIndex--;}
}

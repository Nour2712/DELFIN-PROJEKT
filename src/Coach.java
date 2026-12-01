import java.util.ArrayList;

public class Coach {
    private final String name;
    private final int id;
    private final String password;
    private ArrayList<CompetitiveMember> students = new ArrayList<>();

    public Coach(String name, int id, String password) {
        this.name = name;
        this.id = id;
        this.password = password;
    }
    public Coach(String name, int id, String password, ArrayList<CompetitiveMember> students) {
        this.name = name;
        this.id = id;
        this.password = password;
        this.students = students;
    }

    public ArrayList<CompetitiveMember> getStudents() {
        return students;
    }

    public boolean addStudent(CompetitiveMember member) {
        for (CompetitiveMember cm : students ){
            if (member.equals(cm)){
                return false;
            }
        }
        if (students.add(member)) {
            member.setCoachID(id);
            return true;
        }

        return false;

    }

    public boolean removeStudent(CompetitiveMember member){
        return students.remove(member);
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getPassword() {
        return password;
    }
}

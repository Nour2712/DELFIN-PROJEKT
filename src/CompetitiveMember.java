import java.time.LocalDate;
import java.util.ArrayList;

public class CompetitiveMember extends Member {

    private int coachID;
    private ArrayList<Discipline> disciplineList;

    public CompetitiveMember(String name, int id, String password, LocalDate birthdate,
                             boolean isActive, int coachID, ArrayList<Discipline> disciplineList) {
        super(name, id, password, birthdate, isActive);
        this.coachID = coachID;
        this.disciplineList = disciplineList;
    }

    public int getCoachId() {
        return coachID;
    }

    public Coach findCoach(ArrayList<Coach> coachList) {
        for (Coach coach : coachList) {
            if (coach.getId() == coachID) {
                return coach;
            }
        }
        return null;
    }

    public boolean addDiscipline(Discipline discipline) {
        return disciplineList.add(discipline);
    }

    public boolean removeDiscipline(Discipline discipline) {
        return disciplineList.remove(discipline);
    }

    public boolean hasDiscipline(Discipline discipline) {
        return disciplineList.contains(discipline);
    }

    public ArrayList<Discipline> getDisciplineList() {
        return disciplineList;
    }

    public void setCoachID (int coachID){
        this.coachID = coachID;
    }
}
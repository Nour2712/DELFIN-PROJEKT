import java.time.LocalDate;
import java.util.ArrayList;

public class CompetitiveMember extends Member {

    private int coachID;

    public CompetitiveMember(String name, int id, String password, LocalDate birthdate, boolean isActive, int coachID) {
        super(name, id, password, birthdate, isActive);
        this.coachID = coachID;
    }

    public Coach findCoach(ArrayList<Coach> coachList) {
    public int getCoachId() {
        return coachId;
    }

    public Coach getCoach(ArrayList<Coach> coachList) {
        for (Coach coach : coachList) {
            if(coach.getId() == coachID) {
                return coach;
            }
        }
        return null;
    }

    public void setCoachID(int coachID) {
        this.coachID = coachID;
    }
}

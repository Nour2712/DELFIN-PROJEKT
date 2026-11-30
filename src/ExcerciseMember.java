import java.time.LocalDate;

public class ExcerciseMember extends Member {
    public ExcerciseMember(String name, int id, String password, LocalDate birthdate, boolean isActive) {
        super(name, id, password, birthdate, isActive);
    }
}

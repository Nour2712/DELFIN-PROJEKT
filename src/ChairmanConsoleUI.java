import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;

public class ChairmanConsoleUI implements Menu {
    Delfinen delfinen;

    public ChairmanConsoleUI(Delfinen delfinen) {
        this.delfinen = delfinen;
    }

    public void run() {
        boolean running = true;
        IO.println("Velkommen Formand");

        while (running) {
            IO.println("");
            String option = IO.readln(chairmanMenu());

            switch (option) {
                case "1" -> registerMember();
                case "2" -> showMembers();
                case "0" -> running = false;
                default -> IO.println("Ugyldigt input \n");
            }
        }
    }

    private String chairmanMenu() {
        return "1: Registrer et nyt medlem \n" +
                "2: Se alle medlemmer\n" +
                "0: Afslut \n";
    }


    public Member registerMember() {
        String name = IO.readln("Indtast medlemmets navn: ");
        int newMemberId = nextMemberId();
        LocalDate birthdate = InputReader.readDate("Indtast medlemmets fødselsdato: ");
        String password = IO.readln("Indtast medlemmets kodeord: ");

        Member member;

        String memberType = IO.readln("1: Motionist \n" +
                "2: Konkurrencesvømmer \n");
        if (memberType.equals("2")) {
            ArrayList<Discipline> disciplineList = new ArrayList<>();
            ArrayList<Discipline> availableDisciplines = new ArrayList<>();
            for (Discipline discipline : Discipline.values()) {
                availableDisciplines.add(discipline);
            }
            boolean addingDisciplines = true;
            while (addingDisciplines) {
                int option = InputReader.readInt("Hvilke discipliner vil du tilføje. \n" +
                        "'1' for butterfly\n" +
                        "'2' for crawl\n" +
                        "'3' for ryg-crawl\n" +
                        "'4' for brystsvømning\n" +
                        "'0' for at færdiggøre \n" +
                        availableDisciplines + "\n");
                if (option == 0) {
                    addingDisciplines = false;
                } else {
                    if (option <= availableDisciplines.size() && option > 0) {
                        Discipline discipline = availableDisciplines.get(option - 1);
                        disciplineList.add(discipline);
                        availableDisciplines.remove(discipline);
                    }
                }
            }

            CompetitiveMember cm = new CompetitiveMember(name, newMemberId, password, birthdate, true, 0, disciplineList);
            member = cm;
            return member;
        } else {
            member = new ExcerciseMember(name, newMemberId, password, birthdate, true);
        }

        delfinen.getMemberList().add(member);
        return member;
    }

    public void showMembers() {
        for (Member member : delfinen.getMemberList()) {
            IO.println(member);
        }
    }

    private int nextMemberId() {
        int max = 0;
        for (Member m : delfinen.getMemberList()) {
            if (m.getId() > max) {
                max = m.getId();
            }
        }
        return max + 1;
    }
}

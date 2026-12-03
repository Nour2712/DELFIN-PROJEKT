import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;

public class ChairmanConsoleUI implements Menu {
    Delfinen delfinen;
    ArrayList<Member> memberList = new ArrayList<>();


    public ChairmanConsoleUI(Delfinen delfinen) {
        this.delfinen = delfinen;
    }

    public void run() {

    }

    private void chairmanMenu(){
        IO.println("Tast 1 for at oprette/registrere et nyt medlem");
        IO.println("Tast 2 for at se alle nuværende medlemmer");
        IO.println("Tast 3 for at vende tilbage til login");
    }

    private void showMenu() {
        String option = IO.readln("Indtast valgmulighed med tal: ");
        switch (option) {
            case "1" -> registerMember();
            case "2" -> showMembers();
            default -> {
                if (option.equalsIgnoreCase("1") || option.equalsIgnoreCase("2")) {
                    IO.println("Fejl i input, prøv at indtaste igen");
                }
            }
        }
    }

    public Member registerMember(){
        String name = IO.readln("Indtast medlemmets navn: ");
        int newMemberId = nextMemberId();
        LocalDate birthdate = readDate("Indtast medlemmets fødselsdato: ");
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
                int option = readInt("Hvilke discipliner vil du tilføje. \n" +
                        "'1' er den første valgmulighed. \n" +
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
        } else {
            member = new ExcerciseMember(name, newMemberId, password, birthdate, true);
        }

        memberList.add(member);
        return member;
    }

    public void showMembers(){
        for (Member member : memberList){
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

    private int readInt(String prompt) {
        while (true) {
            try {
                return Integer.parseInt(IO.readln(prompt).trim());
            } catch (NumberFormatException e) {
                IO.println("Indtast venligst et helt tal");
            }
        }
    }

    private LocalDate readDate(String prompt) {
        while (true) {
            try {
                return LocalDate.parse(IO.readln(prompt).trim());
            } catch (DateTimeParseException e) {
                IO.println("Forkert datoformat. Brug ÅÅÅÅ-MM-DD");
            }
        }
    }
}

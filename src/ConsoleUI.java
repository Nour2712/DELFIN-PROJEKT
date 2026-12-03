import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;

public class ConsoleUI {

    private Delfinen delfinen;

    public ConsoleUI(Delfinen delfinen) {
        this.delfinen = delfinen;
    }

    public void run(){
        IO.println("Hvem vil du logge ind som?");
        boolean running = true;
        while (running) {

            IO.println("Hvem vil du logge ind som");
            String option = IO.readln(loginMenu());

            Menu userConsoleUI = null;

            switch (option) {
                case "1" -> userConsoleUI = memberLogin();
                case "2" -> userConsoleUI = coachLogin();
                case "3" -> userConsoleUI = new CashierConsoleUI(delfinen);
                case "4" -> userConsoleUI = new ChairmanConsoleUI(delfinen);
                case "0" -> running = false;
                default -> IO.println("Ugyldigt valg \n");

            };

            if (userConsoleUI != null) {
                userConsoleUI.run();
            }
        }
    }

    private String loginMenu() {
        return "1: Medlem \n" +
                "2: Træner \n" +
                "3: Kasserer \n" +
                "4: Formand \n" +
                "0: Afslut \n";
    }

    private String accountMenu() {
        return "1: Login \n" +
                "2: Opret \n" +
                "0: Gå tilbage \n";
    }

    // --------------------------------------------------
    // Member login
    // --------------------------------------------------

    private Menu memberLogin() {
        boolean running = true;
        while (running) {
            String option = IO.readln(accountMenu());
            switch (option) {
                case "1" -> {
                    int memberID = readInt("Indtast medlems ID: ");
                    Member member = findMember(memberID);
                    if (member != null) {
                        String password = IO.readln("Indtast kodeord: ");
                        if (member.getPassword().equals(password)) {
                            return new MemberConsoleUI(delfinen, member.getId());
                        } else {
                            IO.println("Forkert kodeord \n");
                        }
                    } else {
                        IO.println("Medlemmet findes ikke \n");
                    }
                }
                case "2" -> {
                    Member created = createMember();
                    if (created != null) {
                        IO.println("Bruger oprettet. Dit medlems ID er: " + created.getId());
                        IO.println("Du er nu logget ind. \n");
                        return new MemberConsoleUI(delfinen, created.getId());
                    }
                }
                case "0" -> running = false;

                default -> IO.println("Ugyldigt valg \n");
            }
        }
        return null;
    }

    private Member createMember() {
        String name = IO.readln("Indtast navn: ");

        int id = nextMemberId();

        LocalDate birthdate = readDate("Indtast fødselsdato (ÅÅÅÅ-MM-DD): ");

        String password = IO.readln("Skriv et kodeord: ");

        String memberType = IO.readln("1: Motionist \n" +
                "2: Konkurrencesvømmer \n");

        Member member;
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

            CompetitiveMember cm = new CompetitiveMember(name, id, password, birthdate, true, 0, disciplineList);
            member = cm;
        } else {
            member = new ExcerciseMember(name, id, password, birthdate, true);
        }

        delfinen.addMember(member);
        return member;
    }

    private Member findMember(int id) {
        for (Member m : delfinen.getMemberList()) {
            if (m.getId() == id) return m;
        }
        return null;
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

    // --------------------------------------------------
    // Coach login
    // --------------------------------------------------

    private Menu coachLogin() {
        boolean running = true;
        while (running) {
            String option = IO.readln(accountMenu());
            switch (option) {
                case "1" -> {
                    int coachID = readInt("Indtast træner ID: ");
                    Coach coach = findCoach(coachID);
                    if (coach != null) {
                        String password = IO.readln("Indtast kodeord: ");
                        if (coach.getPassword().equals(password)) {
                            return new CoachConsoleUI(delfinen, coach.getId());
                        } else {
                            IO.println("Forkert kodeord \n");
                        }
                    } else {
                        IO.println("Træneren findes ikke \n");
                    }
                }
                case "2" -> {
                    Coach created = createCoach();
                    IO.println("Bruger oprettet. Dit trænerID er: " + created.getId());
                    IO.println("Du er nu logget ind. \n");
                    return new CoachConsoleUI(delfinen, created.getId());
                }
                case "0" ->  running = false;

                default -> IO.println("Ugyldigt valg \n");
            }
        }
        return null;
    }

    private Coach createCoach() {
        String name = IO.readln("Indtast navn: ");

        int id = nextCoachId();

        String password = IO.readln("Skriv et kodeord: ");

        Coach coach = new Coach(name, id, password);
        delfinen.getCoachList().add(coach);
        return coach;
    }

    private Coach findCoach(int id) {
        for (Coach c : delfinen.getCoachList()) {
            if (c.getId() == id) return c;
        }
        return null;
    }

    private int nextCoachId() {
        int max = 0;
        for (Coach c : delfinen.getCoachList()) {
            if (c.getId() > max) {
                max = c.getId();
            }
        }
        return max + 1;
    }

    // --------------------------------------------------
    // Hjælpemetoder til parsing
    // --------------------------------------------------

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

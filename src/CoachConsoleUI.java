import java.time.DateTimeException;
import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;

public class CoachConsoleUI implements Menu {

    private Delfinen delfinen;
    private Coach coach;

    public CoachConsoleUI(Delfinen delfinen, int coachID) {
        this.delfinen = delfinen;

        for (Coach coach1 : delfinen.getCoachList()) {
            if (coach1.getId() == coachID) {
                this.coach = coach1;
            }
        }
    }

    private String showMenu() {
        return "1: Se leaderboards \n" +
                "2: Se elever \n" +
                "3: Konkurencer \n" +
                "0: Afslut \n";
    }

    @Override
    public void run() {
        boolean running = true;
        IO.println("Velkommen Træner");


        while (running) {
            IO.println("");
            String option = IO.readln(showMenu());

            switch (option) {

                // Se leaderboards
                case "1" -> {
                    boolean showLeaderboardMenu = true;
                    while (showLeaderboardMenu) {
                        String leaderboardOption = IO.readln(showLeaderboardMenu());
                        switch (leaderboardOption) {

                            // Se leaderboard
                            case "1" -> findLeaderboard();

                            // Tilføj ny tid til leaderboard
                            case "2" -> addSwimResultTraining();

                            case "0" -> showLeaderboardMenu = false;

                            default -> {}
                        }
                    }
                }

                // Elev menu
                case "2" -> {
                    boolean showStudentMenu = true;
                    while (showStudentMenu) {
                        IO.println("");
                        String studentOption = IO.readln(showStudentMenu());

                        switch (studentOption) {

                            // Se elever
                            case "1" -> showStudents();

                            // Tilføj ny elev
                            case "2" -> addStudent();

                            // Fjern elev
                            case "3" -> removeStudent();

                            case "0" -> showStudentMenu = false;

                            default -> {}

                        }
                    }
                }

                // Konkurrencer
                case "3" -> {
                    boolean showCompetitionMenu = true;
                    while (showCompetitionMenu) {
                        IO.println("");
                        String competitionOption = IO.readln(showCompetitionMenu());

                        switch (competitionOption) {

                            // Vis alle konkurencer
                            case "1" -> showCompetitions();

                            // Vælg en specifik konkurence
                            case "2" -> {
                                Competition competition = findCompetition();
                                if (competition != null) {

                                    boolean showSpecificCompetitionMenu = true;
                                    while (showSpecificCompetitionMenu) {
                                        IO.println("");
                                        String specificCompetitionOption = IO.readln(showSpecificCompetitionMenu());

                                        switch (specificCompetitionOption) {

                                            // Få ranglisten fra konkurencen
                                            case "1" -> {
                                                for (SwimResult result : delfinen.getPlacementList(competition.getCompetitionName())) {
                                                    IO.println(result);
                                                }
                                            }

                                            // Tilføj en tid fra et medlem af Delfinen
                                            case "2" -> addSwimResultCompetition(competition.getCompetitionName());

                                            case "0" -> showSpecificCompetitionMenu = false;

                                            default -> {}

                                        }
                                    }
                                }
                            }

                            // Opret ny konkurence
                            case "3" -> createCompetition();

                            case "0" -> showCompetitionMenu = false;

                            default -> {}
                        }
                    }
                }
                case "0" -> running = false;

                default -> {}
            }
        }
    }

    // --------------------------------------------------
    // Leaderboard
    // --------------------------------------------------

    private String showLeaderboardMenu() {
        return "1: Vis leaderboard \n" +
                "2: Tilføj ny tid \n" +
                "0: Gå tilbage \n";
    }

    private void findLeaderboard() {
        Discipline discipline = null;
        while (discipline == null) {
            String disciplineStr = IO.readln("Hvilken disciplin?\n" +
                    "1. Butterfly\n" +
                    "2. Crawl\n" +
                    "3. Backcrawl\n" +
                    "4. Breaststroke\n");
            switch (disciplineStr) {
                case "1" -> discipline = Discipline.BUTTERFLY;
                case "2" -> discipline = Discipline.CRAWL;
                case "3" -> discipline = Discipline.BACK_CRAWL;
                case "4" -> discipline = Discipline.BREASTSTROKE;
                default -> discipline = null;
            }
        }


        AgeGroup ageGroup = null;
        while (ageGroup == null) {
            String ageGroupStr = IO.readln("Hvilken aldersgruppe?\n" +
                    "1. Junior\n" +
                    "2. Senior\n");
            switch (ageGroupStr) {
                case "1" -> ageGroup = AgeGroup.JUNIOR;
                case "2" -> ageGroup = AgeGroup.SENIOR;
                default -> ageGroup = null;
            }
        }
        Leaderboard leaderboard = delfinen.findLeaderboard(ageGroup, discipline);
        if (leaderboard == null || leaderboard.getLeaderboard().isEmpty()) {
            IO.println("Ingen resultater");
        } else {
            IO.println(leaderboard.getAgeGroup() + " " + leaderboard.getDiscipline() + ":");
            int place = 1;
            for (SwimResult result : leaderboard.getLeaderboard()) {
                IO.println(place++ + ". " + result);
            }
        }
    }

    private void addSwimResultTraining() {
        int memberID = InputReader.readInt("Indtast member ID");
        SwimTime swimTime = InputReader.readSwimTime("Indtast elevens resultat i 'mm.ss.ms' format");
        Discipline discipline = InputReader.readDiscipline();

        Member member = null;
        for (Member m : delfinen.getMemberList()) {
            if (m.getId() == memberID) {
                member = m;
            }
        }
        if (member == null) {
            IO.println("Medlemmet findes ikke");
            return;
        }

        SwimResult swimResult = new SwimResult(memberID, swimTime, LocalDate.now());
        delfinen.addSwimResultTraining(member.getAgeGroup(), discipline, swimResult);
    }

    // --------------------------------------------------
    // Students
    // --------------------------------------------------

    private String showStudentMenu() {
        return "1: Vis elever \n" +
                "2: Tilføj elev \n" +
                "3: Fjern elev \n" +
                "0: Gå tilbage \n";
    }

    private void showStudents() {
        for (CompetitiveMember cm : coach.getStudents()) {
            IO.println(cm.getName() + ": " + cm.getId());
        }
    }

    private void addStudent() {
        int memberID = InputReader.readInt("Indtast member ID: ");
        Member member = null;
        for (Member m : delfinen.getMemberList()) {
            if (m.getId() == memberID) {
                member = m;
                if (member instanceof CompetitiveMember) {
                    if (coach.addStudent((CompetitiveMember) member)) {
                        IO.println("Eleven er tilføjet \n");
                        break;
                    } else {
                        IO.println("Medlemmet er allerede din elev \n");
                    }
                } else IO.println("Medlemmet er ikke en konkurencesvømmer \n");
            }
        }
        if (member == null) {
            IO.println("Der findes ikke et medlem med dette ID \n");
        }
    }

    private void removeStudent() {
        int memberID = InputReader.readInt("Indtast member ID: ");
        Member member = null;
        for (Member m : coach.getStudents()) {
            if (m.getId() == memberID) {
                member = m;
                if (coach.removeStudent((CompetitiveMember) member)) {
                    IO.println("Eleven er fjernet \n");
                    break;
                } else {
                    IO.println("Der skete en fejl. Eleven er ikke fjernet \n");
                }
            }
        }
        if (member == null) {
            IO.println("Der findes ikke et medlem med dette ID \n");
        }
    }

    // --------------------------------------------------
    // Competitions
    // --------------------------------------------------

    private String showCompetitionMenu() {
        return  "1: Vis konkurencer \n" +
                "2: Vælg konkurence \n" +
                "3: Opret konkurence \n" +
                "0: Gå tilbage \n";
    }

    private void showCompetitions() {
        for (Competition competition : delfinen.getCompetitionList()) {
            IO.println(competition.getCompetitionName());
        }
    }

    private Competition findCompetition() {
        String competitionName = IO.readln("Konkurencens navn: ");
        Competition competition = null;
        for (Competition comp : delfinen.getCompetitionList()) {
            if (comp.getCompetitionName().equals(competitionName)) {
                competition = comp;
            }
        }
        return competition;
    }

    private String showSpecificCompetitionMenu() {
        return  "1: Vis leaderboard fra konkurencen \n" +
                "2: tilføj et resultat til konkurencen \n" +
                "0: Gå tilbage \n";
    }

    private void addSwimResultCompetition(String competitionName) {
        int memberID = InputReader.readInt("Indtast member ID: ");

        SwimTime swimTime = InputReader.readSwimTime("Indtast elevens resultat i sekunder");

        if (delfinen.addSwimResultCompetition(competitionName, memberID, swimTime)) {
            IO.println("Tiden er registreret");
        } else {
            IO.println("Tiden blev ikke tilføjet (medlemmet deltager ikke, eller nye tid er ikke bedre)");
        }
    }

    private void createCompetition() {
        String competitionName = IO.readln("Hvad skal konkurencen hedde: ");
        Discipline discipline = InputReader.readDiscipline();
        AgeGroup ageGroup = InputReader.readAgeGroup();
        LocalDate localDate = InputReader.readDate("Hvilken dato finder konkurrencen sted? \n");


        ArrayList<CompetitiveMember> competitors = new ArrayList<>();
        for (CompetitiveMember cm : coach.getStudents()) {
            AgeGroup memberAgeGroup = cm.getAgeGroup();
            if (memberAgeGroup.equals(AgeGroup.SENIOR_PLUS)) {
                memberAgeGroup = AgeGroup.SENIOR;
            }
            if (cm.getAgeGroup() == ageGroup) {
                if (cm.hasDiscipline(discipline)) {
                    competitors.add(cm);
                }
            }
        }

        if (competitors.isEmpty()) {
            IO.println("Ingen af dine elever kan deltage i denne konkurence");
        } else {
            ArrayList<SwimResult> placementList = new ArrayList<>();
            delfinen.createCompetition(competitionName, discipline, ageGroup, localDate, competitors, placementList);
        }
    }

    // --------------------------------------------------
    // Personal information
    // --------------------------------------------------

    private void personalInfo() {

    }

}

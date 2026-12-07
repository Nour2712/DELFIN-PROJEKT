import java.util.ArrayList;

public class MemberConsoleUI implements Runable {

    private Delfinen delfinen;
    private Member member;

    public MemberConsoleUI(Delfinen delfinen, int memberId) {
        this.delfinen = delfinen;
        for (Member member1 : delfinen.getMemberList()) {
            if (member1.getId() == memberId) {
                this.member = member1;
            }
        }
    }

    @Override
    public void run() {
        boolean running = true;
        IO.println("Velkommen medlem");

        while (running) {
            IO.println("");
            String option = IO.readln(showMenu());

            switch (option) {
                case "1" -> competitions();
                case "2" -> stats();
                case "3" -> coach();
                case "4" -> subscription();
                case "5" -> personalInfo();
                case "0" -> running = false;
                default -> IO.println("Ugyldigt input \n");
            }
        }
    }

    private String showMenu() {
        return "1: Se konkurrencer \n" +
                "2: Se mine resultater \n" +
                "3: Se min træner \n" +
                "4: Se mit kontingent \n" +
                "5: Se mine oplysninger \n" +
                "0: Afslut \n";
    }

    // Viser alle konkurrencer
    private void competitions() {
        ArrayList<Competition> competitions = delfinen.getCompetitionList();
        if (competitions.isEmpty()) {
            IO.println("Der er ikke oprettet nogle konkurencer \n");
        } else {
            for (Competition competition : competitions) {
                IO.println(competition);
            }
        }
    }

    private String swimResultMenu() {
        return "1: Vis bedste tid i hver disciplin \n" +
                "2: Vis resultater fra alle konkurencer \n" +
                "0: Gå tilbage \n";
    }

    // Viser medlemmets resultater fra alle konkurrencer
    private void stats() {
        boolean showSwimResultMenu = true;
        while (showSwimResultMenu) {
            String option = IO.readln(swimResultMenu());
            switch (option) {
                case "1" -> {
                    AgeGroup ageGroup = member.getAgeGroup();
                    for (Discipline discipline : Discipline.values()) {
                        Leaderboard leaderboard = delfinen.findLeaderboard(ageGroup, discipline);
                        SwimResult swimResult = leaderboard.findSwimResult(member.getId());
                        if (swimResult != null) {
                            IO.println(discipline + ", tid: " + swimResult.time() + ", dato: " + swimResult.date());
                        } else {
                            IO.println(discipline + ", ingen registreret tid");
                        }
                    }
                    IO.println();
                }

                case "2" -> {
                    boolean foundResult = false; //Så altså hvis der bliver fundet mindst et resultat så bliver den true

                    for (Competition competition : delfinen.getCompetitionList()) {
                        for (SwimResult result : competition.getPlacementList()) {
                            if (result.memberID() == member.getId()) {
                                IO.println(competition.getCompetitionName() + ": " + result);
                                foundResult = true;
                            }
                        }
                    }

                    if (!foundResult) {
                        IO.println("Du har ingen resultater endnu");
                    }

                    IO.println();
                }

                case "0" -> {
                    showSwimResultMenu = false;
                }

                default -> {}
            }
        }
    }
    // Viser medlemmets træner
    private void coach() {

        Coach myCoach = null;
        for (Coach coach : delfinen.getCoachList()) {
            for (Member student : coach.getStudents()) {
                if (student.getId() == member.getId()) {
                    myCoach = coach;
                }
            }
        }

        // Skriver træneren ud eller giver besked hvis der ikke er nogen træner
        if (myCoach != null) {
            IO.println("Din træner er: " + myCoach.getName());
        } else {
            IO.println("Du har ikke en træner endnu");
        }
    }
    // Viser medlemmets årlige kontingent og hvor meget de mangler at betale
    private void subscription() {
        IO.println("Årligt kontingent: " + delfinen.calculateMemberFee(member) + " kr.");
        IO.println("Restance: " + member.getMissingPayments() + " kr.");
    }

    // Viser medlemmets personlige oplysninger
    private void personalInfo() {
        IO.println(member); // (bruger toStrin fra Member)

        if (member instanceof CompetitiveMember) {
            IO.println("Medlemstype: Konkurencesvømmer \n");
        } else {
            IO.println("Medlemstype: Motionist \n");
        }

        if (member instanceof CompetitiveMember) {
            boolean showDisciplineMenu = true;
            while (showDisciplineMenu) {
                IO.println("Registrede discipliner du kan deltage i: \n");
                CompetitiveMember cm = (CompetitiveMember) member;
                for (Discipline discipline : cm.getDisciplineList()) {
                    IO.println(discipline + ", ");
                }

                String option = IO.readln(disciplineMenu());
                switch (option) {
                    case "1" -> {
                        boolean addingDisciplines = true;

                        ArrayList<Discipline> availableDisciplines = new ArrayList<>();
                        for (Discipline discipline : Discipline.values()) {
                            if (!cm.hasDiscipline(discipline)) {
                                availableDisciplines.add(discipline);
                            }
                        }

                        while (addingDisciplines) {
                            int disciplinOption = InputReader.readInt("Hvilke discipliner vil du tilføje? \n" +
                                    "Tast '1', '2', '3' eller '4' for at tilføje discipliner fra listen.\n" +
                                    "'0' for at afslutte. \n" +
                                    availableDisciplines + "\n");
                            if (disciplinOption == 0) {
                                addingDisciplines = false;
                            } else {
                                if (disciplinOption <= availableDisciplines.size() && disciplinOption > 0) {
                                    Discipline discipline = availableDisciplines.get(disciplinOption - 1);
                                    cm.addDiscipline(discipline);
                                    availableDisciplines.remove(discipline);
                                }
                            }
                        }
                    }

                    case "2" -> {
                        boolean removingDisciplines = true;
                        while (removingDisciplines) {
                            int disciplinOption = InputReader.readInt("Hvilke discipliner vil du fjerne. \n" +
                                    "'1' er den første valgmulighed. \n" +
                                    "0: Gå tilbage \n" +
                                    cm.getDisciplineList() + "\n");
                            if (disciplinOption == 0) {
                                removingDisciplines = false;
                            } else {
                                if (disciplinOption <= cm.getDisciplineList().size() && disciplinOption > 0) {
                                    Discipline discipline = cm.getDisciplineList().get(disciplinOption - 1);
                                    cm.removeDiscipline(discipline);
                                }
                            }
                        }
                    }

                    case "0" -> showDisciplineMenu = false;
                    default -> {}
                }
            }
        }
    }

    private String disciplineMenu() {
        return "1: Tilføj disciplin \n" +
                "2: Fjern disciplin \n" +
                "0: Gå tilbage \n";
    }
}

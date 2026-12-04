void main() {
    Delfinen delfinen = new Delfinen();
    ConsoleUI consoleUI = new ConsoleUI(delfinen);
    Path folder = Path.of("csvFiles");

    try {
        CsvLoader loader = new CsvLoader(folder);
        List<Member> memberList = loader.loadMember();
        List<Coach> coachList = loader.loadCoach();
        List<Leaderboard> leaderboardList = loader.loadLeaderboard();
        delfinen.setMonth(loader.loadMonth());

        for (Member member : memberList) {
            delfinen.addMember(member);
        }
        for (Coach coach : coachList) {
            delfinen.addCoach(coach);
        }

        // Link elever til coaches via coachId
        for (Coach coach : coachList) {
            for (Member member : memberList) {
                if (member instanceof CompetitiveMember competitiveMember && competitiveMember.getCoachId() == coach.getId()) {
                    coach.addStudent(competitiveMember);
                }
            }
        }

        delfinen.loadLeaderboards(leaderboardList);
        List<Competition> competitionList = loader.loadCompetition(memberList);
        delfinen.loadCompetitions(competitionList);

        IO.println("Data indlæst (" + memberList.size() + " medlemmer)");
    } catch (IOException e) {
        System.err.println("Kunne ikke loade: " + e.getMessage());
    }

    //eksempel data
    if (delfinen.getMemberList().isEmpty()) {
        IO.println("Ingen data fundet – opretter eksempeldata");

        //Coach
        Coach coach = new Coach("Coach Daniels", 1, "password");
        delfinen.addCoach(coach);

        ArrayList<Discipline> allDisciplines = new ArrayList<>(List.of(Discipline.values()));

        //Medlems-data (navn, id, fødselsår, aktiv, erKonkurrence)
        String[] names = {"Amalie", "Andreas", "Nour", "Nicolaj", "Zakarias", "Ulrik", "Signe", "Jakob", "Marcus", "Sarah"};
        int[] ids = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        int[] years = {2010, 2005, 1995, 1980, 1960, 1955, 2008, 1990, 2007, 1985};
        boolean[] active = {true, true, true, false, true, true, true, true, true, true};
        boolean[] competitive = {false, false, false, false, false, false, true, true, true, true};
        for (int i = 0; i < names.length; i++) {
            LocalDate birthdate = LocalDate.of(years[i], 12, 8);
            Member member;
            if (competitive[i]) {
                member = new CompetitiveMember(names[i], ids[i], "password", birthdate, active[i], 1, allDisciplines);
                coach.addStudent((CompetitiveMember) member);
            } else {
                member = new ExcerciseMember(names[i], ids[i], "password", birthdate, active[i]);
            }
            delfinen.addMember(member);
        }

        //Leaderboard-data
        delfinen.addSwimResultTraining(AgeGroup.JUNIOR, Discipline.CRAWL,
                new SwimResult(7, new SwimTime(1, 25, 300), LocalDate.now()));
        delfinen.addSwimResultTraining(AgeGroup.SENIOR, Discipline.CRAWL,
                new SwimResult(8, new SwimTime(1, 15, 200), LocalDate.now()));
        delfinen.addSwimResultTraining(AgeGroup.JUNIOR, Discipline.BUTTERFLY,
                new SwimResult(9, new SwimTime(1, 30, 500), LocalDate.now()));
    }

    consoleUI.run();

    //vi gemmer dataen til sidst så den ikke laver dobbeltfelter
    try {
        CsvSaver saver = new CsvSaver(folder);
        saver.saveMember(delfinen.getMemberList());
        saver.saveLastMonth(delfinen.getMonth());
        saver.saveCoach(delfinen.getCoachList());
        saver.saveLeaderboards(delfinen.getLeaderboardList());
        saver.saveCompetitions(delfinen.getCompetitionList());
        saver.saveLastMonth(delfinen.getMonth());
        IO.println("Data gemt");
    } catch (IOException e) {
        System.err.println("Fejl ved save: " + e.getMessage());
    }
}
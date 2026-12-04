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
        Coach coachEksempel = new Coach("Coach Daniels", 1, "password");
        delfinen.getCoachList().add(coachEksempel);
        ExcerciseMember amalie = new ExcerciseMember("Amalie", 420, "password", LocalDate.of(2000, 3, 16), true);
        ExcerciseMember zakarias = new ExcerciseMember("Zakarias", 911, "password", LocalDate.of(2010, 4, 5), true);
        ArrayList<Discipline> disciplines = new ArrayList<>();
        disciplines.add(Discipline.CRAWL);
        disciplines.add(Discipline.BACK_CRAWL);
        disciplines.add(Discipline.BUTTERFLY);
        disciplines.add(Discipline.BREASTSTROKE);
        CompetitiveMember nicolaj = new CompetitiveMember("Nicolaj", 69, "password", LocalDate.of(2008, 1, 1), true, 1, disciplines);
        CompetitiveMember nour = new CompetitiveMember("Nour", 67, "password", LocalDate.of(1872, 12, 27), true, 1, disciplines);

        delfinen.addMember(amalie);
        delfinen.addMember(zakarias);
        delfinen.addMember(nicolaj);
        delfinen.addMember(nour);

        coachEksempel.addStudent(nicolaj);
        coachEksempel.addStudent(nour);

        SwimTime swimTime1 = new SwimTime(2, 33, 22);
        SwimResult swim1 = new SwimResult(420, swimTime1, LocalDate.now());
        SwimTime swimTime2 = new SwimTime(1, 42, 42);
        SwimResult swim2 = new SwimResult(67, swimTime2, LocalDate.now());

        delfinen.addSwimResultTraining(nour.getAgeGroup(), Discipline.CRAWL, swim2);
        delfinen.addSwimResultTraining(amalie.getAgeGroup(), Discipline.CRAWL, swim1);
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
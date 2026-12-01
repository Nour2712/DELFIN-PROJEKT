void main() {
Delfinen delfinen = new Delfinen();
ConsoleUI consoleUI = new ConsoleUI(delfinen);
Path folder = Path.of("csvFiles");

    try {
        CsvLoader loader = new CsvLoader(folder);
        List<Member> memberList = loader.loadMember();
        List<Coach> coachList = loader.loadCoach();

        for (Member member : memberList) {
            delfinen.addMember(member);
        }
        for (Coach coach : coachList) {
            delfinen.addCoach(coach);
        }

        // Link elever til coaches via coachId
        for (Coach coach : coachList) {
            for (Member member : memberList) {
                if (member instanceof CompetitiveMember competitiveMember && competitiveMember.getId() == coach.getId()) {
                    coach.addStudent(competitiveMember);
                }
            }
        }
        IO.println("Data indlæst (" + memberList.size() + " medlemmer)");
    } catch (IOException e) {
        System.err.println("Kunne ikke loade: " + e.getMessage());
    }

    //eksempel data
    Coach coachEksempel = new Coach("Coach Daniels", 1, "password");
    delfinen.getCoachList().add(coachEksempel);
    ExcerciseMember amalie = new ExcerciseMember("Amalie", 420, "password", LocalDate.of(2000, 3, 16), true);
    ExcerciseMember zakarias = new ExcerciseMember("Zakarias", 911, "password", LocalDate.of(2010, 4, 5), true);
    CompetitiveMember nicolaj = new CompetitiveMember("Nicolaj", 69, "password", LocalDate.of(2008, 1, 1), true, 1);
    CompetitiveMember nour = new CompetitiveMember("Nour", 67, "password", LocalDate.of(1872, 12, 27), true, 1);

//    delfinen.addMember(amalie);
//    delfinen.addMember(zakarias);
//    delfinen.addMember(nicolaj);
//    delfinen.addMember(nour);

    coachEksempel.addStudent(nicolaj);
    coachEksempel.addStudent(nour);

consoleUI.run();

    //vi gemmer dataen til sidst så den ikke laver dobbeltfelter
    try {
        CsvSaver saver = new CsvSaver(folder);
        saver.saveMember(delfinen.getMemberList());
        saver.saveCoach(delfinen.getCoachList());
        IO.println("Data gemt");
    } catch (IOException e) {
        System.err.println("Fejl ved save: " + e.getMessage());
    }

}
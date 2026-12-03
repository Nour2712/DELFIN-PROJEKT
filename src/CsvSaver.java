import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.Month;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

public class CsvSaver {
    private final String delimiter = ",";
    private final DateTimeFormatter dateFormat = DateTimeFormatter.ISO_LOCAL_DATE;

    private final Path folder;

    public CsvSaver(Path folder){
        this.folder = folder;
    }

    //Member csv-saver
    public String toCsvMember(Member member) {
        String type = (member instanceof CompetitiveMember) ? "COMPETITIVE" : "EXERCISE";
        int coachId = (member instanceof CompetitiveMember competitiveMember) ? competitiveMember.getCoachId() : 0;

        String disciplines = "";
        if (member instanceof CompetitiveMember cm) {
            for (int i = 0; i < cm.getDisciplineList().size(); i++) {
                if (i > 0) disciplines += ";";
                disciplines += cm.getDisciplineList().get(i);
            }
        }
        if (disciplines.isEmpty()) disciplines = "empty";

        return type + delimiter +
                member.getName() + delimiter +
                member.getId() + delimiter +
                member.getBirthdate().format(dateFormat) + delimiter +
                member.getPassword() + delimiter +
                member.getIsActive() + delimiter +
                member.getMissingPayments() + delimiter +
                coachId + delimiter +
                disciplines;
    }

    public void saveMember(List<Member> csvMemberList) throws IOException {
        Path file = folder.resolve("members.csv");
        Files.createDirectories(folder);

        try (BufferedWriter writer = Files.newBufferedWriter(file)) {
            //header så vi kan se hvilken data der er hvad:
            writer.write("type, name, id, birthdate, password, isActive, missingPayments, coachId, disciplines");
            writer.newLine();

            for (Member member : csvMemberList) {
                writer.write(toCsvMember(member));
                writer.newLine();
            }
        }
    }


    //Coach csv-saver
    public String toCsvCoach(Coach coach) {
        String competitiveStudentId = "";
        if (coach.getStudents().isEmpty()) {
            competitiveStudentId = "empty";
        }
        else {
            for (CompetitiveMember competitiveMember : coach.getStudents()) {
                if (competitiveMember.equals(coach.getStudents().getFirst())) {
                    competitiveStudentId += competitiveMember.getId();
                } else {
                    competitiveStudentId += ";";
                    competitiveStudentId += competitiveMember.getId();
                }
            }
        }
        return coach.getName() + delimiter +
                coach.getId() + delimiter +
                coach.getPassword() + delimiter +
                competitiveStudentId;
    }


    public void saveCoach(List<Coach> coachList) throws IOException {
        Path file = folder.resolve("coaches.csv");   // csvFiles/coaches.csv
        Files.createDirectories(folder);

        try (BufferedWriter writer = Files.newBufferedWriter(file)) {
            writer.write("name, id, password, students");
            writer.newLine();

            for (Coach coach : coachList) {
                writer.write(toCsvCoach(coach));
                writer.newLine();
            }
        }
    }
    //leaderboarder csv-saver
    public String toCsvLeaderboard(Leaderboard leaderboard) {
        if (leaderboard.getLeaderboard().isEmpty()) {
            return "empty" + delimiter +
                    leaderboard.getAgeGroup() + delimiter +
                    leaderboard.getDiscipline();
        }
        else {
            return  swimresultListToCsv(leaderboard.getLeaderboard()) + delimiter +
                    leaderboard.getAgeGroup() + delimiter +
                    leaderboard.getDiscipline();

        }
    }
    //hjælpemetoder til at gemme csv-data fra leaderboard-listerne
    private String swimResultToCsv(SwimResult swimResult){
        return swimResult.memberID() + ":" +
                swimResult.time() + ":" +
                swimResult.date();
    }

    private String swimresultListToCsv(ArrayList<SwimResult> swimResults) {
        String list = "";
        for (SwimResult sr : swimResults) {
            if (swimResults.getFirst() == sr) {
                list += swimResultToCsv(sr);
            } else {
                list += ";" + swimResultToCsv(sr);
            }
        }
        return list;
    }


    public void saveLeaderboards(List<Leaderboard> leaderboardList) throws IOException {
        Path file = folder.resolve("leaderboards.csv");   // csvFiles/leaderboards.csv
        Files.createDirectories(folder);

        try (BufferedWriter writer = Files.newBufferedWriter(file)) {
            writer.write("swimresult, agegroup, discipline");
            writer.newLine();

            for (Leaderboard leaderboard : leaderboardList) {
                writer.write(toCsvLeaderboard(leaderboard));
                writer.newLine();
            }
        }
    }
    // Competition-saver
    public String toCsvCompetition(Competition competition) {
        // Deltagere som "id;id;id"
        String competitors = "empty";
        ArrayList<CompetitiveMember> competitorList = competition.getCompetitorList();
        if (!competitorList.isEmpty()) {
            competitors = "";
            for (int i = 0; i < competitorList.size(); i++) {
                if (i > 0) {
                    competitors += ";";
                }
                competitors += competitorList.get(i).getId();
            }
        }

        // Resultater
        String placements = "empty";
        if (!competition.getPlacementList().isEmpty()) {
            placements = swimresultListToCsv(competition.getPlacementList());
        }

        return competition.getCompetitionName() + delimiter +
                competition.getDiscipline() + delimiter +
                competition.getAgeGroup() + delimiter +
                competition.getCompetitionDate() + delimiter +
                placements + delimiter +
                competitors;
    }

    public void saveCompetitions(List<Competition> competitionList) throws IOException {
        Path file = folder.resolve("competitions.csv");   // csvFiles/leaderboards.csv
        Files.createDirectories(folder);

        try (BufferedWriter writer = Files.newBufferedWriter(file)) {
            writer.write("competitionName,discipline,agegroup,date,placementList,competitorList");
            writer.newLine();

            for (Competition competition : competitionList) {
                writer.write(toCsvCompetition(competition));
                writer.newLine();
            }
        }
    }

    public String toCsvMonth(Month month) {
        return month.toString();
    }


    //gemmer sidste måned regningen blev afsendt
    public void saveLastMonth(Month month) throws IOException {
        Path file = folder.resolve("lastMonth.csv");   // csvFiles/leaderboards.csv
        Files.createDirectories(folder);

        try (BufferedWriter writer = Files.newBufferedWriter(file)) {
            writer.write("gemmer sidste måned regningen blev afsendt");
            writer.newLine();

            writer.write(toCsvMonth(month));
            writer.newLine();
        }
    }
}

import java.io.BufferedReader;
import java.io.IOException;
import java.lang.reflect.Array;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.Month;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class CsvLoader {
    private static final String delimiter = ",";
    private static final DateTimeFormatter dateFormat = DateTimeFormatter.ISO_LOCAL_DATE;

    private final Path folder;

    public CsvLoader(Path folder) {
        this.folder = folder;
    }


    //sørger for(/håber på) at den kan læse det korrekt uden problemer
    public List<Member> loadMember() throws IOException {
        Path file = folder.resolve("members.csv");
        List<Member> memberList = new ArrayList<>();

        if (!Files.exists(file)) {
            IO.println("Kunne ikke finde 'members.csv'. Starter med en tom liste");
            return memberList;
        }

        try (BufferedReader reader = Files.newBufferedReader(file)) {
            String line;
            boolean firstLine = true;

            while ((line = reader.readLine()) != null) {
                if (firstLine) {
                    firstLine = false;
                    continue;
                }
                if (line.isBlank()) continue;

                Member member = fromCsvMember(line);
                if (member != null) {
                    memberList.add(member);
                }
            }
        }
        return memberList;
    }

    //strukturen til loaderen, der nu ved hvilke felter den skal "scanne" igennem
    private Member fromCsvMember(String line) {
        String[] part = line.split(delimiter, -1);
        if (part.length < 9) return null;

        try {
            String type = part[0].trim();
            String name = part[1].trim();
            int id = Integer.parseInt(part[2].trim());
            LocalDate birthdate = LocalDate.parse(part[3].trim(), dateFormat);
            String password = part[4].trim();
            boolean isActive = Boolean.parseBoolean(part[5].trim());
            double missingPayments = Double.parseDouble(part[6].trim());
            int coachId = Integer.parseInt(part[7].trim());
            String disciplineList = part[8].trim();

            String[] disciplines = disciplineList.split(";".trim());
            ArrayList<Discipline> compMemberDisciplineList = new ArrayList<>();

            for (int i = 0; i < disciplines.length; i++) {
                compMemberDisciplineList.add(Discipline.parse(disciplines[i]));
            }

            Member member;
            if ("COMPETITIVE".equalsIgnoreCase(type)) {
                member = new CompetitiveMember(name, id, password, birthdate, isActive, coachId, compMemberDisciplineList);
            } else {
                member = new ExcerciseMember(name, id, password, birthdate, isActive);
            }
            member.setMissingPayments(missingPayments);
            return member;

        } catch (Exception e) {
            System.err.println("Kunne ikke oprette member-linje: " + line);
            return null;
        }
    }

    //COACHES (samme princip som ovenstående)
    public List<Coach> loadCoach() throws IOException {
        Path file = folder.resolve("coaches.csv");
        List<Coach> coaches = new ArrayList<>();

        if (!Files.exists(file)) {
            IO.println("Kunne ikke finde 'coaches.csv'. Starter med tom liste");
            return coaches;
        }
        try (BufferedReader reader = Files.newBufferedReader(file)) {
            String line;
            boolean firstLine = true;

            while ((line = reader.readLine()) != null) {
                if (firstLine) {
                    firstLine = false;
                    continue;
                }
                if (line.isBlank()) continue;

                Coach coach = fromCsvCoach(line);
                if (coach != null) {
                    coaches.add(coach);
                }
            }
        }
        return coaches;
    }

    private Coach fromCsvCoach(String line) {
        String[] parts = line.split(delimiter, -1);
        if (parts.length < 4) return null;

        try {
            String name = parts[0].trim();
            int id = Integer.parseInt(parts[1].trim());
            String password = parts[2].trim();
            String students = parts[3].trim();

            String[] studentIDs = students.split(";");
            //TODO Andreas vrøvl skal rewrites hårdt (BEHOLD)
            ArrayList<CompetitiveMember> studentsOfCoach = new ArrayList<>();
            for (int i = 0; i <= studentIDs.length; i++) {
                for (Member member : loadMember()) {
                    if (member.getId() == Integer.parseInt(studentIDs[i])) {
                        studentsOfCoach.add((CompetitiveMember) member);
                    }
                }
            }

            Coach coach = new Coach(name, id, password, studentsOfCoach);

            return coach;
        } catch (Exception e) {
            System.err.println("Kunne ikke parse coach-linje: " + line);
            return null;
        }
    }

    private Leaderboard fromCsvLeaderboard(String line) {
        String[] parts = line.split(delimiter, -1);
        if (parts.length < 3) return null;

        try {
            String leaderboardStr = parts[0].trim();
            String agegroupStr = parts[1].trim();
            String disciplineStr = parts[2].trim();

            AgeGroup ageGroup = AgeGroup.parse(agegroupStr);
            Discipline discipline = Discipline.parse(disciplineStr);
            ArrayList<SwimResult> leaderboardList = new ArrayList<>();

            if (!leaderboardStr.equals("empty")) {
                String[] leaderboardParts = leaderboardStr.split(";");
                for (int i = 0; i < leaderboardParts.length; i++) {
                    String[] swimresultParts = leaderboardParts[i].split(":");
                    int id = Integer.parseInt(swimresultParts[0]);
                    SwimTime swimTime = SwimTime.parse(swimresultParts[1]);
                    LocalDate date = LocalDate.parse(swimresultParts[2]);
                    SwimResult swimResult = new SwimResult(id, swimTime, date);
                    leaderboardList.add(swimResult);
                }
            }

            Leaderboard leaderboard = new Leaderboard(leaderboardList, ageGroup, discipline);
            return leaderboard;
        } catch (Exception e) {
            System.err.println("Kunne ikke parse leaderboard-linje: " + line);
            return null;
        }
    }

    public List<Leaderboard> loadLeaderboard() throws IOException {
        Path file = folder.resolve("leaderboards.csv");
        List<Leaderboard> leaderboards = new ArrayList<>();

        if (!Files.exists(file)) {
            IO.println("Kunne ikke finde 'leaderboards.csv'. Starter med tom liste");
            return leaderboards;
        }
        try (BufferedReader reader = Files.newBufferedReader(file)) {
            String line;
            boolean firstLine = true;

            while ((line = reader.readLine()) != null) {
                if (firstLine) {
                    firstLine = false;
                    continue;
                }
                if (line.isBlank()) continue;

                Leaderboard leaderboard = fromCsvLeaderboard(line);
                if (leaderboard != null) {
                    leaderboards.add(leaderboard);
                }
            }
        }
        return leaderboards;
    }

    private Competition fromCsvCompetition(String line, List<Member> allMembers) {
        String[] parts = line.split(delimiter, -1);
        if (parts.length < 6) return null;

        try {
            String name = parts[0].trim();
            Discipline discipline = Discipline.parse(parts[1].trim());
            AgeGroup ageGroup = AgeGroup.parse(parts[2].trim());
            LocalDate localDate = LocalDate.parse(parts[3].trim());
            String placementStr = parts[4].trim();
            String competitorStr = parts[5].trim();

            // Resultater
            ArrayList<SwimResult> placementList = new ArrayList<>();
            if (!placementStr.equals("empty")) {
                String[] placementParts = placementStr.split(";");
                for (int i = 0; i < placementParts.length; i++) {
                    String[] sr = placementParts[i].split(":");
                    int id = Integer.parseInt(sr[0]);
                    SwimTime swimTime = SwimTime.parse(sr[1]);
                    LocalDate date = LocalDate.parse(sr[2]);
                    placementList.add(new SwimResult(id, swimTime, date));
                }
            }

            // Deltagere
            ArrayList<CompetitiveMember> competitorList = new ArrayList<>();
            if (!competitorStr.equals("empty")) {
                String[] competitorIds = competitorStr.split(";");
                for (int i = 0; i < competitorIds.length; i++) {
                    int id = Integer.parseInt(competitorIds[i].trim());
                    for (Member member : allMembers) {
                        if (member.getId() == id && member instanceof CompetitiveMember) {
                            competitorList.add((CompetitiveMember) member);
                        }
                    }
                }
            }

            return new Competition(name, discipline, ageGroup, localDate, competitorList, placementList);

        } catch (Exception e) {
            System.err.println("Kunne ikke parse competition-linje: " + line);
            return null;
        }
    }

    public List<Competition> loadCompetition(List<Member> allMembers) throws IOException {
        Path file = folder.resolve("competitions.csv");
        List<Competition> competitions = new ArrayList<>();

        if (!Files.exists(file)) {
            IO.println("Kunne ikke finde 'competitions.csv'. Starter med tom liste");
            return competitions;
        }
        try (BufferedReader reader = Files.newBufferedReader(file)) {
            String line;
            boolean firstLine = true;

            while ((line = reader.readLine()) != null) {
                if (firstLine) {
                    firstLine = false;
                    continue;
                }
                if (line.isBlank()) continue;

                Competition competition = fromCsvCompetition(line, allMembers);
                if (competition != null) {
                    competitions.add(competition);
                }
            }
        }
        return competitions;
    }

    private Month fromCsvMonth(String line) {
        return Month.valueOf(line);
    }

    public Month loadMonth() throws IOException  {
        Path file = folder.resolve("lastMonth.csv");
        List<Month> months = new ArrayList<>();

        try (BufferedReader reader = Files.newBufferedReader(file)) {
            String line;

            if (!Files.exists(file)) {
                IO.println("Kunne ikke finde 'lastMonth.csv'. Viser denne måned");
                return LocalDate.now().getMonth();
            }
                boolean firstLine = true;

                while ((line = reader.readLine()) != null) {
                    if (firstLine) {
                        firstLine = false;
                        continue;
                    }
                    if (line.isBlank()) continue;

                    Month month = fromCsvMonth(line);
                    if (month != null) {
                        return month;
                    }
                }
            }
        return months.getFirst();
    }

}
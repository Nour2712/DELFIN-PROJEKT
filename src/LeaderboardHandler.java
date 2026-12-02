import java.util.ArrayList;
import java.util.List;

public class LeaderboardHandler {

    private ArrayList<Leaderboard> leaderboardList = new ArrayList<>();

    public LeaderboardHandler() {
        for (Discipline discipline : Discipline.values()) {
            leaderboardList.add(new Leaderboard(new ArrayList<>(), AgeGroup.JUNIOR, discipline));
            leaderboardList.add(new Leaderboard(new ArrayList<>(), AgeGroup.SENIOR, discipline));
        }
    }

    private AgeGroup ageGroupCategory(AgeGroup ageGroup) {
        if (ageGroup == AgeGroup.SENIOR_PLUS) {
            return AgeGroup.SENIOR;
        }
        return ageGroup;
    }

    public boolean addSwimResult(AgeGroup ageGroup, Discipline discipline, SwimResult swimResult) {
        Leaderboard leaderboard = findLeaderboard(ageGroup, discipline);
        if (leaderboard == null) {
            return false;
        }
        return leaderboard.addSwimResult(swimResult);
    }

    public Leaderboard findLeaderboard(AgeGroup ageGroup, Discipline discipline) {
        AgeGroup group = ageGroupCategory(ageGroup);
        for (Leaderboard lb : leaderboardList) {
            if (lb.getDiscipline().equals(discipline) && lb.getAgeGroup().equals(group)) {
                return lb;
            }
        }
        return null;
    }

    public void loadResults(List<Leaderboard> loadedLeaderboards) {
        for (Leaderboard loaded : loadedLeaderboards) {
            Leaderboard existing = findLeaderboard(loaded.getAgeGroup(), loaded.getDiscipline());

            if (existing != null) {
                for (SwimResult result : loaded.getLeaderboard()) {
                    existing.addSwimResult(result);
                }
            }
        }
    }

    public ArrayList<Leaderboard> getLeaderboardList() {
        return leaderboardList;
    }
}

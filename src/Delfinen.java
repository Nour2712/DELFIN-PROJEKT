import java.time.LocalDate;
import java.time.Month;
import java.util.ArrayList;
import java.util.List;

public class Delfinen {
    private ArrayList<Member> memberList = new ArrayList<Member>();
    private ArrayList<Coach> coachList = new ArrayList<Coach>();
    private Payment payment = new Payment(memberList);
    private LeaderboardHandler leaderboardHandler = new LeaderboardHandler();
    private CompetitionHandler competitionHandler = new CompetitionHandler(leaderboardHandler);

    public Delfinen() {
    }

    public boolean addMember(Member member) {
        return memberList.add(member);
    }

    public boolean removeMember(Member member) {
        return memberList.remove(member);
    }

    public boolean addCoach(Coach coach) {
        return coachList.add(coach);
    }

    // --------------------------------------------------
    // Leaderboards
    // --------------------------------------------------


    public ArrayList<Leaderboard> getLeaderboardList() {
        return leaderboardHandler.getLeaderboardList();
    }

    public void addSwimResultTraining(AgeGroup ageGroup, Discipline discipline, SwimResult swimResult) {
        leaderboardHandler.addSwimResult(ageGroup, discipline, swimResult);
    }

    public Leaderboard findLeaderboard(AgeGroup ageGroup, Discipline discipline) {
        return leaderboardHandler.findLeaderboard(ageGroup, discipline);
    }

    public void loadLeaderboards(List<Leaderboard> loadedLeaderboardList) {
        leaderboardHandler.loadResults(loadedLeaderboardList);
    }

    // --------------------------------------------------
    // Competitions
    // --------------------------------------------------

    public void createCompetition(String competitionName, Discipline discipline, AgeGroup ageGroup,
                                  LocalDate localDate, ArrayList<CompetitiveMember> competitorList,
                                  ArrayList<SwimResult> placementList) {
        competitionHandler.createCompetition(competitionName, discipline, ageGroup, localDate,
                competitorList, placementList);
    }

    public boolean addSwimResultCompetition(String competitionName, int memberID, SwimTime timeSec) {
        return competitionHandler.addSwimResult(competitionName, memberID, timeSec);
    }

    public void loadCompetitions(List<Competition> loaded) {
        competitionHandler.loadCompetitions(loaded);
    }

    public ArrayList<SwimResult> getPlacementList(String competitionName) {
        return competitionHandler.getPlacementList(competitionName);
    }

    public ArrayList<Competition> getCompetitionList() {
        return competitionHandler.getCompetitionList();
    }

    // --------------------------------------------------
    // Payments
    // --------------------------------------------------

    public boolean payFee(int memberId, double amount) {
        return payment.payFee(memberId, amount);
    }

    public ArrayList<Member> findMissingPaymentMembers() {
        return payment.findMissingPaymentMembers();
    }

    public boolean sendMonthlyPayment() {
        return payment.sendMonthlyFee();
    }

    public int calculateYearlyContingent() {
        return payment.calculateYearlyContingent();
    }

    public int calculateMemberFee(Member member) {
        return payment.calculateMemberFee(member);
    }

    public Month getMonth() {
        return payment.getMonth();
    }
    public void setMonth(Month month) {
        payment.setMonth(month);
    }

    // --------------------------------------------------
    // Getters
    // --------------------------------------------------

    public ArrayList<Member> getMemberList() {
        return memberList;
    }

    public ArrayList<CompetitiveMember> findCompetitiveMembers() {
        ArrayList<CompetitiveMember> competitiveMembers = new ArrayList<>();
        for (Member member : memberList) {
            if (member instanceof CompetitiveMember) {
                competitiveMembers.add((CompetitiveMember) member);
            }
        }
        return competitiveMembers;
    }

    public ArrayList<Coach> getCoachList() {
        return coachList;
    }
}

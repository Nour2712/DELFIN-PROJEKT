import java.time.LocalDate;
import java.time.Month;
import java.util.ArrayList;

public class Payment {
    private ArrayList<Member> allMembers;
    private Month month;

    public Payment(ArrayList<Member> memberList) {
        this.allMembers = memberList;
    }

    public int calculateMemberFee(Member member) {

        if (!member.getIsActive()) {
            return 500;
        }

        AgeGroup ageGroup = member.getAgeGroup();
        int fee = switch (ageGroup) {
            case JUNIOR -> 1000;
            case SENIOR -> 1600;
            case SENIOR_PLUS -> 1200;
        };

        return fee;
    }

    public int calculateYearlyContingent() {
        int amount = 0;
        for (Member member : allMembers) {
            amount += calculateMemberFee(member);
        }
        return amount;
    }

    public boolean sendMonthlyFee() {
        Month thisMonth = LocalDate.now().getMonth();
        if (month != thisMonth) {
            for (Member member : allMembers) {
                int amount = calculateMemberFee(member);
                member.recieveFee(amount);
            }
            month = thisMonth;
            return true;
        }
        return false;
    }

    public boolean payFee(int memberId, double amount) {
        Member member = null;

        for (Member mmbr : allMembers) {
            if (mmbr.getId() == memberId) {
                member = mmbr;
            }
        }

        if (member == null) {
            return false;
        }

        member.payFee(amount);
        return true;
    }

    public ArrayList<Member> findMissingPaymentMembers() {
        ArrayList<Member> missingPaymentMembers = new ArrayList<Member>();
        for (Member member : allMembers) {
            if (member.getMissingPayments() > 0) {
                missingPaymentMembers.add(member);
            }
        }
        return missingPaymentMembers;
    }

    public Month getMonth() {
        return month;
    }

    public void setMonth(Month month) {
        this.month = month;
    }
}

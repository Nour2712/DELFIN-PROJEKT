import java.time.LocalDate;

public record SwimResult(int memberID, Discipline discipline, SwimTime time, LocalDate date)
        implements Comparable<SwimResult> {

    @Override
    public int compareTo(SwimResult other) {
        return this.time.compareTo(other.time);
    }

    @Override
    public String toString() {
        return memberID + ", " + discipline + ": " + time + " (" + date + ")";
    }
}

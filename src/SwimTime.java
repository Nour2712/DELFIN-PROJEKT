public record SwimTime(int minutes, int seconds, int millis) implements Comparable<SwimTime> {
    public static SwimTime parse(String text) {
        String[] parts = text.split("[:.]");
        int minutes = Integer.parseInt(parts[0]);
        int seconds = Integer.parseInt(parts[1]);
        int millis = Integer.parseInt(parts[2]);

        return new SwimTime(minutes, seconds, millis);
    }
    
    private int allAsMillis() {
        return minutes*60*1000+seconds*1000+millis;
    }

    @Override
    public int compareTo(SwimTime o) {
        return Integer.compare(allAsMillis(), o.allAsMillis());
    }

    @Override
    public String toString() {
        return String.format("%d.%02d.%03d", minutes, seconds, millis);
    }
}

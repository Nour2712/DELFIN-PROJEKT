import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class InputReader {

    public static int readInt(String prompt) {
        while (true) {
            try {
                return Integer.parseInt(IO.readln(prompt).trim());
            } catch (NumberFormatException e) {
                IO.println("Indtast et helt tal");
            }
        }
    }

    public static double readDouble(String prompt) {
        while (true) {
            try {
                return Double.parseDouble(IO.readln(prompt).trim());
            } catch (NumberFormatException e) {
                IO.println("Indtast venligst et tal");
            }
        }
    }

    public static LocalDate readDate(String prompt) {
        while (true) {
            try {
                return LocalDate.parse(IO.readln(prompt).trim());
            } catch (DateTimeParseException e) {
                IO.println("Forkert datoformat. Brug ÅÅÅÅ-MM-DD");
            }
        }
    }

    public static SwimTime readSwimTime(String prompt) {
        while (true) {
            try {
                SwimTime time = SwimTime.parse(IO.readln(prompt).trim());

                if (time.seconds() >= 60 || time.millis() >= 1000) {
                    IO.println("Sekunder skal være under 60 og millisekunder under 1000");
                } else {
                    return time;
                }
            } catch (NumberFormatException | ArrayIndexOutOfBoundsException e) {
                IO.println("Forkert format. Brug mm.ss.ms, fx 1.42.042");
            }
        }
    }

    public static Discipline readDiscipline() {
        while (true) {
            String input = IO.readln("Hvilken disciplin?\n" +
                    "1. Butterfly\n" +
                    "2. Crawl\n" +
                    "3. Backcrawl\n" +
                    "4. Breaststroke\n");

            switch (input.trim()) {
                case "1" -> { return Discipline.BUTTERFLY; }
                case "2" -> { return Discipline.CRAWL; }
                case "3" -> { return Discipline.BACK_CRAWL; }
                case "4" -> { return Discipline.BREASTSTROKE; }
                default -> IO.println("Ugyldigt valg");
            }
        }
    }

    public static AgeGroup readAgeGroup() {
        while (true) {
            String input = IO.readln("Hvilken aldersgruppe?\n" +
                    "1. Junior\n" +
                    "2. Senior\n" +
                    "3. Senior+\n");

            switch (input.trim()) {
                case "1" -> { return AgeGroup.JUNIOR; }
                case "2" -> { return AgeGroup.SENIOR; }
                case "3" -> { return AgeGroup.SENIOR_PLUS; }
                default -> IO.println("Ugyldigt valg");
            }
        }
    }
}

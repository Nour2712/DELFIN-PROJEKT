import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SwimTimeTest {

    @Test
    void parse() {
        String text = "2:33.2";
        String[] parts = text.split("[:.]");
        int minutes = Integer.parseInt(parts[0]);
        int seconds = Integer.parseInt(parts[1]);
        int millis = Integer.parseInt(parts[2]);

        SwimTime result = new SwimTime(minutes, seconds, millis);

        assertEquals(new SwimTime(2, 33, 2), result);
    }
    @Test

    void swimParse() {
        SwimTime result = new SwimTime(2, 33, 2);
        assertEquals(SwimTime.parse("2:33.2"), result);
    }

    @Test
    void testToString() {


    }
}
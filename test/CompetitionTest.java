import org.junit.jupiter.api.Test;

import java.time.Duration;
import java.time.LocalDate;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class CompetitionTest {

    private CompetitiveMember createMember(int id) {
        return new CompetitiveMember("Elev", id,"Password1", LocalDate.parse("2010-01-01"), true, 1);
    }

    private Competition createCompetition(ArrayList<CompetitiveMember>competitors) {
        return new Competition("Testkonkurrence", Discipline.CRAWL, AgeGroup.JUNIOR, LocalDate.parse("2026-01-01"), competitors);
    }

    @Test
    void testAddSwimResultForCompetitor() {
        //Arrange
        ArrayList<CompetitiveMember> competitors = new ArrayList<>();
        competitors.add(createMember(1));
        Competition competition = createCompetition(competitors);

        //Act
        SwimResult result = competition.addSwimResult(1, Duration.ofSeconds(70));

        //Assert
        assertNotNull(result);
        assertEquals(1, competition.getPlacementList().size());
        assertEquals(1, result.memberID());
    }

    @Test
    void testRejectSwimResultForNonCompetitor() {
        //Arrange
        ArrayList<CompetitiveMember> competitors = new ArrayList<>();
        competitors.add(createMember(1));
        Competition competition = createCompetition(competitors);

        //Act
        SwimResult result = competition.addSwimResult(2, Duration.ofSeconds(70));

        //Assert
        assertNull(result);
        assertEquals(0, competition.getPlacementList().size());
    }

    @Test
    void testFasterResultReplacesPreviousResult() {
        //Arrange
        ArrayList<CompetitiveMember> competitors = new ArrayList<>();
        competitors.add(createMember(1));
        Competition competition = createCompetition(competitors);
        competition.addSwimResult(1, Duration.ofSeconds(70));

        //Act
        SwimResult fasterResult = competition.addSwimResult(1, Duration.ofSeconds(65));

        //Assert
        assertNotNull(fasterResult);
        assertEquals(1, competition.getPlacementList().size());
        assertEquals(Duration.ofSeconds(65), competition.getPlacementList().get(0).time());
    }

    @Test
    void testSlowerResultDoesNotReplacePreviousResult() {
        //Arrange
        ArrayList<CompetitiveMember> competitors = new ArrayList<>();
        competitors.add(createMember(1));
        Competition competition = createCompetition(competitors);
        competition.addSwimResult(1, Duration.ofSeconds(65));

        //Act
        SwimResult result = competition.addSwimResult(1, Duration.ofSeconds(70));

        //Assert
        assertNull(result);
        assertEquals(1, competition.getPlacementList().size());
        assertEquals(Duration.ofSeconds(65), competition.getPlacementList().get(0).time());
    }

    @Test
    void testPlacementListIsSortedByTime() {
        //Arrange
        ArrayList<CompetitiveMember> competitors = new ArrayList<>();
        competitors.add(createMember(1));
        competitors.add(createMember(2));
        Competition competition = createCompetition(competitors);

        //Act
        competition.addSwimResult(1, Duration.ofSeconds(70));
        competition.addSwimResult(2, Duration.ofSeconds(65));

        //Assert
        assertEquals(2, competition.getPlacementList().size());
        assertEquals(2, competition.getPlacementList().get(0).memberID());
        assertEquals(1, competition.getPlacementList().get(1).memberID());
    }
}
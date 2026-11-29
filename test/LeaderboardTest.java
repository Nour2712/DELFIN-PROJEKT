import org.junit.jupiter.api.Test;

import java.time.Duration;
import java.time.LocalDate;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class LeaderboardTest {

    private SwimResult createResult(int memberID, int seconds) {
        return new SwimResult(memberID, Discipline.CRAWL, Duration.ofSeconds(seconds), LocalDate.parse("2026-01-01"));
    }

    @Test
    void testAddResultForNewMember() {
        //Arrange
        Leaderboard leaderboard = new Leaderboard(new ArrayList<>(), AgeGroup.JUNIOR, Discipline.CRAWL);
        SwimResult result = createResult(1, 70);

        //Act
        boolean added = leaderboard.addSwimResult(result);

        //Assert
        assertTrue(added);
        assertEquals(1, leaderboard.getLeaderboard().size());
        assertEquals(result, leaderboard.getLeaderboard().get(0));
    }

    @Test
    void testReplaceWithFasterResult() {
        //Arrange
        SwimResult oldResult = createResult(1, 70);
        SwimResult fasterResult = createResult(1, 65);
        ArrayList<SwimResult> results = new ArrayList<>();
        results.add(oldResult);
        Leaderboard leaderboard = new Leaderboard(results, AgeGroup.JUNIOR, Discipline.CRAWL);

        //Act
        boolean added = leaderboard.addSwimResult(fasterResult);

        //Assert
        assertTrue(added);
        assertEquals(1, leaderboard.getLeaderboard().size());
        assertEquals(fasterResult, leaderboard.getLeaderboard().get(0));
    }

    @Test
    void testRejectsSlowerResult() {
        //Arrange
        SwimResult oldResult = createResult(1, 65);
        SwimResult slowerResult = createResult(1, 70);
        ArrayList<SwimResult> results = new ArrayList<>();
        results.add(oldResult);
        Leaderboard leaderboard = new Leaderboard(results, AgeGroup.JUNIOR, Discipline.CRAWL);

        //Act
        boolean added = leaderboard.addSwimResult((slowerResult));

        //Assert
        assertFalse(added);
        assertEquals(1, leaderboard.getLeaderboard().size());
        assertEquals(oldResult, leaderboard.getLeaderboard().get(0));
    }

    @Test
    void testSortResultsByTime() {
        //Arrange
        Leaderboard leaderboard = new Leaderboard(new ArrayList<>(), AgeGroup.JUNIOR, Discipline.CRAWL);
        SwimResult slowerResult = createResult(1, 70);
        SwimResult fasterResult = createResult(2, 65);

        //Act
        leaderboard.addSwimResult(slowerResult);
        leaderboard.addSwimResult(fasterResult);

        //Assert
        assertEquals(fasterResult, leaderboard.getLeaderboard().get(0));
        assertEquals(slowerResult, leaderboard.getLeaderboard().get(1));
    }
}
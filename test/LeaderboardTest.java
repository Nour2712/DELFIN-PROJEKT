import org.junit.jupiter.api.Test;

import java.time.Duration;
import java.time.LocalDate;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class LeaderboardTest {

    private SwimResult createResult(int memberID, SwimTime swimTime) {
        return new SwimResult(memberID, Discipline.CRAWL, swimTime, LocalDate.parse("2026-01-01"));
    }

    @Test
    void testAddResultForNewMember() {
        //Arrange
        Leaderboard leaderboard = new Leaderboard(new ArrayList<>(), AgeGroup.JUNIOR, Discipline.CRAWL);
        SwimTime swimTime1 = new SwimTime(1, 10, 0);
        SwimResult result = createResult(1, swimTime1);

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
        SwimTime oldSwimTime = new SwimTime(1, 10, 0);
        SwimTime fastSwimTime = new SwimTime(1, 5, 0);
        SwimResult oldResult = createResult(1, oldSwimTime);
        SwimResult fasterResult = createResult(1, fastSwimTime);
        ArrayList<SwimResult> results = new ArrayList<>();
        results.add(oldResult);
        Leaderboard leaderboard = new Leaderboard(results, AgeGroup.JUNIOR, Discipline.CRAWL);

        //Act
        boolean added = leaderboard.addSwimResult(fasterResult);

        //Assert
        assertFalse(added);
        assertEquals(1, leaderboard.getLeaderboard().size());
        assertEquals(fasterResult, leaderboard.getLeaderboard().get(0));
    }

    @Test
    void testRejectsSlowerResult() {
        //Arrange
        SwimTime oldSwimTime = new SwimTime(1, 10, 0);
        SwimTime fastSwimTime = new SwimTime(1, 5, 0);
        SwimResult oldResult = createResult(1, fastSwimTime);
        SwimResult slowerResult = createResult(1, oldSwimTime);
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
        SwimTime oldSwimTime2 = new SwimTime(1, 10, 0);
        SwimTime fastSwimTime2 = new SwimTime(1, 5, 0);
        Leaderboard leaderboard2 = new Leaderboard(new ArrayList<>(), AgeGroup.JUNIOR, Discipline.CRAWL);
        SwimResult slowerResult2 = createResult(1, oldSwimTime2);
        SwimResult fasterResult2 = createResult(2, fastSwimTime2);

        //Act
        leaderboard2.addSwimResult(slowerResult2);
        leaderboard2.addSwimResult(fasterResult2);

        //Assert
        assertEquals(fasterResult2, leaderboard2.getLeaderboard().get(0));
        assertEquals(slowerResult2, leaderboard2.getLeaderboard().get(1));
    }
}
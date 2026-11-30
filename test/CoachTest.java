import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class CoachTest {


    @Test
    void testAddStudent() {
        //tester at en elev kommer på listen når den bliver tilføjet:
        //Arrange
        Coach coach = new Coach("Test", 1);
        CompetitiveMember student = new CompetitiveMember("Elev", 1, LocalDate.parse("2010-01-01"), true, coach);

        //Act
        boolean result = coach.addStudent(student);

        //Assert
        assertEquals(true, result);
        assertEquals(1, coach.getStudents().size());
    }



    @Test
    void testAddSameStudentTwice() {
        //tester at den samme elev ikke kan tilføjes to gange:
        //Arrange
        Coach coach = new Coach("Test", 2);
        CompetitiveMember student = new CompetitiveMember("Elev", 2, LocalDate.parse("2010-01-01"), true, coach);
        coach.addStudent(student);

        //Act
        boolean result = coach.addStudent(student);

        //Assert
        assertEquals(false, result);
        assertEquals(1, coach.getStudents().size());
    }


    @Test
    void testRemoveStudent() {
        //tester at en elev bliver fjernet fra listen:
        //Arrange
        Coach coach = new Coach("Test", 3);
        CompetitiveMember student = new CompetitiveMember("Elev", 3, LocalDate.parse("2010-01-01"), true, coach);
        coach.addStudent(student);

        //Act
        boolean result = coach.removeStudent(student);

        //Assert
        assertEquals(true, result);
        assertEquals(0, coach.getStudents().size());
    }



}
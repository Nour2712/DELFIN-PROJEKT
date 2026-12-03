import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class CoachTest {


    @Test
    void testAddStudent() {
        //tester at en elev kommer på listen når den bliver tilføjet:
        //Arrange
        Coach coach = new Coach("Test", 1, "Password1");
        ArrayList<Discipline> disciplines = new ArrayList<>();
        disciplines.add(Discipline.CRAWL);
        disciplines.add(Discipline.BACK_CRAWL);
        disciplines.add(Discipline.BUTTERFLY);
        disciplines.add(Discipline.BREASTSTROKE);
        CompetitiveMember student = new CompetitiveMember("Elev", 1,"Password1", LocalDate.parse("2010-01-01"), true, 1, disciplines);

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
        Coach coach = new Coach("Test", 2, "Password2");
        ArrayList<Discipline> disciplines = new ArrayList<>();
        disciplines.add(Discipline.CRAWL);
        disciplines.add(Discipline.BACK_CRAWL);
        disciplines.add(Discipline.BUTTERFLY);
        disciplines.add(Discipline.BREASTSTROKE);
        CompetitiveMember student = new CompetitiveMember("Elev", 2,"Password2", LocalDate.parse("2010-01-01"), true, 2,disciplines);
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
        Coach coach = new Coach("Test", 3, "Password3");
        ArrayList<Discipline> disciplines = new ArrayList<>();
        disciplines.add(Discipline.CRAWL);
        disciplines.add(Discipline.BACK_CRAWL);
        disciplines.add(Discipline.BUTTERFLY);
        disciplines.add(Discipline.BREASTSTROKE);
        CompetitiveMember student = new CompetitiveMember("Elev", 3,"Password", LocalDate.parse("2010-01-01"), true, 3, disciplines);
        coach.addStudent(student);

        //Act
        boolean result = coach.removeStudent(student);

        //Assert
        assertEquals(true, result);
        assertEquals(0, coach.getStudents().size());
    }



}
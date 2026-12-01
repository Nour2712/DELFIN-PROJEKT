import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class PaymentTest {

    //------------------Tester alle udfald af calculateMemberFee()------------------
    @Test
    void testJuniorFee() {
        //tester at et aktivt medlem under 18 år får det rigtige kontingent på 1000kr:
        //Arrange
        Member member = new Member("Test", 1,"Password1", LocalDate.parse("2016-01-01"), true);
        ArrayList<Member> members = new ArrayList<>();
        members.add(member);
        Payment payment = new Payment(members);

        //Act
        int result = payment.calculateMemberFee(member);

        //Assert
        assertEquals(1000, result);

    }


    @Test
    void testSeniorFee() {
        //tester at et aktivt medlem mellem 18 og 60 år skal betale 1600kr:
        //Arrange
        Member member = new Member("Test", 2,"Password2", LocalDate.parse("1996-01-01"), true);
        ArrayList<Member> members = new ArrayList<>();
        members.add(member);
        Payment payment = new Payment(members);

        //Act
        int result = payment.calculateMemberFee(member);

        //Assert
        assertEquals(1600, result);
    }



    @Test
    void testSeniorPlusFee() {
        //tester at aktivt medlem over 60 år skal betale 1200k:
        //Arrange
        Member member = new Member("Test", 3,"Password3", LocalDate.parse("1960-01-01"), true);
        ArrayList<Member> members = new ArrayList<>();
        members.add(member);
        Payment payment = new Payment(members);

        //Act
        int result = payment.calculateMemberFee(member);

        //Assert
        assertEquals(1200, result);
    }


    @Test
    void testPassiveFee() {
        //tester at et passivt medlem skal betale 500kr uanset alder:
        //Arrange
        Member member = new Member("Test", 4,"Password4",  LocalDate.parse("1996-01-01"), false);
        ArrayList<Member> members = new ArrayList<>();
        members.add(member);
        Payment payment = new Payment(members);

        //Act
        int result = payment.calculateMemberFee(member);

        //Assert
        assertEquals(500, result);
    }


    //--------------------------Tester Restance----------------------------

    @Test
    void testPayFee() {
        //tester at restancen falder med det beløb medlemmet betaler:
        //Arrange
        Member member = new Member("Test", 9,"Password6",  LocalDate.parse("1996-01-01"), true);
        ArrayList<Member> members = new ArrayList<>();
        members.add(member);
        Payment payment = new Payment(members);

        //Act
        payment.payFee(9, 100);
        double result = member.getMissingPayments();

        //Assert
        assertEquals(-100.0, result);
    }


}





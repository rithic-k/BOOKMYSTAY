/**
 * Book My Stay Application
 *
 * @author K Rithic Krishna
 * @version 2.0
 */
public class BookMyStayApp {

    public static void main(String[] args) {

        System.out.println("========== Book My Stay App v2.0 ==========");

        Room single = new SingleRoom();
        Room doubleRoom = new DoubleRoom();
        Room suite = new SuiteRoom();

        int singleAvailability = 5;
        int doubleAvailability = 3;
        int suiteAvailability = 2;

        single.displayDetails();
        System.out.println("Available: " + singleAvailability);
        System.out.println();

        doubleRoom.displayDetails();
        System.out.println("Available: " + doubleAvailability);
        System.out.println();

        suite.displayDetails();
        System.out.println("Available: " + suiteAvailability);
    }
}

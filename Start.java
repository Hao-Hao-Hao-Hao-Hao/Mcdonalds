import java.util.Scanner;
public class Start {
    private String wayOfOrder;
    private String name;
    private double cost;
    private boolean code;
    public Start() {
        Scanner scan = new Scanner(System.in);
        System.out.println("It is a sunny Saturday day and you decided to go to McDonald's to get some food.");
        System.out.println("Which way would you like to order?");
        System.out.println("Kiosk");
        System.out.println("Counter Worker");
        wayOfOrder = scan.nextLine().toLowerCase();
        while (!wayOfOrder.equals("counter worker") && !wayOfOrder.equals("kiosk")) {
            System.out.println("Invalid way of ordering!");
            System.out.print("Please enter a valid way of ordering: ");
            wayOfOrder = scan.next().toLowerCase();
        }
        if (wayOfOrder.equals("counter worker")) {
            System.out.println("Not interested by the fancy machines the restaurant set up, you go wait in line to order.");
            System.out.println();
            Cashier cashier = new Cashier();
            cashier();
        } else {
            System.out.println("Seeing the long line to order in the front, you decide to go to one of the kiosk");
            System.out.println();
            kiosk();
        }
    }

    private void code() {
        System.out.println("Please enter ");

    }

    public boolean isCode() {
        return code;
    }
    public void menu() {
        System.out.println("---Extra Value Meals---");
        System.out.println("---Burgers---");
        System.out.println("---Chicken & Fish Sandwiches---");
        System.out.println("---McNuggets---");
        System.out.println("---");
        System.out.println("---");
        System.out.println("---");
        System.out.println("---");
    }
}

import java.util.Scanner;

public class Cashier {
    public Cashier() {
        Scanner scan = new Scanner(System.in);
        Menu menu = new Menu();
        System.out.println("As you wait in line you think about what you're going to order");
        System.out.println("(During any input interaction while ordering you can choose to look at the menu by typing \"menu\")");
        System.out.println("Look at the menu?");
        String response = scan.nextLine().toLowerCase();
        if (response.equals("menu") || response.equals("yes")) {

        } else {
            System.out.println("You decided to not look at the menu");
        }


    }

}

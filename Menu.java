public class Menu {
    private String mostRecent;
    public Menu() {
        mostRecent = "";
    }
    public void menu() {
        System.out.println("---Burgers---");
        System.out.println("---Chicken & Fish Sandwiches---");
        System.out.println("---McNuggets---");
        System.out.println("---Fries---");
        System.out.println("---Sweets & Treats---");
        System.out.println("---Beverages---");
    }
    public String burgers() {
        String item1 = "Big Mac";
        String item2 = "Quarter Pounder with Cheese";
        String item3 = "Double Quarter Pounder with Cheese";
        String item4 = "Quarter Pounder with Cheese Deluxe";
        String item5 = "McDouble";
        String item6 = "Bacon Quarter Pounder with Cheese";
        String item7 = "Cheeseburger";
        return item1 + "\n" + item2 + "\n" + item3 + "\n" + item4 + "\n" + item5 + "\n" + item6 + "\n" + item7;
    }
    public String sandwiches() {
        String item1 = "McCrispy";
        String item2 = "Deluxe McCrispy";
        String item3 = "Spicy McCrispy";
        String item4 = "Spicy Deluxe McCrispy";
        String item5 = "Filet-O-Fish";
        String item6 = "McChicken";
        return item1 + "\n" + item2 + "\n" + item3 + "\n" + item4 + "\n" + item5 + "\n" + item6 + "\n";
    }
    public String mcNuggets() {
        String item1 = "4 Piece Chicken McNuggets";
        String item2 = "6 Piece Chicken McNuggets";
        String item3 = "10 Piece Chicken McNuggets";
        String item4 = "20 Piece Chicken McNuggets";
        return item1 + "\n" + item2 + "\n" + item3 + "\n" + item4;
    }
    public String fries() {
        String item1 = "Small fries";
        System.out.println("Medium fries");
        System.out.println("Large fries");
    }
    public String sweets() {
        System.out.println("Oreo McFlurry");
        System.out.println("Vanilla Cone");
        System.out.println("Baked Apple Pie");
        System.out.println("Chocolate Chip Cookie");
    }
    public String beverages() {
        System.out.println("Coca-Cola");
        System.out.println("Sprite");
        System.out.println("Dr Pepper");
        System.out.println("Fanta");
        System.out.println("Diet Coke");
        System.out.println("Dasani Water");

    }

    public void setMostRecent(String mostRecent) {
        this.mostRecent = mostRecent;
    }
}
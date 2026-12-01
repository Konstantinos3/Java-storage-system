import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Warehouse warehouse = new Warehouse();
        Scanner s = new Scanner(System.in);
        int select = 0;
        String menu = """
            1. Show all products.
            2. Add new food product.
            3. Add new electronic product.
            4. Add new clothing product.
            5. Search product by ID.
            6. Update stock quantity.
            7. Calculate total warehouse value.
            8. Exit.
            """;

        do {
            System.out.println(menu);
            System.out.print("Select an option: ");

            try {
                select = s.nextInt();
                s.nextLine(); // consume leftover newline

                switch (select) {
                    case 1:
                        warehouse.displayDetails();
                        break;
                    case 2:
                        System.out.print("ID: ");
                        int foodId = s.nextInt();
                        s.nextLine();
                        System.out.print("Name: ");
                        String foodName = s.nextLine();
                        System.out.print("Price: ");
                        double foodPrice = s.nextDouble();
                        System.out.print("Stock quantity: ");
                        int foodQty = s.nextInt();
                        s.nextLine();
                        System.out.print("Expiry date: ");
                        String expiry = s.nextLine();
                        warehouse.addProduct(new FoodProduct(foodId, foodName, foodPrice, foodQty, expiry));
                        break;
                    case 3:
                        // adjust to your ElectronicProduct constructor
                        System.out.print("ID: ");
                        int elId = s.nextInt();
                        s.nextLine();
                        System.out.print("Name: ");
                        String elName = s.nextLine();
                        System.out.print("Price: ");
                        double elPrice = s.nextDouble();
                        System.out.print("Stock quantity: ");
                        int elQty = s.nextInt();
                        System.out.print("Warranty (months): ");
                        int warranty = s.nextInt();
                        s.nextLine();
                        warehouse.addProduct(new ElectronicProduct(elId, elName, elPrice, elQty, warranty));
                        break;
                    case 4:
                        System.out.print("ID: ");
                        int clId = s.nextInt();
                        s.nextLine();
                        System.out.print("Name: ");
                        String clName = s.nextLine();
                        System.out.print("Price: ");
                        double clPrice = s.nextDouble();
                        System.out.print("Stock quantity: ");
                        int clQty = s.nextInt();
                        s.nextLine();
                        System.out.print("Size: ");
                        String size = s.nextLine();
                        warehouse.addProduct(new ClothingProduct(clId, clName, clPrice, clQty, size));
                        break;
                    case 5:
                        System.out.print("Product ID: ");
                        int searchId = s.nextInt();
                        s.nextLine();
                        warehouse.searchProductById(searchId);
                        break;
                    case 6:
                        System.out.print("Product ID: ");
                        int updateId = s.nextInt();
                        System.out.print("New stock quantity: ");
                        int newQty = s.nextInt();
                        s.nextLine();
                        warehouse.updateStock(updateId, newQty);
                        break;
                    case 7:
                        System.out.printf("Total warehouse value: %.2f%n",
                                warehouse.calculateTotalValue());
                        break;
                    case 8:
                        System.out.println("Exiting the program.");
                        break;
                    default:
                        System.out.println("Invalid selection. Please try again.");
                }
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a number where one is expected.");
                s.nextLine(); // discard the bad input
                select = 0;   // keep the loop going
            }
        } while (select != 8);

        s.close();
    }
}
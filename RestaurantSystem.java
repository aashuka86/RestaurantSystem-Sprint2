package dec3;
import java.util.Scanner;

public class RestaurantSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] items = {"Burger", "Pizza", "Pasta", "Cold Coffee", "Ice Cream"};
        double[] prices = {120.0, 250.0, 180.0, 80.0, 90.0};
        int[] qty = new int[items.length];

        double discount = 0;
        int choice;

        do {
            System.out.println("\n========== RESTAURANT MANAGEMENT SYSTEM ==========");
            System.out.println("1. Display Food Menu");
            System.out.println("2. Place Food Order");
            System.out.println("3. Calculate Total Bill");
            System.out.println("4. Apply Discount");
            System.out.println("5. Cancel Order");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("\n--- Food Menu ---");
                    for (int i = 0; i < items.length; i++) {
                        System.out.println((i + 1) + ". " + items[i] + " - Rs. " + prices[i]);
                    }
                    break;

                case 2:
                    System.out.print("Enter item number (1-5): ");
                    int itemNo = sc.nextInt();
                    if (itemNo >= 1 && itemNo <= items.length) {
                        System.out.print("Enter quantity: ");
                        int count = sc.nextInt();
                        qty[itemNo - 1] += count;
                        System.out.println(items[itemNo - 1] + " added to order!");
                    } else {
                        System.out.println("Invalid item number!");
                    }
                    break;

                case 3:
                    double total = 0;
                    System.out.println("\n--- Your Bill ---");
                    for (int i = 0; i < items.length; i++) {
                        if (qty[i] > 0) {
                            double cost = qty[i] * prices[i];
                            System.out.println(items[i] + " x " + qty[i] + " = Rs. " + cost);
                            total += cost;
                        }
                    }
                    double discountAmt = (total * discount) / 100;
                    double finalBill = total - discountAmt;

                    System.out.println("Subtotal: Rs. " + total);
                    System.out.println("Discount (" + discount + "%): -Rs. " + discountAmt);
                    System.out.println("Final Bill: Rs. " + finalBill);
                    break;

                case 4:
                    System.out.print("Enter discount percentage: ");
                    discount = sc.nextDouble();
                    System.out.println("Discount of " + discount + "% applied!");
                    break;

                case 5:
                    for (int i = 0; i < qty.length; i++) {
                        qty[i] = 0;
                    }
                    discount = 0;
                    System.out.println("Order canceled!");
                    break;

                case 6:
                    System.out.println("Thank you! Visit again.");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        } while (choice != 6);

        sc.close();
    }
}

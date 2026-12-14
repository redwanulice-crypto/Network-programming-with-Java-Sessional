```java
import java.util.Scanner;

public class RestaurantBill {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int burgerPrice = 150;
        int pizzaPrice = 300;
        int coffeePrice = 80;

        System.out.println("===== RESTAURANT BILL =====");
        System.out.println("Burger  - Tk. 150");
        System.out.println("Pizza   - Tk. 300");
        System.out.println("Coffee  - Tk. 80");

        System.out.print("\nEnter burger quantity: ");
        int burgerQty = sc.nextInt();

        System.out.print("Enter pizza quantity: ");
        int pizzaQty = sc.nextInt();

        System.out.print("Enter coffee quantity: ");
        int coffeeQty = sc.nextInt();

        int burgerTotal = burgerPrice * burgerQty;
        int pizzaTotal = pizzaPrice * pizzaQty;
        int coffeeTotal = coffeePrice * coffeeQty;

        int totalBill = burgerTotal + pizzaTotal + coffeeTotal;

        System.out.println("\n====== FINAL BILL ======");
        System.out.printf("Burger  : Tk. %d%n", burgerTotal);
        System.out.printf("Pizza   : Tk. %d%n", pizzaTotal);
        System.out.printf("Coffee  : Tk. %d%n", coffeeTotal);
        System.out.println("------------------------");
        System.out.printf("Total Bill: Tk. %d%n", totalBill);
        System.out.println("========================");

        sc.close();
    }
}


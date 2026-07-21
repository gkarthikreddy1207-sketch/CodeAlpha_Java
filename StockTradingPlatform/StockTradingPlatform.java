import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class StockTradingPlatform{

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double balance = 100000.0;

        HashMap<String, Double> stockPrices = new HashMap<>();
        stockPrices.put("TCS", 3500.0);
        stockPrices.put("INFY", 1600.0);
        stockPrices.put("WIPRO", 450.0);
        stockPrices.put("HCL", 1200.0);

        HashMap<String, Integer> portfolio = new HashMap<>();

        while (true) {

            System.out.println("\n====== STOCK TRADING PLATFORM ======");
            System.out.println("1. View Stock Prices");
            System.out.println("2. Buy Stock");
            System.out.println("3. Sell Stock");
            System.out.println("4. View Portfolio");
            System.out.println("5. View Balance");
            System.out.println("6. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.println("\nAvailable Stocks:");
                    for (Map.Entry<String, Double> stock : stockPrices.entrySet()) {
                        System.out.println(stock.getKey() + " : ₹" + stock.getValue());
                    }
                    break;

                case 2:

                    System.out.print("Enter Stock Name: ");
                    String buyStock = sc.next().toUpperCase();

                    if (!stockPrices.containsKey(buyStock)) {
                        System.out.println("Stock not found.");
                        break;
                    }

                    System.out.print("Enter Quantity: ");
                    int buyQty = sc.nextInt();

                    double buyCost = stockPrices.get(buyStock) * buyQty;

                    if (buyCost <= balance) {
                        balance -= buyCost;
                        portfolio.put(buyStock,
                                portfolio.getOrDefault(buyStock, 0) + buyQty);

                        System.out.println("Stock Purchased Successfully.");
                    } else {
                        System.out.println("Insufficient Balance.");
                    }

                    break;

                case 3:

                    System.out.print("Enter Stock Name: ");
                    String sellStock = sc.next().toUpperCase();

                    if (!portfolio.containsKey(sellStock)) {
                        System.out.println("You don't own this stock.");
                        break;
                    }

                    System.out.print("Enter Quantity: ");
                    int sellQty = sc.nextInt();

                    int owned = portfolio.get(sellStock);

                    if (sellQty > owned) {
                        System.out.println("Not enough shares.");
                    } else {

                        double sellAmount = stockPrices.get(sellStock) * sellQty;
                        balance += sellAmount;

                        if (owned == sellQty) {
                            portfolio.remove(sellStock);
                        } else {
                            portfolio.put(sellStock, owned - sellQty);
                        }

                        System.out.println("Stock Sold Successfully.");
                    }

                    break;

                case 4:

                    System.out.println("\nYour Portfolio:");

                    if (portfolio.isEmpty()) {
                        System.out.println("No Stocks Purchased.");
                    } else {

                        for (Map.Entry<String, Integer> entry : portfolio.entrySet()) {

                            String stock = entry.getKey();
                            int qty = entry.getValue();
                            double value = qty * stockPrices.get(stock);

                            System.out.println(stock + " -> " + qty +
                                    " Shares | Value = ₹" + value);
                        }
                    }

                    break;

                case 5:

                    System.out.printf("Available Balance: ₹%.2f%n", balance);
                    break;

                case 6:

                    System.out.println("Thank you for using Stock Trading Platform.");
                    sc.close();
                    System.exit(0);

                default:

                    System.out.println("Invalid Choice.");
            }
        }
    }
}
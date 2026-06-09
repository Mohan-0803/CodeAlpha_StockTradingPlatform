import java.util.ArrayList;
import java.util.Scanner;

public class TradingPlatform {

    static ArrayList<Stock> stocks = new ArrayList<>();
    static ArrayList<Portfolio> portfolio = new ArrayList<>();

    static double walletBalance = 50000;

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        stocks.add(new Stock("TCS", 3500));
        stocks.add(new Stock("Infosys", 1600));
        stocks.add(new Stock("Reliance", 2800));

        int choice;

        do {

            System.out.println("\n===== STOCK TRADING PLATFORM =====");
            System.out.println("Wallet Balance: ₹" + walletBalance);
            System.out.println("1. View Stocks");
            System.out.println("2. Buy Stock");
            System.out.println("3. Sell Stock");
            System.out.println("4. View Portfolio");
            System.out.println("5. Exit");
            System.out.print("Enter Choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    viewStocks();
                    break;

                case 2:
                    buyStock(sc);
                    break;

                case 3:
                    sellStock(sc);
                    break;

                case 4:
                    viewPortfolio();
                    break;

                case 5:
                    System.out.println("Thank You!");
                    break;

                default:
                    System.out.println("Invalid Choice!");
            }

        } while (choice != 5);

        sc.close();
    }

    public static void viewStocks() {

        System.out.println("\n===== AVAILABLE STOCKS =====");

        int i = 1;

        for (Stock s : stocks) {

            System.out.println(
                    i + ". " + s.stockName +
                    " | Price: ₹" + s.price
            );

            i++;
        }
    }

    public static void buyStock(Scanner sc) {

        System.out.println("\n===== BUY STOCK =====");

        for (int i = 0; i < stocks.size(); i++) {

            System.out.println(
                    (i + 1) + ". " +
                    stocks.get(i).stockName +
                    " | Price: ₹" +
                    stocks.get(i).price
            );
        }

        System.out.print("Choose Stock Number: ");
        int stockChoice = sc.nextInt();

        if (stockChoice < 1 || stockChoice > stocks.size()) {

            System.out.println("Invalid Stock Choice!");
            return;
        }

        Stock selectedStock = stocks.get(stockChoice - 1);

        System.out.print("Enter Quantity: ");
        int qty = sc.nextInt();

        double totalCost = qty * selectedStock.price;

        if (walletBalance >= totalCost) {

            walletBalance -= totalCost;

            portfolio.add(
                    new Portfolio(
                            selectedStock.stockName,
                            qty
                    )
            );

            System.out.println("\nStock Purchased Successfully!");
            System.out.println("Purchased: " + selectedStock.stockName);
            System.out.println("Quantity: " + qty);
            System.out.println("Total Cost: ₹" + totalCost);

        } else {

            System.out.println("Insufficient Wallet Balance!");
        }
    }

    public static void sellStock(Scanner sc) {

        if (portfolio.isEmpty()) {

            System.out.println("Portfolio Empty!");
            return;
        }

        System.out.println("\n===== SELL STOCK =====");

        for (int i = 0; i < portfolio.size(); i++) {

            System.out.println(
                    (i + 1) + ". " +
                    portfolio.get(i).stockName +
                    " | Quantity: " +
                    portfolio.get(i).quantity
            );
        }

        System.out.print("Choose Stock Number: ");
        int choice = sc.nextInt();

        if (choice < 1 || choice > portfolio.size()) {

            System.out.println("Invalid Choice!");
            return;
        }

        Portfolio p = portfolio.get(choice - 1);

        for (Stock s : stocks) {

            if (s.stockName.equalsIgnoreCase(p.stockName)) {

                walletBalance += p.quantity * s.price;

                portfolio.remove(p);

                System.out.println("Stock Sold Successfully!");
                return;
            }
        }
    }

    public static void viewPortfolio() {

        if (portfolio.isEmpty()) {

            System.out.println("Portfolio Empty!");
            return;
        }

        System.out.println("\n===== MY PORTFOLIO =====");

        for (Portfolio p : portfolio) {

            System.out.println(
                    "Stock: " + p.stockName +
                    " | Quantity: " + p.quantity
            );
        }
    }
}
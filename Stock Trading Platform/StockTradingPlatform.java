// StockTradingPlatform.java
import java.io.*;
import java.util.*;

public class StockTradingPlatform {
    private static final String SAVE = "portfolio.dat";
    private Map<String, Stock> market = new LinkedHashMap<>();
    private Portfolio portfolio;
    private Random rnd = new Random();
    private Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        new StockTradingPlatform().start();
    }

    private void start() {
        initMarket();
        load();
        if (portfolio == null) portfolio = new Portfolio(100000); // initial cash ₹100k
        System.out.println("Welcome to Stock Simulator. Cash: ₹" + portfolio.getCash());
        while (true) {
            tickMarket(); // simulate price changes
            System.out.println("\n--- Menu ---");
            System.out.println("1. Show market");
            System.out.println("2. Buy");
            System.out.println("3. Sell");
            System.out.println("4. Portfolio");
            System.out.println("5. Transactions");
            System.out.println("6. Save & Exit");
            System.out.print("Choice: ");
            String c = sc.nextLine().trim();
            switch (c) {
                case "1": showMarket(); break;
                case "2": buy(); break;
                case "3": sell(); break;
                case "4": showPortfolio(); break;
                case "5": showTransactions(); break;
                case "6": save(); System.out.println("Bye"); return;
                default: System.out.println("Invalid");
            }
        }
    }

    private void initMarket() {
        market.put("TCS", new Stock("TCS", 3500));
        market.put("INFY", new Stock("INFY", 1500));
        market.put("RELI", new Stock("RELI", 2500));
        market.put("HDFCBANK", new Stock("HDFCBANK", 1400));
        market.put("ICICIBANK", new Stock("ICICIBANK", 1000));
    }

    private void tickMarket() {
        // small random walk
        for (Stock s : market.values()) {
            double changePct = (rnd.nextDouble() - 0.5) * 0.04; // +/-2%
            double newP = s.getPrice() * (1 + changePct);
            if (newP < 1) newP = s.getPrice(); // avoid zero
            s.setPrice(Math.round(newP * 100.0) / 100.0);
        }
    }

    private void showMarket() {
        System.out.println("\nMarket:");
        market.values().forEach(System.out::println);
    }

    private void buy() {
        System.out.print("Symbol: ");
        String sym = sc.nextLine().trim().toUpperCase();
        Stock s = market.get(sym);
        if (s == null) { System.out.println("No such stock"); return; }
        System.out.print("Qty: ");
        try {
            int q = Integer.parseInt(sc.nextLine().trim());
            boolean ok = portfolio.buy(sym, q, s.getPrice());
            System.out.println(ok ? "Bought." : "Not enough cash.");
        } catch (Exception e) { System.out.println("Invalid qty"); }
    }

    private void sell() {
        System.out.print("Symbol: ");
        String sym = sc.nextLine().trim().toUpperCase();
        Stock s = market.get(sym);
        if (s == null) { System.out.println("No such stock"); return; }
        System.out.print("Qty: ");
        try {
            int q = Integer.parseInt(sc.nextLine().trim());
            boolean ok = portfolio.sell(sym, q, s.getPrice());
            System.out.println(ok ? "Sold." : "Not enough holdings.");
        } catch (Exception e) { System.out.println("Invalid qty"); }
    }

    private void showPortfolio() {
        System.out.println("\n=== Portfolio ===");
        System.out.println("Cash: ₹" + String.format("%.2f", portfolio.getCash()));
        System.out.println("Holdings:");
        if (portfolio.getHoldings().isEmpty()) System.out.println(" None");
        else portfolio.getHoldings().forEach((sym, qty) -> {
            Stock s = market.get(sym);
            double price = s != null ? s.getPrice() : 0;
            System.out.printf("%s : %d shares @ ₹%.2f -> ₹%.2f\n", sym, qty, price, qty * price);
        });
        System.out.printf("Total value: ₹%.2f\n", portfolio.getPortfolioValue(market));
    }

    private void showTransactions() {
        System.out.println("--- Transactions ---");
        if (portfolio.getHistory().isEmpty()) System.out.println("No trades yet.");
        else portfolio.getHistory().forEach(System.out::println);
    }

    private void save() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(SAVE))) {
            oos.writeObject(portfolio);
            System.out.println("Saved portfolio.");
        } catch (Exception e) { System.out.println("Save failed: " + e.getMessage()); }
    }

    private void load() {
        File f = new File(SAVE);
        if (!f.exists()) return;
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(f))) {
            portfolio = (Portfolio) ois.readObject();
            System.out.println("Loaded portfolio. Cash: ₹" + portfolio.getCash());
        } catch (Exception e) { System.out.println("Load failed: " + e.getMessage()); }
    }
}
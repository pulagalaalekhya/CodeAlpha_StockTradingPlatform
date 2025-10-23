// Portfolio.java
import java.io.Serializable;
import java.util.*;

public class Portfolio implements Serializable {
    private static final long serialVersionUID = 1L;
    private Map<String, Integer> holdings = new HashMap<>();
    private double cash;
    private List<Trade> history = new ArrayList<>();

    public Portfolio(double initialCash) { this.cash = initialCash; }

    public double getCash() { return cash; }
    public Map<String, Integer> getHoldings() { return holdings; }
    public List<Trade> getHistory() { return history; }

    public boolean buy(String symbol, int qty, double price) {
        double cost = qty * price;
        if (cost > cash) return false;
        cash -= cost;
        holdings.put(symbol, holdings.getOrDefault(symbol, 0) + qty);
        history.add(new Trade(Trade.Type.BUY, symbol, qty, price));
        return true;
    }

    public boolean sell(String symbol, int qty, double price) {
        int have = holdings.getOrDefault(symbol, 0);
        if (qty > have) return false;
        holdings.put(symbol, have - qty);
        if (holdings.get(symbol) == 0) holdings.remove(symbol);
        cash += qty * price;
        history.add(new Trade(Trade.Type.SELL, symbol, qty, price));
        return true;
    }

    public double getPortfolioValue(Map<String, Stock> market) {
        double val = cash;
        for (Map.Entry<String, Integer> e : holdings.entrySet()) {
            Stock s = market.get(e.getKey());
            if (s != null) val += e.getValue() * s.getPrice();
        }
        return val;
    }
}
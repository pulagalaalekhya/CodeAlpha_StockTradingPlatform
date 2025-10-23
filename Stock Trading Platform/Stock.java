// Stock.java
import java.io.Serializable;

public class Stock implements Serializable {
    private static final long serialVersionUID = 1L;
    private String symbol;
    private double price;

    public Stock(String symbol, double price) {
        this.symbol = symbol.toUpperCase();
        this.price = price;
    }

    public String getSymbol() { return symbol; }
    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    @Override
    public String toString() {
        return symbol + " : ₹" + String.format("%.2f", price);
    }
}
// Trade.java
import java.io.Serializable;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Trade implements Serializable {
    private static final long serialVersionUID = 1L;
    public enum Type { BUY, SELL }
    private Type type;
    private String symbol;
    private int quantity;
    private double price;
    private LocalDateTime time;

    public Trade(Type type, String symbol, int quantity, double price) {
        this.type = type;
        this.symbol = symbol.toUpperCase();
        this.quantity = quantity;
        this.price = price;
        this.time = LocalDateTime.now();
    }

    public String toString() {
        return String.format("[%s] %s %d %s @ ₹%.2f", time.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm")), type, quantity, symbol, price);
    }
}
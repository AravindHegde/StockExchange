package model;

import java.time.Instant;

public final class Trade {

    private final Instant timestamp;
    private final int quantity;
    private final TradeType tradeType;
    private final double price;

    public Trade(Instant timestamp, int quantity, TradeType tradeType, double price) {
        if (quantity <= 0 || price <= 0) {
            throw new IllegalArgumentException("Quantity and price must be positive");
        }
        this.timestamp = timestamp;
        this.quantity = quantity;
        this.tradeType = tradeType;
        this.price = price;
    }

    public Instant getTimestamp() {
        return timestamp;
    }

    public int getQuantity() {
        return quantity;
    }

    public TradeType getTradeType() {
        return tradeType;
    }

    public double getPrice() {
        return price;
    }
}

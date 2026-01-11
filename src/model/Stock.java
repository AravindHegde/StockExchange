package model;

import java.time.Instant;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public abstract class Stock {

    protected final String symbol;
    protected final StockType type;
    protected final double lastDividend;
    protected final double parValue;

    private final List<Trade> trades = new ArrayList<>();

    protected Stock(String symbol, StockType type, double lastDividend, double parValue) {
        this.symbol = symbol;
        this.type = type;
        this.lastDividend = lastDividend;
        this.parValue = parValue;
    }

    public String getSymbol() {
        return symbol;
    }

    //Based on the StockType, formula varies
    public abstract double calculateDividendYield(double price);

    public double calculatePERatio(double price) {
    	// PE Ratio = Price / Dividend
        double dividend = calculateDividendYield(price) * price;
        return dividend == 0 ? Double.POSITIVE_INFINITY : price / dividend;
    }

    public void recordTrade(int quantity, TradeType tradeType, double price) {
    	// Add the trades to the list
        trades.add(new Trade(Instant.now(), quantity, tradeType, price));
    }

    public double calculateVolumeWeightedStockPrice() {
    	//in Last 5 minutes, compute ==> Sum of (Trade price * quantity) / sum of quantity
    	Instant now = Instant.now();
        Instant fiveMinutesAgo = now.minus(Duration.ofMinutes(5));

        double tradedPriceQuantitySum = 0.0;
        int totalQuantity = 0;

        // Iterate from latest trade → oldest
        for (int i = trades.size() - 1; i >= 0; i--) {
            Trade trade = trades.get(i);

            // Early exit: trades before this are guaranteed to be older
            if (trade.getTimestamp().isBefore(fiveMinutesAgo)) {
                break;
            }

            tradedPriceQuantitySum += trade.getPrice() * trade.getQuantity();
            totalQuantity += trade.getQuantity();
        }

        return totalQuantity == 0 ? 0 : tradedPriceQuantitySum / totalQuantity;
    }
}

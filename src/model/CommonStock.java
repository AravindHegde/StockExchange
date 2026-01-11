package model;

public class CommonStock extends Stock {

    public CommonStock(String symbol, double lastDividend, double parValue) {
        super(symbol, StockType.COMMON, lastDividend, parValue);
    }

    @Override
    public double calculateDividendYield(double price) {
        if (price <= 0) {
            throw new IllegalArgumentException("Price must be positive");
        }
        return lastDividend / price;
    }
}

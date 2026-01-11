package model;

public class PreferredStock extends Stock {

    private final double fixedDividend; // e.g. 2% = 0.02

    public PreferredStock(String symbol, double lastDividend, double fixedDividend, double parValue) {
        super(symbol, StockType.PREFERRED, lastDividend, parValue);
        this.fixedDividend = fixedDividend;
    }

    @Override
    public double calculateDividendYield(double price) {
        if (price <= 0) {
            throw new IllegalArgumentException("Price must be positive");
        }
        return (fixedDividend * parValue) / price;
    }
}

package tests;

import java.util.List;

import model.Stock;

/**
 * Simple test-only data holder.
 * No logic, only references used by tests.
 */
public class TestMarketData {

    public final Stock tea;
    public final Stock pop;
    public final Stock ale;
    public final Stock gin;
    public final Stock joe;
    public final List<Stock> allStocks;

    public TestMarketData(
            Stock tea,
            Stock pop,
            Stock ale,
            Stock gin,
            Stock joe,
            List<Stock> allStocks) {

        this.tea = tea;
        this.pop = pop;
        this.ale = ale;
        this.gin = gin;
        this.joe = joe;
        this.allStocks = allStocks;
    }
}

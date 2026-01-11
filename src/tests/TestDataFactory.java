package tests;

import java.util.Arrays;

import model.CommonStock;
import model.PreferredStock;
import model.Stock;
import model.TradeType;

public final class TestDataFactory {

    private TestDataFactory() {}

    public static TestMarketData createMarketWithTrades() {

        Stock tea = new CommonStock("TEA", 0, 100);
        Stock pop = new CommonStock("POP", 8, 100);
        Stock ale = new CommonStock("ALE", 23, 60);
        Stock gin = new PreferredStock("GIN", 8, 0.02, 100);
        Stock joe = new CommonStock("JOE", 13, 250);

        pop.recordTrade(100, TradeType.BUY, 120);
        pop.recordTrade(50, TradeType.SELL, 121);

        gin.recordTrade(10, TradeType.BUY, 60);
        gin.recordTrade(3, TradeType.SELL, 62);

        return new TestMarketData(
                tea,
                pop,
                ale,
                gin,
                joe,
                Arrays.asList(tea, pop, ale, gin, joe)
        );
    }
}

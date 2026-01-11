package tests;

import static org.junit.Assert.assertEquals;

import java.util.Arrays;
import java.util.List;

import org.junit.Test;

import model.CommonStock;
import model.PreferredStock;
import model.Stock;
import model.TradeType;
import service.StockMarket;

public class StockMarketCalculationTest {

    @Test
    public void shouldCalculateAllValuesAsPerSpecification() {

        Stock tea = new CommonStock("TEA", 0, 100);
        Stock pop = new CommonStock("POP", 8, 100);
        Stock ale = new CommonStock("ALE", 23, 60);
        Stock gin = new PreferredStock("GIN", 8, 0.02, 100);
        Stock joe = new CommonStock("JOE", 13, 250);

        List<Stock> stocks = Arrays.asList(tea, pop, ale, gin, joe);

        pop.recordTrade(100, TradeType.BUY, 120);
        pop.recordTrade(50, TradeType.SELL, 121);

        gin.recordTrade(10, TradeType.BUY, 60);
        gin.recordTrade(3, TradeType.SELL, 62);

        StockMarket market = new StockMarket();

        // POP
        assertEquals(0.0666667, pop.calculateDividendYield(120), 0.0000001);
        assertEquals(15.0, pop.calculatePERatio(120), 0.0001);
        assertEquals(120.3333333, pop.calculateVolumeWeightedStockPrice(), 0.0001);

        // GIN
        assertEquals(0.0333333, gin.calculateDividendYield(60), 0.0000001);
        assertEquals(30.0, gin.calculatePERatio(60), 0.0001);
        assertEquals(60.4615384, gin.calculateVolumeWeightedStockPrice(), 0.0001);

        // GBCE
        assertEquals(85.30, market.calculateGBCEAllShareIndex(stocks), 0.05);
    }

    @Test(expected = IllegalArgumentException.class)
    public void shouldThrowExceptionWhenDividendYieldPriceIsZero() {
        CommonStock pop = new CommonStock("POP", 8, 100);
        pop.calculateDividendYield(0);
    }

    @Test(expected = IllegalArgumentException.class)
    public void shouldThrowExceptionWhenDividendYieldPriceIsNegative() {
        CommonStock pop = new CommonStock("POP", 8, 100);
        pop.calculateDividendYield(-10);
    }

    @Test(expected = IllegalArgumentException.class)
    public void shouldThrowExceptionWhenRecordingTradeWithZeroQuantity() {
        CommonStock pop = new CommonStock("POP", 8, 100);
        pop.recordTrade(0, TradeType.BUY, 100);
    }

    @Test(expected = IllegalArgumentException.class)
    public void shouldThrowExceptionWhenRecordingTradeWithNegativePrice() {
        CommonStock pop = new CommonStock("POP", 8, 100);
        pop.recordTrade(10, TradeType.BUY, -50);
    }

    @Test
    public void shouldReturnInfinityWhenDividendIsZero() {
        CommonStock tea = new CommonStock("TEA", 0, 100);
        assertEquals(Double.POSITIVE_INFINITY, tea.calculatePERatio(100), 0.0);
    }
}

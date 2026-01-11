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
    public void shouldCalculateDividendYield() {
        TestMarketData data = TestDataFactory.createMarketWithTrades();

        assertEquals(0.0666667, data.pop.calculateDividendYield(120), 0.0000001);
        assertEquals(0.0333333, data.gin.calculateDividendYield(60), 0.0000001);
    }

    @Test
    public void shouldCalculatePERatio() {
        TestMarketData data = TestDataFactory.createMarketWithTrades();

        assertEquals(15.0, data.pop.calculatePERatio(120), 0.0001);
        assertEquals(30.0, data.gin.calculatePERatio(60), 0.0001);
    }

    @Test
    public void shouldCalculateVolumeWeightedStockPrice() {
        TestMarketData data = TestDataFactory.createMarketWithTrades();

        assertEquals(120.3333333, data.pop.calculateVolumeWeightedStockPrice(), 0.0001);
        assertEquals(60.4615384, data.gin.calculateVolumeWeightedStockPrice(), 0.0001);
    }

    @Test
    public void shouldCalculateGBCEAllShareIndex() {
        TestMarketData data = TestDataFactory.createMarketWithTrades();

        StockMarket market = new StockMarket();
        assertEquals(85.30, market.calculateGBCEAllShareIndex(data.allStocks), 0.05);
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

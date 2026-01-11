
import model.*;
import service.StockMarket;

import java.util.Arrays;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        Stock tea = new CommonStock("TEA", 0, 100);
        Stock pop = new CommonStock("POP", 8, 100);
        Stock ale = new CommonStock("ALE", 23, 60);
        Stock gin = new PreferredStock("GIN", 8, 0.02, 100);
        Stock joe = new CommonStock("JOE", 13, 250);

        List<Stock> stocks = Arrays.asList(tea, pop, ale, gin, joe);
        
        //Added this example for reference
        pop.recordTrade(100, TradeType.BUY, 120);
        pop.recordTrade(50, TradeType.SELL, 121);
        
        gin.recordTrade(10, TradeType.BUY, 60);
        gin.recordTrade(3, TradeType.SELL, 62);

        System.out.println("Dividend Yield (POP): " + pop.calculateDividendYield(120));
        System.out.println("P/E Ratio (POP): " + pop.calculatePERatio(120));
        System.out.println("VWSP (POP): " + pop.calculateVolumeWeightedStockPrice()); 
        
        System.out.println("Dividend Yield (GIN): " + gin.calculateDividendYield(60));
        System.out.println("P/E Ratio (GIN): " + gin.calculatePERatio(60));
        System.out.println("VWSP (GIN): " + gin.calculateVolumeWeightedStockPrice()); 
        
        StockMarket market = new StockMarket();
        System.out.println("GBCE All Share Index: " + market.calculateGBCEAllShareIndex(stocks));
        
        try {
            pop.calculateDividendYield(0);
        } catch (IllegalArgumentException e) {
            System.out.println("Exception (Dividend Yield with price 0): " + e.getMessage());
        }
        
    }
}

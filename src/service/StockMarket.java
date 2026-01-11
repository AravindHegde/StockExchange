package service;

import model.Stock;
import java.util.Collection;

public class StockMarket {

    public double calculateGBCEAllShareIndex(Collection<Stock> stocks) {
        double product = 1.0;
        int count = 0;

        for (Stock stock : stocks) {
            double price = stock.calculateVolumeWeightedStockPrice();
            if (price > 0) {
                product *= price;
                count++;
            }
        }
        // All Share index = root of() Product of volume weighted stock price 
        return count == 0 ? 0 : Math.pow(product, 1.0 / count);
    }
}

package com.myproject;

import java.util.HashMap;
import java.util.Map;

public class StockRealtimePriceView implements StockViewer {
    private final Map<String, Double> lastPrices = new HashMap<>();

    public StockRealtimePriceView(){
        logRealtimeInfo();
    }

    @Override
    public void onUpdate(StockPrice stockPrice) {
        // TODO: Implement logic to check if price has changed and log it
        String stockCode = stockPrice.getCode();
        double newPrice = stockPrice.getAvgPrice();
        
        Double oldPrice = lastPrices.get(stockCode);

        if (oldPrice == null || oldPrice != newPrice){
            lastPrices.put(stockCode, newPrice);
            Logger.logRealtime(stockCode, newPrice);
        } 
    }

    // Ghi log thông tin giá hiện tại
    private void logRealtimeInfo(){
        for (Map.Entry<String, Double> entry : lastPrices.entrySet()) {
            Logger.logRealtime(entry.getKey(), entry.getValue());
        }
    }
}

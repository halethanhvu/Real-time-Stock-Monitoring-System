package com.myproject;

import java.util.*;

public class StockFeeder {
    private List<Stock> stockList = new ArrayList<>();
    private Map<String, List<StockViewer>> viewers = new HashMap<>();
    private static StockFeeder instance = null;

    // TODO: Implement Singleton pattern
    private StockFeeder() {}

    public static StockFeeder getInstance() {
        // TODO: Implement Singleton logic
        if (instance == null) {
            instance = new StockFeeder();
        }
        return instance;
    }

    public void addStock(Stock stock) {
        // TODO: Implement adding a stock to stockList
        stockList.add(stock);
    }

    public void registerViewer(String code, StockViewer stockViewer) {
        // TODO: Implement registration logic, including checking stock existence
        // Kiểm tra xem mã cổ phiếu có tồn tại hay không
        if (!viewers.containsKey(code)){
            viewers.put(code, new ArrayList<>());
        } 

        // Nếu viewer chưa được đăng ký, thêm vào danh sách
        if (!viewers.get(code).contains(stockViewer)){
            viewers.get(code).add(stockViewer);
        } else {
            Logger.errorRegister(code);
        }
    }    

    public void unregisterViewer(String code, StockViewer stockViewer) {
        // TODO: Implement unregister logic, including error logging
        if (viewers.containsKey(code)){
            List<StockViewer> stockViewers = viewers.get(code);
            if (stockViewers.remove(stockViewer)){
                if (stockViewers.isEmpty()){
                    viewers.remove(code);
                }
            } else {
                Logger.errorUnregister(code);
            }
        } else {
            Logger.errorUnregister(code);
        }
    }

    public void notify(StockPrice stockPrice) {
        // TODO: Implement notifying registered viewers about price updates
        String code = stockPrice.getCode();
        if (viewers.containsKey(code)){
            for (StockViewer viewer : viewers.get(code)){
                viewer.onUpdate(stockPrice);
            }
        }
    }
}

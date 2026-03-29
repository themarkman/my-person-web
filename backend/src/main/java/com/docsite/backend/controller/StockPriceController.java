package com.docsite.backend.controller;

import com.docsite.backend.entity.StockPrice;
import com.docsite.backend.service.StockPriceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/stocks/{stockId}/prices")
public class StockPriceController {

    @Autowired
    private StockPriceService stockPriceService;

    @GetMapping
    public List<StockPrice> getPricesByStockId(@PathVariable Long stockId) {
        return stockPriceService.getPricesByStockId(stockId);
    }

    @GetMapping("/last30days")
    public List<StockPrice> getPricesLast30Days(@PathVariable Long stockId) {
        return stockPriceService.getPricesByStockIdLast30Days(stockId);
    }

    @PostMapping
    public StockPrice createStockPrice(@PathVariable Long stockId, @RequestBody StockPrice stockPrice) {
        stockPrice.setStockId(stockId);
        return stockPriceService.createStockPrice(stockPrice);
    }

    @PostMapping("/batch")
    public List<StockPrice> createStockPricesBatch(@PathVariable Long stockId, @RequestBody List<StockPrice> stockPrices) {
        stockPrices.forEach(price -> price.setStockId(stockId));
        return stockPriceService.createStockPricesBatch(stockPrices);
    }

    @DeleteMapping("/{id}")
    public void deleteStockPrice(@PathVariable Long id) {
        stockPriceService.deleteStockPrice(id);
    }
}

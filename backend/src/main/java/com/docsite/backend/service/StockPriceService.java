package com.docsite.backend.service;

import com.docsite.backend.entity.StockPrice;
import com.docsite.backend.repository.StockPriceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class StockPriceService {

    @Autowired
    private StockPriceRepository stockPriceRepository;

    public List<StockPrice> getPricesByStockId(Long stockId) {
        return stockPriceRepository.findByStockIdOrderByDateDesc(stockId);
    }

    public List<StockPrice> getPricesByStockIdLast30Days(Long stockId) {
        LocalDate endDate = LocalDate.now();
        LocalDate startDate = endDate.minusDays(30);
        return stockPriceRepository.findByStockIdAndDateBetweenOrderByDateAsc(stockId, startDate, endDate);
    }

    public StockPrice createStockPrice(StockPrice stockPrice) {
        return stockPriceRepository.save(stockPrice);
    }

    public List<StockPrice> createStockPricesBatch(List<StockPrice> stockPrices) {
        return stockPriceRepository.saveAll(stockPrices);
    }

    public void deleteStockPrice(Long id) {
        stockPriceRepository.deleteById(id);
    }
}

package com.docsite.backend.service;

import com.docsite.backend.entity.StockAnalysis;
import com.docsite.backend.repository.StockAnalysisRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class StockAnalysisService {

    @Autowired
    private StockAnalysisRepository stockAnalysisRepository;

    public List<StockAnalysis> getAnalysesByStockId(Long stockId) {
        return stockAnalysisRepository.findByStockIdOrderByDateDesc(stockId);
    }

    public StockAnalysis getAnalysisByStockIdAndDate(Long stockId, LocalDate date) {
        return stockAnalysisRepository.findByStockIdAndDate(stockId, date);
    }

    public StockAnalysis createStockAnalysis(StockAnalysis stockAnalysis) {
        return stockAnalysisRepository.save(stockAnalysis);
    }

    public List<StockAnalysis> createStockAnalysesBatch(List<StockAnalysis> stockAnalyses) {
        return stockAnalysisRepository.saveAll(stockAnalyses);
    }

    public StockAnalysis updateStockAnalysis(Long id, StockAnalysis stockAnalysis) {
        StockAnalysis existingAnalysis = stockAnalysisRepository.findById(id).orElse(null);
        if (existingAnalysis != null) {
            existingAnalysis.setAnalysis(stockAnalysis.getAnalysis());
            return stockAnalysisRepository.save(existingAnalysis);
        }
        return null;
    }

    public void deleteStockAnalysis(Long id) {
        stockAnalysisRepository.deleteById(id);
    }
}

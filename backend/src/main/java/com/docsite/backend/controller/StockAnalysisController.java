package com.docsite.backend.controller;

import com.docsite.backend.entity.StockAnalysis;
import com.docsite.backend.service.StockAnalysisService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/stocks/{stockId}/analyses")
public class StockAnalysisController {

    @Autowired
    private StockAnalysisService stockAnalysisService;

    @GetMapping
    public List<StockAnalysis> getAnalysesByStockId(@PathVariable Long stockId) {
        return stockAnalysisService.getAnalysesByStockId(stockId);
    }

    @GetMapping("/date/{date}")
    public StockAnalysis getAnalysisByDate(
            @PathVariable Long stockId,
            @PathVariable @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date) {
        return stockAnalysisService.getAnalysisByStockIdAndDate(stockId, date);
    }

    @PostMapping
    public StockAnalysis createStockAnalysis(@PathVariable Long stockId, @RequestBody StockAnalysis stockAnalysis) {
        stockAnalysis.setStockId(stockId);
        return stockAnalysisService.createStockAnalysis(stockAnalysis);
    }

    @PostMapping("/batch")
    public List<StockAnalysis> createStockAnalysesBatch(@PathVariable Long stockId, @RequestBody List<StockAnalysis> stockAnalyses) {
        stockAnalyses.forEach(analysis -> analysis.setStockId(stockId));
        return stockAnalysisService.createStockAnalysesBatch(stockAnalyses);
    }

    @PutMapping("/{id}")
    public StockAnalysis updateStockAnalysis(@PathVariable Long id, @RequestBody StockAnalysis stockAnalysis) {
        return stockAnalysisService.updateStockAnalysis(id, stockAnalysis);
    }

    @DeleteMapping("/{id}")
    public void deleteStockAnalysis(@PathVariable Long id) {
        stockAnalysisService.deleteStockAnalysis(id);
    }
}

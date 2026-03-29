package com.docsite.backend.repository;

import com.docsite.backend.entity.StockAnalysis;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface StockAnalysisRepository extends JpaRepository<StockAnalysis, Long> {
    List<StockAnalysis> findByStockIdOrderByDateDesc(Long stockId);
    StockAnalysis findByStockIdAndDate(Long stockId, LocalDate date);
}

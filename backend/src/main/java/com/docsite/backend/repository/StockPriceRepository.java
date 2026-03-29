package com.docsite.backend.repository;

import com.docsite.backend.entity.StockPrice;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface StockPriceRepository extends JpaRepository<StockPrice, Long> {
    List<StockPrice> findByStockIdOrderByDateDesc(Long stockId);
    List<StockPrice> findByStockIdAndDateBetweenOrderByDateAsc(Long stockId, LocalDate startDate, LocalDate endDate);
}

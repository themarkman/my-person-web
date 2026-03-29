package com.docsite.backend.entity;

import javax.persistence.*;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@Entity
@Table(name = "stock_prices")
public class StockPrice {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long stockId; // 关联的股票ID

    @Column(nullable = false)
    private LocalDate date; // 日期

    @Column(precision = 10, scale = 2)
    private BigDecimal openPrice; // 开盘价

    @Column(precision = 10, scale = 2)
    private BigDecimal closePrice; // 收盘价

    @Column(precision = 10, scale = 2)
    private BigDecimal highPrice; // 最高价

    @Column(precision = 10, scale = 2)
    private BigDecimal lowPrice; // 最低价

    @Column(precision = 10, scale = 2)
    private BigDecimal changeAmount; // 涨跌额

    @Column(precision = 5, scale = 2)
    private BigDecimal changePercent; // 涨跌幅

    private Long volume; // 成交量
}

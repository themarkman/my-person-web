package com.docsite.backend.entity;

import javax.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Data
@Entity
@Table(name = "stock_analyses")
public class StockAnalysis {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Long stockId; // 关联的股票ID

    @Column(nullable = false)
    private LocalDate date; // 日期

    @Column(nullable = false)
    private String title; // 标题

    @Column(columnDefinition = "TEXT")
    private String trendData; // 趋势数据列表 (JSON格式存储)

    @Column(columnDefinition = "TEXT")
    private String analysis; // 涨跌详细分析
}

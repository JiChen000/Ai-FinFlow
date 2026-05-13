package com.itgreenhand.dto;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class BillAnalysisResult {
    private BigDecimal amount;   // 金额
    private String category;     // 分类：如 餐饮、交通、购物
    private String note;         // 备注：如 二食堂午饭
    private String date;         // 日期：格式 yyyy-MM-dd
}
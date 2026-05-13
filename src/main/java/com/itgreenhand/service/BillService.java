package com.itgreenhand.service;

import com.itgreenhand.entity.Bill;
import com.baomidou.mybatisplus.extension.service.IService;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

public interface BillService extends IService<Bill> {
    /**
     * 调用 AI 解析自然语言并保存账单
     */
    Bill analyzeAndSave(String rawText);

    /**
     * 获取指定月份的总支出
     * @param month 格式：yyyy-MM
     */
    BigDecimal getTotalAmountByMonth(String month);

    /*
    * 按月统计
    * */
    List<Map<String, Object>> getCategoryStat(String month);

    //年度统计
    List<Map<String, Object>> getYearStat(String year);
}
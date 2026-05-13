package com.itgreenhand.controller;

import com.itgreenhand.common.Result;
import com.itgreenhand.entity.Bill;
import com.itgreenhand.service.BillService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/bill")
public class BillController {

    @Autowired
    private BillService billService;

    @PostMapping("/ai")
    public Result<Bill> addAiBill(@RequestParam String rawText) {
        try {
            Bill bill = billService.analyzeAndSave(rawText);
            return Result.success(bill); // 包装成功结果
        } catch (Exception e) {
            return Result.error("AI 记账失败：" + e.getMessage()); // 包装错误信息
        }
    }

    @GetMapping("/all")
    public Result<List<Bill>> getAll() {
        return Result.success(billService.list());
    }

    /**
     * 统计指定月份的总金额
     * 测试地址：http://localhost:8080/api/bill/stat?month=2026-05
     */
    @GetMapping("/stat")
    public Result<BigDecimal> getMonthStat(@RequestParam String month) {
        BigDecimal total = billService.getTotalAmountByMonth(month);
        // 如果该月没账单，total 为 null，我们处理一下返回 0
        return Result.success(total != null ? total : BigDecimal.ZERO);
    }

    /**
     * 获取分类统计数据
     * 测试地址：http://localhost:8080/api/bill/category-stat?month=2026-05
     */
    @GetMapping("/category-stat")
    public Result<List<Map<String, Object>>> getCategoryStat(@RequestParam String month) {
        return Result.success(billService.getCategoryStat(month));
    }

    /**
     * 年度统计接口
     * 测试：http://localhost:8080/api/bill/year-stat?year=2026
     */
    @GetMapping("/year-stat")
    public Result<List<Map<String, Object>>> getYearStat(@RequestParam String year) {
        return Result.success(billService.getYearStat(year));
    }

    /**
     * 删除账单接口
     */
    @DeleteMapping("/{id}")
    public Result<Boolean> deleteBill(@PathVariable Long id) {
        boolean removed = billService.removeById(id);
        return removed ? Result.success(true) : Result.error("删除失败，账单可能不存在");
    }
}
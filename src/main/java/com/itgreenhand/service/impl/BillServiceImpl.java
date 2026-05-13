package com.itgreenhand.service.impl;

import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.itgreenhand.dto.BillAnalysisResult;
import com.itgreenhand.entity.Bill;
import com.itgreenhand.mapper.BillMapper;
import com.itgreenhand.service.BillService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.*;

@Service
public class BillServiceImpl extends ServiceImpl<BillMapper, Bill> implements BillService {

    @Value("${ai.api.base-url}")
    private String baseUrl;

    @Value("${ai.api.api-key}")
    private String apiKey;

    @Value("${ai.api.model}")
    private String modelName;

    private final RestTemplate restTemplate = new RestTemplate();
    private final ObjectMapper objectMapper = new ObjectMapper(); // 用于解析 JSON 字符串

    @Override
    public Bill analyzeAndSave(String rawText) {
        // 获取当前北京时间（日期部分）
        String currentDate = LocalDate.now().toString();

        // 1. 构造 Prompt：明确告诉 AI 今天的日期是什么

        String systemPrompt = "你是一个专业记账助手。请从文字中提取：金额(amount)、分类(category)、备注(note)、日期(date)。" +
                "【约束条件】：\n" +
                "1. 今天的日期是 " + currentDate + "。如果用户说“今天”，请使用这个日期；" +
                "如果用户说“昨天”，请基于此日期减一天；如果没有指明时间，默认使用此日期。\n" +
                "2. 分类必须且只能从以下列表中选择：[餐饮, 交通, 购物, 娱乐, 医疗, 其他]。\n" +
                "3. 必须只返回标准的 JSON 格式，不要有任何 Markdown 代码块标签或解释。";

        // 2. 构造请求
        Map<String, Object> requestBody = new HashMap<>();
        requestBody.put("model", modelName);
        requestBody.put("messages", Arrays.asList(
                Map.of("role", "system", "content", systemPrompt),
                Map.of("role", "user", "content", rawText)
        ));
        requestBody.put("temperature", 0.1);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        headers.setBearerAuth(apiKey);

        try {
            // 3. 调用 API
            HttpEntity<Map<String, Object>> entity = new HttpEntity<>(requestBody, headers);
            ResponseEntity<Map> response = restTemplate.postForEntity(baseUrl + "/chat/completions", entity, Map.class);

            // 4. 解析 AI 返回的 Content (它是字符串形式的 JSON)
            List<Map> choices = (List<Map>) response.getBody().get("choices");
            String content = (String) ((Map) choices.get(0).get("message")).get("content");

            // 增加这一行，清理掉 AI 偶尔返回的 Markdown 标记，防止ai抽风
            content = content.replace("```json", "").replace("```", "").trim();

            // 将字符串转为 DTO 对象
            BillAnalysisResult result = objectMapper.readValue(content, BillAnalysisResult.class);

            // 5. 存入数据库
            Bill bill = new Bill();
            bill.setRawText(rawText);
            bill.setAmount(result.getAmount());
            bill.setCategory(result.getCategory());
            bill.setNote(result.getNote());
            bill.setBillDate(LocalDate.parse(result.getDate()));

            this.save(bill);
            return bill;
        } catch (Exception e) {
            e.printStackTrace();
            throw new RuntimeException("AI 记账失败：" + e.getMessage());
        }
    }

    @Override
    public BigDecimal getTotalAmountByMonth(String month) {
        // 直接调用刚才在 Mapper 里写的 @Select 语句
        return baseMapper.selectTotalAmountByMonth(month);
    }

    @Override
    public List<Map<String, Object>> getCategoryStat(String month) {
        return baseMapper.selectCategoryStat(month);
    }

    @Override
    public List<Map<String, Object>> getYearStat(String year) {
        return baseMapper.selectYearStat(year);
    }
}
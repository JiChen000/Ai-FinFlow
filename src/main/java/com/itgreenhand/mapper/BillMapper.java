package com.itgreenhand.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.itgreenhand.entity.Bill;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@Mapper
public interface BillMapper extends BaseMapper<Bill> {
    //全量：获取全部数据
    @Select("SELECT SUM(amount) FROM t_bill WHERE DATE_FORMAT(bill_date, '%Y-%m') = #{month}")
    BigDecimal selectTotalAmountByMonth(@Param("month") String month);

    // 月度统计：按月份分组汇总
    @Select("SELECT category, SUM(amount) as totalAmount " +
            "FROM t_bill " +
            "WHERE DATE_FORMAT(bill_date, '%Y-%m') = #{month} " +
            "GROUP BY category")
    List<Map<String, Object>> selectCategoryStat(@Param("month") String month);

    // 年度统计：按年份分组汇总
    @Select("SELECT category, SUM(amount) as totalAmount " +
            "FROM t_bill " +
            "WHERE DATE_FORMAT(bill_date, '%Y') = #{year} " +
            "GROUP BY category")
    List<Map<String, Object>> selectYearStat(@Param("year") String year);
}
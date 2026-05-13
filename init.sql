-- 1. 创建数据库 (如果不存在)
CREATE DATABASE IF NOT EXISTS ai_finflow_db CHARACTER SET utf8mb4;

USE ai_finflow_db;

-- 2. 创建账单表
CREATE TABLE `t_bill` (
                          `id` BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键ID',
                          `amount` DECIMAL(10, 2) NOT NULL COMMENT '账单金额',
                          `category` VARCHAR(50) NOT NULL COMMENT '消费分类',
                          `bill_date` DATE NOT NULL COMMENT '账单发生的日期',
                          `note` VARCHAR(255) DEFAULT NULL COMMENT '备注信息',
                          `raw_text` TEXT DEFAULT NULL COMMENT '用户输入的原始文本',
                          `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '入库时间',
                          `update_time` DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '最后更新时间',
                          PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='智能账单明细表';

-- 3. 插入一条测试数据，确认结构正常
INSERT INTO t_bill (amount, category, bill_date, note, raw_text)
VALUES (15.00, '餐饮', '2026-05-12', '二食堂盖饭', '今天中午在二食堂吃盖饭花了15块钱');
-- =====================================================
-- 学生管理系统建表脚本（数据库名：MySQL2610）
-- 注意：MySQL 中库名/表名含数字时建议用反引号包裹
-- =====================================================

-- 1. 创建数据库（如果不存在）
CREATE DATABASE IF NOT EXISTS `MySQL2610` DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

-- 2. 切换到目标数据库
USE `MySQL2610`;

-- 3. 删除旧表（如果存在）
DROP TABLE IF EXISTS `student`;

-- 4. 创建学生表
CREATE TABLE `student` (
    `id`           BIGINT      NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    `student_name` VARCHAR(50) NOT NULL               COMMENT '学生姓名',
    `student_no`   VARCHAR(30) NOT NULL               COMMENT '学号',
    `age`          INT         DEFAULT NULL           COMMENT '年龄',
    `gender`       VARCHAR(10) DEFAULT NULL           COMMENT '性别',
    `major`        VARCHAR(50) DEFAULT NULL           COMMENT '专业',
    `create_time`  DATETIME    DEFAULT NULL           COMMENT '创建时间',
    `update_time`  DATETIME    DEFAULT NULL           COMMENT '更新时间',
    PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='学生信息表';

-- 5. 初始化测试数据
INSERT INTO `student` (`student_name`, `student_no`, `age`, `gender`, `major`, `create_time`, `update_time`) VALUES
('张三', '2024001', 20, '男', '计算机科学', NOW(), NOW()),
('李四', '2024002', 21, '女', '软件工程', NOW(), NOW()),
('王五', '2024003', 19, '男', '人工智能', NOW(), NOW()),
('赵六', '2024004', 22, '女', '数据科学', NOW(), NOW());
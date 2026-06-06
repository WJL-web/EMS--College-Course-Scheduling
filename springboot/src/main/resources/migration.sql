-- ============================================================
-- NEWEMSCCS 三端架构迁移脚本
-- 版本: v2 (新增学生端+辅助模块)
-- 说明：保留所有v1表结构不变，新增表+字段扩展
-- ============================================================

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

USE `newemscss`;

-- ============================================================
-- 1. 扩展 course 表：标记主干课程+最低职称要求
-- ============================================================
ALTER TABLE `course`
  ADD COLUMN `is_core` TINYINT DEFAULT 0 COMMENT '是否主干课程 0-否 1-是' AFTER `course_type`,
  ADD COLUMN `required_title_level` INT DEFAULT NULL COMMENT '主讲最低职称等级要求' AFTER `is_core`;

-- ============================================================
-- 2. 扩展 teaching_rule 表：新增灵活配置字段
-- ============================================================
ALTER TABLE `teaching_rule`
  ADD COLUMN `config_json` VARCHAR(500) DEFAULT NULL COMMENT '灵活配置项(JSON)' AFTER `description`;

-- ============================================================
-- 3. student 学生表（NEW）
-- ============================================================
DROP TABLE IF EXISTS `student`;
CREATE TABLE `student` (
  `id`          BIGINT        NOT NULL AUTO_INCREMENT COMMENT '主键',
  `user_id`     BIGINT        NOT NULL                COMMENT '关联用户 逻辑外键: sys_user.id',
  `student_no`  VARCHAR(50)   NOT NULL                COMMENT '学号',
  `class_id`    BIGINT        DEFAULT NULL            COMMENT '班级 逻辑外键: class.id',
  `college_id`  BIGINT        DEFAULT NULL            COMMENT '学院 逻辑外键: college.id',
  `grade`       VARCHAR(20)   DEFAULT NULL            COMMENT '年级',
  `status`      TINYINT       DEFAULT 1               COMMENT '状态 0-禁用 1-正常',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_student_no` (`student_no`),
  UNIQUE KEY `uk_user_id` (`user_id`),
  KEY `idx_class_id` (`class_id`),
  KEY `idx_college_id` (`college_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='学生表';

-- ============================================================
-- 4. notice 公告表（NEW）
-- ============================================================
DROP TABLE IF EXISTS `notice`;
CREATE TABLE `notice` (
  `id`            BIGINT        NOT NULL AUTO_INCREMENT COMMENT '主键',
  `title`         VARCHAR(200)  NOT NULL                COMMENT '公告标题',
  `content`       TEXT          DEFAULT NULL            COMMENT '公告内容',
  `type`          VARCHAR(20)   DEFAULT 'SYSTEM'        COMMENT '类型 SYSTEM-系统 COLLEGE-学院 DEPT-部门',
  `target_role`   VARCHAR(50)   DEFAULT 'ALL'           COMMENT '目标角色 ALL-全部 ADMIN-管理端 TEACHER-教师 STUDENT-学生',
  `publisher_id`  BIGINT        DEFAULT NULL            COMMENT '发布人 逻辑外键: sys_user.id',
  `publish_time`  DATETIME      DEFAULT NULL            COMMENT '发布时间',
  `create_time`   DATETIME      DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`id`),
  KEY `idx_target_role` (`target_role`),
  KEY `idx_publish_time` (`publish_time`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='公告表';

-- ============================================================
-- 5. exam_plan 考试安排表（NEW）
-- ============================================================
DROP TABLE IF EXISTS `exam_plan`;
CREATE TABLE `exam_plan` (
  `id`              BIGINT        NOT NULL AUTO_INCREMENT COMMENT '主键',
  `semester`        VARCHAR(20)   NOT NULL                COMMENT '学期',
  `course_id`       BIGINT        NOT NULL                COMMENT '课程 逻辑外键: course.id',
  `class_id`        BIGINT        NOT NULL                COMMENT '班级 逻辑外键: class.id',
  `exam_date`       DATE          DEFAULT NULL            COMMENT '考试日期',
  `start_time`      TIME          DEFAULT NULL            COMMENT '开始时间',
  `end_time`        TIME          DEFAULT NULL            COMMENT '结束时间',
  `room`            VARCHAR(100)  DEFAULT NULL            COMMENT '考试地点',
  `invigilator_id`  BIGINT        DEFAULT NULL            COMMENT '监考教师 逻辑外键: teacher.id',
  `status`          TINYINT       DEFAULT 0               COMMENT '状态 0-未发布 1-已发布',
  `create_time`     DATETIME      DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`id`),
  KEY `idx_semester` (`semester`),
  KEY `idx_course_id` (`course_id`),
  KEY `idx_class_id` (`class_id`),
  KEY `idx_invigilator_id` (`invigilator_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='考试安排表';

-- ============================================================
-- 6. room_plan 教室安排表（NEW）
-- ============================================================
DROP TABLE IF EXISTS `room_plan`;
CREATE TABLE `room_plan` (
  `id`          BIGINT        NOT NULL AUTO_INCREMENT COMMENT '主键',
  `semester`    VARCHAR(20)   NOT NULL                COMMENT '学期',
  `room_name`   VARCHAR(100)  NOT NULL                COMMENT '教室名称',
  `capacity`    INT           DEFAULT NULL            COMMENT '容量',
  `weekday`     TINYINT       DEFAULT NULL            COMMENT '星期',
  `section_no`  TINYINT       DEFAULT NULL            COMMENT '节次',
  `course_id`   BIGINT        DEFAULT NULL            COMMENT '课程 逻辑外键: course.id',
  `class_id`    BIGINT        DEFAULT NULL            COMMENT '班级 逻辑外键: class.id',
  `status`      TINYINT       DEFAULT 0               COMMENT '状态 0-空闲 1-已占用',
  `create_time` DATETIME      DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`id`),
  KEY `idx_semester` (`semester`),
  KEY `idx_room_name` (`room_name`),
  KEY `idx_status` (`status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='教室安排表';

-- ============================================================
-- 7. task_pool 任务池表（NEW）
-- ============================================================
DROP TABLE IF EXISTS `task_pool`;
CREATE TABLE `task_pool` (
  `id`                   BIGINT        NOT NULL AUTO_INCREMENT COMMENT '主键',
  `semester`             VARCHAR(20)   NOT NULL                COMMENT '学期',
  `course_id`            BIGINT        NOT NULL                COMMENT '课程 逻辑外键: course.id',
  `class_id`             BIGINT        NOT NULL                COMMENT '班级 逻辑外键: class.id',
  `total_hours`          INT           DEFAULT NULL            COMMENT '总学时',
  `weekly_hours`         INT           DEFAULT NULL            COMMENT '周学时',
  `required_title_level` INT           DEFAULT NULL            COMMENT '最低职称要求',
  `status`               TINYINT       DEFAULT 0               COMMENT '状态 0-待分配 1-已分配 2-已完成',
  `assigned_teacher_id`  BIGINT        DEFAULT NULL            COMMENT '已分配教师 逻辑外键: teacher.id',
  `create_time`          DATETIME      DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`id`),
  KEY `idx_semester` (`semester`),
  KEY `idx_status` (`status`),
  KEY `idx_assigned_teacher` (`assigned_teacher_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='任务池表';

-- ============================================================
-- 8. 新增角色：学生 STUDENT
-- ============================================================
INSERT IGNORE INTO `sys_role` (`role_name`, `role_code`) VALUES ('学生', 'STUDENT');

-- ============================================================
-- 9. 新增学生测试用户（学号前缀 S）
-- ============================================================
INSERT IGNORE INTO `sys_user` (username, password, real_name, phone, email, status) VALUES
('S001', '$2a$10$ZcUX9w8JzHhy4K45G7tN/.', '张三', '13800000101', 's001@student.com', 1),
('S002', '$2a$10$ZcUX9w8JzHhy4K45G7tN/.', '李四', '13800000102', 's002@student.com', 1),
('S003', '$2a$10$ZcUX9w8JzHhy4K45G7tN/.', '王五', '13800000103', 's003@student.com', 1),
('S004', '$2a$10$ZcUX9w8JzHhy4K45G7tN/.', '赵六', '13800000104', 's004@student.com', 1),
('S005', '$2a$10$ZcUX9w8JzHhy4K45G7tN/.', '孙七', '13800000105', 's005@student.com', 1),
('S006', '$2a$10$ZcUX9w8JzHhy4K45G7tN/.', '周八', '13800000106', 's006@student.com', 1);

-- 学生角色关联 (user_id 11-16 are new students if starting from clean DB)
-- Use subquery for safety
INSERT IGNORE INTO `sys_user_role` (user_id, role_id)
SELECT u.id, r.id FROM sys_user u, sys_role r
WHERE u.username IN ('S001','S002','S003','S004','S005','S006')
AND r.role_code = 'STUDENT';

-- 学生详细信息
INSERT IGNORE INTO `student` (user_id, student_no, class_id, college_id, grade)
SELECT u.id, u.username, c.id, col.id, '2022'
FROM sys_user u
CROSS JOIN (SELECT id FROM class WHERE class_name='软件工程2201' LIMIT 1) c
CROSS JOIN (SELECT id FROM college WHERE name='信息工程学院' LIMIT 1) col
WHERE u.username = 'S001';

INSERT IGNORE INTO `student` (user_id, student_no, class_id, college_id, grade)
SELECT u.id, u.username, c.id, col.id, '2022'
FROM sys_user u
CROSS JOIN (SELECT id FROM class WHERE class_name='软件工程2202' LIMIT 1) c
CROSS JOIN (SELECT id FROM college WHERE name='信息工程学院' LIMIT 1) col
WHERE u.username = 'S002';

INSERT IGNORE INTO `student` (user_id, student_no, class_id, college_id, grade)
SELECT u.id, u.username, c.id, col.id, '2022'
FROM sys_user u
CROSS JOIN (SELECT id FROM class WHERE class_name='计算机2201' LIMIT 1) c
CROSS JOIN (SELECT id FROM college WHERE name='信息工程学院' LIMIT 1) col
WHERE u.username = 'S003';

INSERT IGNORE INTO `student` (user_id, student_no, class_id, college_id, grade)
SELECT u.id, u.username, c.id, col.id, '2022'
FROM sys_user u
CROSS JOIN (SELECT id FROM class WHERE class_name='会计2201' LIMIT 1) c
CROSS JOIN (SELECT id FROM college WHERE name='商学院' LIMIT 1) col
WHERE u.username = 'S004';

INSERT IGNORE INTO `student` (user_id, student_no, class_id, college_id, grade)
SELECT u.id, u.username, c.id, col.id, '2022'
FROM sys_user u
CROSS JOIN (SELECT id FROM class WHERE class_name='市营2201' LIMIT 1) c
CROSS JOIN (SELECT id FROM college WHERE name='商学院' LIMIT 1) col
WHERE u.username = 'S005';

INSERT IGNORE INTO `student` (user_id, student_no, class_id, college_id, grade)
SELECT u.id, u.username, c.id, col.id, '2022'
FROM sys_user u
CROSS JOIN (SELECT id FROM class WHERE class_name='英语2201' LIMIT 1) c
CROSS JOIN (SELECT id FROM college WHERE name='外国语学院' LIMIT 1) col
WHERE u.username = 'S006';

-- ============================================================
-- 10. 测试公告数据
-- ============================================================
INSERT IGNORE INTO `notice` (title, content, type, target_role, publisher_id, publish_time) VALUES
('系统上线通知', 'NEWEMSCCS 三端教务管理系统已正式上线，欢迎使用！', 'SYSTEM', 'ALL', 1, NOW()),
('2025-2026学年第一学期排课通知', '请各学院按时完成教学计划制定和教师申报工作。', 'SYSTEM', 'TEACHER', 1, NOW()),
('考试安排通知', '本学期期末考试将于第18周进行，请同学们做好准备。', 'SYSTEM', 'STUDENT', 1, NOW());

-- ============================================================
-- 11. 为现有课程补充 is_core 标记
-- ============================================================
UPDATE `course` SET is_core = 1, required_title_level = 3 WHERE course_code IN ('CS1002', 'AC3001', 'CS1003');
UPDATE `course` SET is_core = 0, required_title_level = 2 WHERE course_code IN ('CS1001', 'CS2001', 'MK3001', 'EN4001', 'EN4002');

-- ============================================================
-- 12. 补充教学规则配置
-- ============================================================
INSERT IGNORE INTO `teaching_rule` (rule_name, rule_type, rule_value, enabled, description) VALUES
('主讲课程数量上限', 'MAX_COURSE_LIMIT', '2', 1, '每位教师每学期主讲课程不超过2门'),
('中层干部周学时上限', 'LEADER_HOUR_LIMIT', '4', 1, '中层干部每周主讲学时不超过4学时'),
('事故教师禁止主讲', 'ACCIDENT_BAN', '1', 1, '教学事故教师下学期禁止主讲'),
('主干课程职称要求', 'CORE_COURSE_TITLE', '3', 1, '主干课程主讲教师职称不低于副教授');

SET FOREIGN_KEY_CHECKS = 1;

SELECT '✅ 迁移完成：新增5张表、2个ALTER、STUDENT角色、6学生用户、3公告' AS result;

-- ============================================================
-- 高校排课系统数据库初始化脚本
-- 数据库名: newemscss
-- 版本: v1（按Word文档完整生成）
-- 说明：RBAC权限、组织、教师、课程、计划、申报、审核、规则、任务、排课全模块
--       无物理外键，全部使用逻辑外键（注释标明）
-- ============================================================

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- 创建数据库
CREATE DATABASE IF NOT EXISTS `newemscss`
DEFAULT CHARACTER SET utf8mb4
COLLATE utf8mb4_unicode_ci;

USE `newemscss`;

-- ------------------------------------------------------------
-- 1. sys_user 用户表
-- ------------------------------------------------------------
DROP TABLE IF EXISTS `sys_user`;
CREATE TABLE `sys_user` (
  `id`          BIGINT        NOT NULL AUTO_INCREMENT COMMENT '主键',
  `username`    VARCHAR(50)   NOT NULL                COMMENT '登录账号',
  `password`    VARCHAR(255)  NOT NULL                COMMENT '密码',
  `real_name`   VARCHAR(50)   DEFAULT NULL            COMMENT '真实姓名',
  `phone`       VARCHAR(20)   DEFAULT NULL            COMMENT '手机号',
  `email`       VARCHAR(100)  DEFAULT NULL            COMMENT '邮箱',
  `status`      TINYINT       DEFAULT 1               COMMENT '状态 0-禁用 1-正常',
  `create_time` DATETIME      DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_username` (`username`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='系统用户表';

-- ------------------------------------------------------------
-- 2. sys_role 角色表
-- ------------------------------------------------------------
DROP TABLE IF EXISTS `sys_role`;
CREATE TABLE `sys_role` (
  `id`          BIGINT        NOT NULL AUTO_INCREMENT COMMENT '主键',
  `role_name`   VARCHAR(50)   NOT NULL                COMMENT '角色名称',
  `role_code`   VARCHAR(50)   NOT NULL                COMMENT '角色编码',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_role_code` (`role_code`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='系统角色表';

-- ------------------------------------------------------------
-- 3. sys_user_role 用户角色关联表
-- ------------------------------------------------------------
DROP TABLE IF EXISTS `sys_user_role`;
CREATE TABLE `sys_user_role` (
  `user_id`     BIGINT NOT NULL COMMENT '用户ID 逻辑外键: sys_user.id',
  `role_id`     BIGINT NOT NULL COMMENT '角色ID 逻辑外键: sys_role.id',
  PRIMARY KEY (`user_id`,`role_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户角色多对多关联表';

-- ------------------------------------------------------------
-- 4. college 学院表
-- ------------------------------------------------------------
DROP TABLE IF EXISTS `college`;
CREATE TABLE `college` (
  `id`          BIGINT        NOT NULL AUTO_INCREMENT COMMENT '主键',
  `name`        VARCHAR(100)  NOT NULL                COMMENT '学院名称',
  `code`        VARCHAR(50)   DEFAULT NULL            COMMENT '学院编码',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_college_name` (`name`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='学院表';

-- ------------------------------------------------------------
-- 5. department 教研室/专业方向表
-- ------------------------------------------------------------
DROP TABLE IF EXISTS `department`;
CREATE TABLE `department` (
  `id`          BIGINT        NOT NULL AUTO_INCREMENT COMMENT '主键',
  `name`        VARCHAR(100)  NOT NULL                COMMENT '教研室名称',
  `college_id`  BIGINT        NOT NULL                COMMENT '所属学院 逻辑外键: college.id',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='教研室/专业方向表';

-- ------------------------------------------------------------
-- 6. teacher 教师表
-- ------------------------------------------------------------
DROP TABLE IF EXISTS `teacher`;
CREATE TABLE `teacher` (
  `id`                BIGINT        NOT NULL AUTO_INCREMENT COMMENT '主键',
  `user_id`           BIGINT        NOT NULL                COMMENT '关联用户 逻辑外键: sys_user.id',
  `teacher_no`        VARCHAR(50)   NOT NULL                COMMENT '工号',
  `title_name`        VARCHAR(50)   DEFAULT NULL            COMMENT '职称名称',
  `title_level`       INT           DEFAULT NULL            COMMENT '职称等级 1-助教 2-讲师 3-副教授 4-教授',
  `college_id`        BIGINT        DEFAULT NULL            COMMENT '所属学院 逻辑外键: college.id',
  `is_middle_leader`  TINYINT       DEFAULT 0               COMMENT '是否中层干部 0-否 1-是',
  `max_hours`         INT           DEFAULT NULL            COMMENT '最大学时',
  `status`            TINYINT       DEFAULT 1               COMMENT '状态 0-禁用 1-正常',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_teacher_no` (`teacher_no`),
  UNIQUE KEY `uk_user_id` (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='教师表';

-- ------------------------------------------------------------
-- 7. teaching_accident 教学事故表
-- ------------------------------------------------------------
DROP TABLE IF EXISTS `teaching_accident`;
CREATE TABLE `teaching_accident` (
  `id`            BIGINT        NOT NULL AUTO_INCREMENT COMMENT '主键',
  `teacher_id`    BIGINT        NOT NULL                COMMENT '教师 逻辑外键: teacher.id',
  `semester`      VARCHAR(50)   NOT NULL                COMMENT '学期',
  `level`         VARCHAR(50)   DEFAULT NULL            COMMENT '事故等级',
  `description`   TEXT          DEFAULT NULL            COMMENT '描述',
  `is_serious`    TINYINT       DEFAULT 0               COMMENT '是否严重 0-否 1-是',
  `create_time`   DATETIME      DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='教学事故表';

-- ------------------------------------------------------------
-- 8. course 课程表
-- ------------------------------------------------------------
DROP TABLE IF EXISTS `course`;
CREATE TABLE `course` (
  `id`              BIGINT        NOT NULL AUTO_INCREMENT COMMENT '主键',
  `course_code`     VARCHAR(50)   NOT NULL                COMMENT '课程代码',
  `course_name`     VARCHAR(100)  NOT NULL                COMMENT '课程名称',
  `department_id`   BIGINT        NOT NULL                COMMENT '所属教研室 逻辑外键: department.id',
  `total_hours`     INT           DEFAULT NULL            COMMENT '总学时',
  `weekly_hours`    INT           DEFAULT NULL            COMMENT '周学时',
  `credit`          DECIMAL(5,1)  DEFAULT NULL            COMMENT '学分',
  `course_type`     VARCHAR(50)   DEFAULT NULL            COMMENT '课程类型',
  PRIMARY KEY (`id`),
  UNIQUE KEY `uk_course_code` (`course_code`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='课程表';

-- ------------------------------------------------------------
-- 9. class 班级表
-- ------------------------------------------------------------
DROP TABLE IF EXISTS `class`;
CREATE TABLE `class` (
  `id`              BIGINT        NOT NULL AUTO_INCREMENT COMMENT '主键',
  `class_name`      VARCHAR(100)  NOT NULL                COMMENT '班级名称',
  `major`           VARCHAR(100)  DEFAULT NULL            COMMENT '专业',
  `grade`           VARCHAR(20)   DEFAULT NULL            COMMENT '年级',
  `student_count`   INT           DEFAULT 0               COMMENT '学生人数',
  `college_id`      BIGINT        NOT NULL                COMMENT '所属学院 逻辑外键: college.id',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='班级表';

-- ------------------------------------------------------------
-- 10. teaching_plan 教学计划表
-- ------------------------------------------------------------
DROP TABLE IF EXISTS `teaching_plan`;
CREATE TABLE `teaching_plan` (
  `id`              BIGINT        NOT NULL AUTO_INCREMENT COMMENT '主键',
  `semester`        VARCHAR(50)   NOT NULL                COMMENT '学期',
  `college_id`      BIGINT        NOT NULL                COMMENT '学院 逻辑外键: college.id',
  `course_id`       BIGINT        NOT NULL                COMMENT '课程 逻辑外键: course.id',
  `class_id`        BIGINT        NOT NULL                COMMENT '班级 逻辑外键: class.id',
  `total_hours`     INT           DEFAULT NULL            COMMENT '总学时',
  `weekly_hours`    INT           DEFAULT NULL            COMMENT '周学时',
  `status`          TINYINT       DEFAULT 0               COMMENT '状态 0-草稿 1-已发布',
  `create_by`       BIGINT        DEFAULT NULL            COMMENT '创建人 逻辑外键: sys_user.id',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='教学计划表';

-- ------------------------------------------------------------
-- 11. teaching_application 教师授课申请表
-- ------------------------------------------------------------
DROP TABLE IF EXISTS `teaching_application`;
CREATE TABLE `teaching_application` (
  `id`                  BIGINT        NOT NULL AUTO_INCREMENT COMMENT '主键',
  `teacher_id`          BIGINT        NOT NULL                COMMENT '教师 逻辑外键: teacher.id',
  `teaching_plan_id`    BIGINT        NOT NULL                COMMENT '教学计划 逻辑外键: teaching_plan.id',
  `priority_level`      INT           DEFAULT 0               COMMENT '优先级',
  `apply_reason`        VARCHAR(500)  DEFAULT NULL            COMMENT '申请说明',
  `status`              TINYINT       DEFAULT 0               COMMENT '状态 0-草稿 1-已提交 2-教研室通过 3-驳回 4-学院通过 5-驳回',
  `submit_time`         DATETIME      DEFAULT CURRENT_TIMESTAMP COMMENT '提交时间',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='教师授课申请表';

-- ------------------------------------------------------------
-- 12. approval_record 审核记录表
-- ------------------------------------------------------------
DROP TABLE IF EXISTS `approval_record`;
CREATE TABLE `approval_record` (
  `id`              BIGINT        NOT NULL AUTO_INCREMENT COMMENT '主键',
  `application_id`  BIGINT        NOT NULL                COMMENT '申请ID 逻辑外键: teaching_application.id',
  `approver_id`     BIGINT        NOT NULL                COMMENT '审核人 逻辑外键: sys_user.id',
  `approver_role`   VARCHAR(50)   DEFAULT NULL            COMMENT '审核角色',
  `action`          VARCHAR(50)   DEFAULT NULL            COMMENT '操作',
  `comment`         VARCHAR(500)  DEFAULT NULL            COMMENT '审核意见',
  `create_time`     DATETIME      DEFAULT CURRENT_TIMESTAMP COMMENT '时间',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='审核记录表';

-- ------------------------------------------------------------
-- 13. teaching_rule 教学规则表
-- ------------------------------------------------------------
DROP TABLE IF EXISTS `teaching_rule`;
CREATE TABLE `teaching_rule` (
  `id`              BIGINT        NOT NULL AUTO_INCREMENT COMMENT '主键',
  `rule_name`       VARCHAR(100)  NOT NULL                COMMENT '规则名称',
  `rule_type`       VARCHAR(50)   DEFAULT NULL            COMMENT '规则类型',
  `rule_value`      VARCHAR(255)  NOT NULL                COMMENT '规则值',
  `enabled`         TINYINT       DEFAULT 1               COMMENT '是否启用 0-禁用 1-启用',
  `description`     VARCHAR(500)  DEFAULT NULL            COMMENT '描述',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='教学规则表';

-- ------------------------------------------------------------
-- 14. teaching_task 教学任务表
-- ------------------------------------------------------------
DROP TABLE IF EXISTS `teaching_task`;
CREATE TABLE `teaching_task` (
  `id`              BIGINT        NOT NULL AUTO_INCREMENT COMMENT '主键',
  `teacher_id`      BIGINT        NOT NULL                COMMENT '教师 逻辑外键: teacher.id',
  `course_id`       BIGINT        NOT NULL                COMMENT '课程 逻辑外键: course.id',
  `class_id`        BIGINT        NOT NULL                COMMENT '班级 逻辑外键: class.id',
  `semester`        VARCHAR(50)   NOT NULL                COMMENT '学期',
  `role_type`       VARCHAR(20)   NOT NULL                COMMENT '主讲/辅讲',
  `total_hours`     INT           DEFAULT NULL            COMMENT '总学时',
  `weekly_hours`    INT           DEFAULT NULL            COMMENT '周学时',
  `status`          TINYINT       DEFAULT 1               COMMENT '状态',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='教学任务表';

-- ------------------------------------------------------------
-- 15. time_slot 时间片表
-- ------------------------------------------------------------
DROP TABLE IF EXISTS `time_slot`;
CREATE TABLE `time_slot` (
  `id`              BIGINT    NOT NULL AUTO_INCREMENT COMMENT '主键',
  `weekday`         INT       NOT NULL                COMMENT '星期',
  `section_no`      INT       NOT NULL                COMMENT '节次',
  `start_time`      TIME      DEFAULT NULL            COMMENT '开始时间',
  `end_time`        TIME      DEFAULT NULL            COMMENT '结束时间',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='时间片表';

-- ------------------------------------------------------------
-- 16. schedule 课表表
-- ------------------------------------------------------------
DROP TABLE IF EXISTS `schedule`;
CREATE TABLE `schedule` (
  `id`              BIGINT    NOT NULL AUTO_INCREMENT COMMENT '主键',
  `semester`        VARCHAR(50) NOT NULL              COMMENT '学期',
  `class_id`        BIGINT    NOT NULL                COMMENT '班级 逻辑外键: class.id',
  `course_id`       BIGINT    NOT NULL                COMMENT '课程 逻辑外键: course.id',
  `teacher_id`      BIGINT    NOT NULL                COMMENT '教师 逻辑外键: teacher.id',
  `time_slot_id`    BIGINT    NOT NULL                COMMENT '时间片 逻辑外键: time_slot.id',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='课表表';

-- ------------------------------------------------------------
-- 初始化基础角色数据
-- ------------------------------------------------------------
INSERT INTO `sys_role` (`role_name`, `role_code`) VALUES
('教务处管理员', 'ADMIN_SCHOOL'),
('学院管理员',     'ADMIN_COLLEGE'),
('教研室主任',     'DIRECTOR_DEPT'),
('教师',           'TEACHER');

SET FOREIGN_KEY_CHECKS = 1;

SELECT '数据库初始化完成，共16张表 + 4个基础角色' AS result;









-- ============================================================
-- 高校排课系统 测试数据（50+条，业务完整连贯）
-- 适用表：newemscss
-- ============================================================

USE newemscss;

-- 1. 学院表（3条）
INSERT INTO college (name, code) VALUES
('信息工程学院','XY001'),
('商学院','XY002'),
('外国语学院','XY003');

-- 2. 教研室表（6条）
INSERT INTO department (name, college_id) VALUES
('软件工程教研室',1),
('计算机应用教研室',1),
('网络工程教研室',1),
('会计教研室',2),
('市场营销教研室',2),
('英语教研室',3);

-- 3. 系统用户（10条）
INSERT INTO sys_user (username,password,real_name,phone,email,status) VALUES
('admin','$2a$10$ZcUX9w8JzHhy4K45G7tN/.','系统管理员','13800000001','admin@school.com',1),
('xy001','$2a$10$ZcUX9w8JzHhy4K45G7tN/.','张明',13800000002,'zhang@school.com',1),
('xy002','$2a$10$ZcUX9w8JzHhy4K45G7tN/.','李丽',13800000003,'li@school.com',1),
('js001','$2a$10$ZcUX9w8JzHhy4K45G7tN/.','王强',13800000004,'wang@school.com',1),
('js002','$2a$10$ZcUX9w8JzHhy4K45G7tN/.','赵芳',13800000005,'zhao@school.com',1),
('js003','$2a$10$ZcUX9w8JzHhy4K45G7tN/.','刘伟',13800000006,'liu@school.com',1),
('js004','$2a$10$ZcUX9w8JzHhy4K45G7tN/.','陈雪',13800000007,'chen@school.com',1),
('js005','$2a$10$ZcUX9w8JzHhy4K45G7tN/.','吴磊',13800000008,'wu@school.com',1),
('js006','$2a$10$ZcUX9w8JzHhy4K45G7tN/.','周敏',13800000009,'zhou@school.com',1),
('js007','$2a$10$ZcUX9w8JzHhy4K45G7tN/.','徐亮',13800000010,'xu@school.com',1);

-- 4. 用户角色关联（10条）
INSERT INTO sys_user_role (user_id,role_id) VALUES
(1,1),
(2,2),
(3,3),
(4,4),
(5,4),
(6,4),
(7,4),
(8,4),
(9,4),
(10,4);

-- 5. 教师表（8条）
INSERT INTO teacher (user_id,teacher_no,title_name,title_level,college_id,is_middle_leader,max_hours,status) VALUES
(4,'JS0001','教授',4,1,1,12,1),
(5,'JS0002','副教授',3,1,0,12,1),
(6,'JS0003','讲师',2,1,0,10,1),
(7,'JS0004','讲师',2,2,0,10,1),
(8,'JS0005','副教授',3,2,1,12,1),
(9,'JS0006','助教',1,3,0,8,1),
(10,'JS0007','讲师',2,3,0,10,1),
(2,'JS0008','教授',4,1,1,14,1);

-- 6. 教学事故表（2条）
INSERT INTO teaching_accident (teacher_id,semester,level,description,is_serious) VALUES
(6,'2024-2025-2','一般','上课迟到15分钟',0),
(3,'2024-2025-2','严重','无故缺课',1);

-- 7. 课程表（8条）
INSERT INTO course (course_code,course_name,department_id,total_hours,weekly_hours,credit,course_type) VALUES
('CS1001','Java程序设计',1,64,4,4.0,'专业课'),
('CS1002','数据结构',1,48,3,3.0,'专业核心课'),
('CS2001','计算机网络',3,48,3,3.0,'专业课'),
('MK3001','市场营销学',5,32,2,2.0,'专业课'),
('AC3001','基础会计',4,48,3,3.0,'专业核心课'),
('EN4001','大学英语',6,64,4,4.0,'公共课'),
('CS1003','操作系统',2,48,3,3.0,'专业核心课'),
('EN4002','英语口语',6,32,2,2.0,'公共课');

-- 8. 班级表（6条）
INSERT INTO class (class_name,major,grade,student_count,college_id) VALUES
('软件工程2201','软件工程','2022',45,1),
('软件工程2202','软件工程','2022',42,1),
('计算机2201','计算机科学与技术','2022',40,1),
('会计2201','会计学','2022',48,2),
('市营2201','市场营销','2022',35,2),
('英语2201','英语','2022',30,3);

-- 9. 教学计划表（8条）
INSERT INTO teaching_plan (semester,college_id,course_id,class_id,total_hours,weekly_hours,status,create_by) VALUES
('2025-2026-1',1,1,1,64,4,1,1),
('2025-2026-1',1,2,1,48,3,1,1),
('2025-2026-1',1,3,3,48,3,1,1),
('2025-2026-1',2,5,4,48,3,1,1),
('2025-2026-1',2,4,5,32,2,1,1),
('2025-2026-1',3,6,6,64,4,1,1),
('2025-2026-1',1,7,2,48,3,1,1),
('2025-2026-1',3,8,6,32,2,1,1);

-- 10. 教师授课申请表（6条）
INSERT INTO teaching_application (teacher_id,teaching_plan_id,priority_level,apply_reason,status,submit_time) VALUES
(1,1,1,'擅长该课程教学',2,NOW()),
(2,2,1,'多年教学经验',2,NOW()),
(3,3,1,'符合专业方向',2,NOW()),
(5,4,1,'主讲该课程多年',2,NOW()),
(6,5,1,'专业对口',2,NOW()),
(7,6,1,'擅长英语教学',2,NOW());

-- 11. 审核记录表（6条）
INSERT INTO approval_record (application_id,approver_id,approver_role,action,comment,create_time) VALUES
(1,3,'教研室主任','通过','同意授课',NOW()),
(2,3,'教研室主任','通过','同意授课',NOW()),
(3,3,'教研室主任','通过','同意授课',NOW()),
(4,2,'学院管理员','通过','同意',NOW()),
(5,2,'学院管理员','通过','同意',NOW()),
(6,2,'学院管理员','通过','同意',NOW());

-- 12. 教学规则表（4条）
INSERT INTO teaching_rule (rule_name,rule_type,rule_value,enabled,description) VALUES
('中层干部最大周学时','MAX_HOUR','14',1,'中层干部周学时不超过14'),
('普通教师最大周学时','MAX_HOUR','12',1,'普通教师周学时不超过12'),
('主讲教师最低职称','TEACHER_LEVEL','2',1,'主讲最低为讲师'),
('主课最低职称','MAIN_COURSE','3',1,'主课需副教授及以上');

-- 13. 教学任务表（6条）
INSERT INTO teaching_task (teacher_id,course_id,class_id,semester,role_type,total_hours,weekly_hours,status) VALUES
(1,1,1,'2025-2026-1','主讲',64,4,1),
(2,2,1,'2025-2026-1','主讲',48,3,1),
(3,3,3,'2025-2026-1','主讲',48,3,1),
(5,5,4,'2025-2026-1','主讲',48,3,1),
(6,4,5,'2025-2026-1','主讲',32,2,1),
(7,6,6,'2025-2026-1','主讲',64,4,1);

-- 14. 时间片表（10条）
INSERT INTO time_slot (weekday,section_no,start_time,end_time) VALUES
(1,1,'08:00:00','08:45:00'),
(1,2,'08:50:00','09:35:00'),
(1,3,'10:00:00','10:45:00'),
(1,4,'10:50:00','11:35:00'),
(1,5,'14:00:00','14:45:00'),
(2,1,'08:00:00','08:45:00'),
(2,2,'08:50:00','09:35:00'),
(2,3,'10:00:00','10:45:00'),
(3,1,'08:00:00','08:45:00'),
(3,2,'08:50:00','09:35:00');

-- 15. 课表表（6条）
INSERT INTO schedule (semester,class_id,course_id,teacher_id,time_slot_id) VALUES
('2025-2026-1',1,1,1,1),
('2025-2026-1',1,1,1,2),
('2025-2026-1',1,2,2,3),
('2025-2026-1',1,2,2,4),
('2025-2026-1',3,3,3,5),
('2025-2026-1',4,5,5,6);

-- ============= 数据插入完成 =============
SELECT '✅ 50+条测试数据已全部插入，数据库可直接演示！' AS result;
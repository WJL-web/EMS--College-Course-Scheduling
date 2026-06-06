/*
 Navicat Premium Dump SQL

 Source Server         : localhost_3306
 Source Server Type    : MySQL
 Source Server Version : 80041 (8.0.41)
 Source Host           : localhost:3306
 Source Schema         : newemscss

 Target Server Type    : MySQL
 Target Server Version : 80041 (8.0.41)
 File Encoding         : 65001

 Date: 15/05/2026 22:57:42
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for approval_record
-- ----------------------------
DROP TABLE IF EXISTS `approval_record`;
CREATE TABLE `approval_record`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `application_id` bigint NOT NULL COMMENT '申请ID 逻辑外键: teaching_application.id',
  `approver_id` bigint NOT NULL COMMENT '审核人 逻辑外键: sys_user.id',
  `approver_role` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '审核角色',
  `action` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '操作',
  `comment` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '审核意见',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 8 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '审核记录表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of approval_record
-- ----------------------------
INSERT INTO `approval_record` VALUES (1, 1, 3, '教研室主任', '通过', '同意授课', '2026-05-15 00:25:51');
INSERT INTO `approval_record` VALUES (2, 2, 3, '教研室主任', '通过', '同意授课', '2026-05-15 00:25:51');
INSERT INTO `approval_record` VALUES (3, 3, 3, '教研室主任', '通过', '同意授课', '2026-05-15 00:25:51');
INSERT INTO `approval_record` VALUES (4, 4, 2, '学院管理员', '通过', '同意', '2026-05-15 00:25:51');
INSERT INTO `approval_record` VALUES (5, 5, 2, '学院管理员', '通过', '同意', '2026-05-15 00:25:51');
INSERT INTO `approval_record` VALUES (6, 6, 2, '学院管理员', '通过', '同意', '2026-05-15 00:25:51');
INSERT INTO `approval_record` VALUES (7, 7, 2, '学院管理员', '通过', 'ok', '2026-05-15 01:22:31');

-- ----------------------------
-- Table structure for class
-- ----------------------------
DROP TABLE IF EXISTS `class`;
CREATE TABLE `class`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `class_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '班级名称',
  `major` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '专业',
  `grade` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '年级',
  `student_count` int NULL DEFAULT 0 COMMENT '学生人数',
  `college_id` bigint NOT NULL COMMENT '所属学院 逻辑外键: college.id',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 7 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '班级表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of class
-- ----------------------------
INSERT INTO `class` VALUES (1, '软件工程2201', '软件工程', '2022', 45, 1);
INSERT INTO `class` VALUES (2, '软件工程2202', '软件工程', '2022', 42, 1);
INSERT INTO `class` VALUES (3, '计算机2201', '计算机科学与技术', '2022', 40, 1);
INSERT INTO `class` VALUES (4, '会计2201', '会计学', '2022', 48, 2);
INSERT INTO `class` VALUES (5, '市营2201', '市场营销', '2022', 35, 2);
INSERT INTO `class` VALUES (6, '英语2201', '英语', '2022', 30, 3);

-- ----------------------------
-- Table structure for college
-- ----------------------------
DROP TABLE IF EXISTS `college`;
CREATE TABLE `college`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '学院名称',
  `code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '学院编码',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uk_college_name`(`name` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 4 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '学院表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of college
-- ----------------------------
INSERT INTO `college` VALUES (1, '信息工程学院', 'XY001');
INSERT INTO `college` VALUES (2, '商学院', 'XY002');
INSERT INTO `college` VALUES (3, '外国语学院', 'XY003');

-- ----------------------------
-- Table structure for course
-- ----------------------------
DROP TABLE IF EXISTS `course`;
CREATE TABLE `course`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `course_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '课程代码',
  `course_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '课程名称',
  `department_id` bigint NOT NULL COMMENT '所属教研室 逻辑外键: department.id',
  `total_hours` int NULL DEFAULT NULL COMMENT '总学时',
  `weekly_hours` int NULL DEFAULT NULL COMMENT '周学时',
  `credit` decimal(5, 1) NULL DEFAULT NULL COMMENT '学分',
  `course_type` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '课程类型',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uk_course_code`(`course_code` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 9 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '课程表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of course
-- ----------------------------
INSERT INTO `course` VALUES (1, 'CS1001', 'Java程序设计', 1, 64, 4, 4.0, '专业课');
INSERT INTO `course` VALUES (2, 'CS1002', '数据结构', 1, 48, 3, 3.0, '专业核心课');
INSERT INTO `course` VALUES (3, 'CS2001', '计算机网络', 3, 48, 3, 3.0, '专业课');
INSERT INTO `course` VALUES (4, 'MK3001', '市场营销学', 5, 32, 2, 2.0, '专业课');
INSERT INTO `course` VALUES (5, 'AC3001', '基础会计', 4, 48, 3, 3.0, '专业核心课');
INSERT INTO `course` VALUES (6, 'EN4001', '大学英语', 6, 64, 4, 4.0, '公共课');
INSERT INTO `course` VALUES (7, 'CS1003', '操作系统', 2, 48, 3, 3.0, '专业核心课');
INSERT INTO `course` VALUES (8, 'EN4002', '英语口语', 6, 32, 2, 2.0, '公共课');

-- ----------------------------
-- Table structure for department
-- ----------------------------
DROP TABLE IF EXISTS `department`;
CREATE TABLE `department`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '教研室名称',
  `college_id` bigint NOT NULL COMMENT '所属学院 逻辑外键: college.id',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 7 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '教研室/专业方向表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of department
-- ----------------------------
INSERT INTO `department` VALUES (1, '软件工程教研室', 1);
INSERT INTO `department` VALUES (2, '计算机应用教研室', 1);
INSERT INTO `department` VALUES (3, '网络工程教研室', 1);
INSERT INTO `department` VALUES (4, '会计教研室', 2);
INSERT INTO `department` VALUES (5, '市场营销教研室', 2);
INSERT INTO `department` VALUES (6, '英语教研室', 3);

-- ----------------------------
-- Table structure for schedule
-- ----------------------------
DROP TABLE IF EXISTS `schedule`;
CREATE TABLE `schedule`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `semester` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '学期',
  `class_id` bigint NOT NULL COMMENT '班级 逻辑外键: class.id',
  `course_id` bigint NOT NULL COMMENT '课程 逻辑外键: course.id',
  `teacher_id` bigint NOT NULL COMMENT '教师 逻辑外键: teacher.id',
  `time_slot_id` bigint NOT NULL COMMENT '时间片 逻辑外键: time_slot.id',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 7 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '课表表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of schedule
-- ----------------------------
INSERT INTO `schedule` VALUES (1, '2025-2026-1', 1, 1, 1, 1);
INSERT INTO `schedule` VALUES (2, '2025-2026-1', 1, 1, 1, 2);
INSERT INTO `schedule` VALUES (3, '2025-2026-1', 1, 2, 2, 3);
INSERT INTO `schedule` VALUES (4, '2025-2026-1', 1, 2, 2, 4);
INSERT INTO `schedule` VALUES (5, '2025-2026-1', 3, 3, 3, 5);
INSERT INTO `schedule` VALUES (6, '2025-2026-1', 4, 5, 5, 6);

-- ----------------------------
-- Table structure for sys_role
-- ----------------------------
DROP TABLE IF EXISTS `sys_role`;
CREATE TABLE `sys_role`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `role_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '角色名称',
  `role_code` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '角色编码',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uk_role_code`(`role_code` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 5 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '系统角色表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_role
-- ----------------------------
INSERT INTO `sys_role` VALUES (1, '教务处管理员', 'ADMIN_SCHOOL');
INSERT INTO `sys_role` VALUES (2, '学院管理员', 'ADMIN_COLLEGE');
INSERT INTO `sys_role` VALUES (3, '教研室主任', 'DIRECTOR_DEPT');
INSERT INTO `sys_role` VALUES (4, '教师', 'TEACHER');

-- ----------------------------
-- Table structure for sys_user
-- ----------------------------
DROP TABLE IF EXISTS `sys_user`;
CREATE TABLE `sys_user`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `username` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '登录账号',
  `password` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '密码',
  `real_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '真实姓名',
  `phone` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '手机号',
  `email` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '邮箱',
  `status` tinyint NULL DEFAULT 1 COMMENT '状态 0-禁用 1-正常',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uk_username`(`username` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 11 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '系统用户表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_user
-- ----------------------------
INSERT INTO `sys_user` VALUES (1, 'admin', '$2a$10$WeZG27LFkTLopx1gOKatcekV.K1q3F079qQfaaTwwS03YOOip5.Am', '系统管理员', '13800000001', 'admin@school.com', 1, '2026-05-15 00:25:51');
INSERT INTO `sys_user` VALUES (2, 'xy001', '$2a$10$WeZG27LFkTLopx1gOKatcekV.K1q3F079qQfaaTwwS03YOOip5.Am', '张明', '13800000002', 'zhang@school.com', 1, '2026-05-15 00:25:51');
INSERT INTO `sys_user` VALUES (3, 'xy002', '$2a$10$WeZG27LFkTLopx1gOKatcekV.K1q3F079qQfaaTwwS03YOOip5.Am', '李丽', '13800000003', 'li@school.com', 1, '2026-05-15 00:25:51');
INSERT INTO `sys_user` VALUES (4, 'js001', '$2a$10$WeZG27LFkTLopx1gOKatcekV.K1q3F079qQfaaTwwS03YOOip5.Am', '王强', '13800000004', 'wang@school.com', 1, '2026-05-15 00:25:51');
INSERT INTO `sys_user` VALUES (5, 'js002', '$2a$10$WeZG27LFkTLopx1gOKatcekV.K1q3F079qQfaaTwwS03YOOip5.Am', '赵芳', '13800000005', 'zhao@school.com', 1, '2026-05-15 00:25:51');
INSERT INTO `sys_user` VALUES (6, 'js003', '$2a$10$WeZG27LFkTLopx1gOKatcekV.K1q3F079qQfaaTwwS03YOOip5.Am', '刘伟', '13800000006', 'liu@school.com', 1, '2026-05-15 00:25:51');
INSERT INTO `sys_user` VALUES (7, 'js004', '$2a$10$WeZG27LFkTLopx1gOKatcekV.K1q3F079qQfaaTwwS03YOOip5.Am', '陈雪', '13800000007', 'chen@school.com', 1, '2026-05-15 00:25:51');
INSERT INTO `sys_user` VALUES (8, 'js005', '$2a$10$WeZG27LFkTLopx1gOKatcekV.K1q3F079qQfaaTwwS03YOOip5.Am', '吴磊', '13800000008', 'wu@school.com', 1, '2026-05-15 00:25:51');
INSERT INTO `sys_user` VALUES (9, 'js006', '$2a$10$WeZG27LFkTLopx1gOKatcekV.K1q3F079qQfaaTwwS03YOOip5.Am', '周敏', '13800000009', 'zhou@school.com', 1, '2026-05-15 00:25:51');
INSERT INTO `sys_user` VALUES (10, 'js007', '$2a$10$WeZG27LFkTLopx1gOKatcekV.K1q3F079qQfaaTwwS03YOOip5.Am', '徐亮', '13800000010', 'xu@school.com', 1, '2026-05-15 00:25:51');

-- ----------------------------
-- Table structure for sys_user_role
-- ----------------------------
DROP TABLE IF EXISTS `sys_user_role`;
CREATE TABLE `sys_user_role`  (
  `user_id` bigint NOT NULL COMMENT '用户ID 逻辑外键: sys_user.id',
  `role_id` bigint NOT NULL COMMENT '角色ID 逻辑外键: sys_role.id',
  PRIMARY KEY (`user_id`, `role_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '用户角色多对多关联表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sys_user_role
-- ----------------------------
INSERT INTO `sys_user_role` VALUES (1, 1);
INSERT INTO `sys_user_role` VALUES (2, 2);
INSERT INTO `sys_user_role` VALUES (3, 3);
INSERT INTO `sys_user_role` VALUES (4, 4);
INSERT INTO `sys_user_role` VALUES (5, 4);
INSERT INTO `sys_user_role` VALUES (6, 4);
INSERT INTO `sys_user_role` VALUES (7, 4);
INSERT INTO `sys_user_role` VALUES (8, 4);
INSERT INTO `sys_user_role` VALUES (9, 4);
INSERT INTO `sys_user_role` VALUES (10, 4);

-- ----------------------------
-- Table structure for teacher
-- ----------------------------
DROP TABLE IF EXISTS `teacher`;
CREATE TABLE `teacher`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `user_id` bigint NOT NULL COMMENT '关联用户 逻辑外键: sys_user.id',
  `teacher_no` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '工号',
  `title_name` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '职称名称',
  `title_level` int NULL DEFAULT NULL COMMENT '职称等级 1-助教 2-讲师 3-副教授 4-教授',
  `college_id` bigint NULL DEFAULT NULL COMMENT '所属学院 逻辑外键: college.id',
  `is_middle_leader` tinyint NULL DEFAULT 0 COMMENT '是否中层干部 0-否 1-是',
  `max_hours` int NULL DEFAULT NULL COMMENT '最大学时',
  `status` tinyint NULL DEFAULT 1 COMMENT '状态 0-禁用 1-正常',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uk_teacher_no`(`teacher_no` ASC) USING BTREE,
  UNIQUE INDEX `uk_user_id`(`user_id` ASC) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 9 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '教师表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of teacher
-- ----------------------------
INSERT INTO `teacher` VALUES (1, 4, 'JS0001', '教授', 4, 1, 1, 12, 1);
INSERT INTO `teacher` VALUES (2, 5, 'JS0002', '副教授', 3, 1, 0, 12, 1);
INSERT INTO `teacher` VALUES (3, 6, 'JS0003', '讲师', 2, 1, 0, 10, 1);
INSERT INTO `teacher` VALUES (4, 7, 'JS0004', '讲师', 2, 2, 0, 10, 1);
INSERT INTO `teacher` VALUES (5, 8, 'JS0005', '副教授', 3, 2, 1, 12, 1);
INSERT INTO `teacher` VALUES (6, 9, 'JS0006', '助教', 1, 3, 0, 8, 1);
INSERT INTO `teacher` VALUES (7, 10, 'JS0007', '讲师', 2, 3, 0, 10, 1);
INSERT INTO `teacher` VALUES (8, 2, 'JS0008', '教授', 4, 1, 1, 14, 1);

-- ----------------------------
-- Table structure for teaching_accident
-- ----------------------------
DROP TABLE IF EXISTS `teaching_accident`;
CREATE TABLE `teaching_accident`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `teacher_id` bigint NOT NULL COMMENT '教师 逻辑外键: teacher.id',
  `semester` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '学期',
  `level` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '事故等级',
  `description` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL COMMENT '描述',
  `is_serious` tinyint NULL DEFAULT 0 COMMENT '是否严重 0-否 1-是',
  `create_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 3 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '教学事故表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of teaching_accident
-- ----------------------------
INSERT INTO `teaching_accident` VALUES (1, 6, '2024-2025-2', '一般', '上课迟到15分钟', 0, '2026-05-15 00:25:51');
INSERT INTO `teaching_accident` VALUES (2, 3, '2024-2025-2', '严重', '无故缺课', 1, '2026-05-15 00:25:51');

-- ----------------------------
-- Table structure for teaching_application
-- ----------------------------
DROP TABLE IF EXISTS `teaching_application`;
CREATE TABLE `teaching_application`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `teacher_id` bigint NOT NULL COMMENT '教师 逻辑外键: teacher.id',
  `teaching_plan_id` bigint NOT NULL COMMENT '教学计划 逻辑外键: teaching_plan.id',
  `priority_level` int NULL DEFAULT 0 COMMENT '优先级',
  `apply_reason` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '申请说明',
  `status` tinyint NULL DEFAULT 0 COMMENT '状态 0-草稿 1-已提交 2-教研室通过 3-驳回 4-学院通过 5-驳回',
  `submit_time` datetime NULL DEFAULT CURRENT_TIMESTAMP COMMENT '提交时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 9 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '教师授课申请表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of teaching_application
-- ----------------------------
INSERT INTO `teaching_application` VALUES (1, 1, 1, 1, '擅长该课程教学', 2, '2026-05-15 00:25:51');
INSERT INTO `teaching_application` VALUES (2, 2, 2, 1, '多年教学经验', 2, '2026-05-15 00:25:51');
INSERT INTO `teaching_application` VALUES (3, 3, 3, 1, '符合专业方向', 2, '2026-05-15 00:25:51');
INSERT INTO `teaching_application` VALUES (4, 5, 4, 1, '主讲该课程多年', 2, '2026-05-15 00:25:51');
INSERT INTO `teaching_application` VALUES (5, 6, 5, 1, '专业对口', 2, '2026-05-15 00:25:51');
INSERT INTO `teaching_application` VALUES (6, 7, 6, 1, '擅长英语教学', 2, '2026-05-15 00:25:51');
INSERT INTO `teaching_application` VALUES (7, 1, 9, 0, 'test', 4, '2026-05-15 01:22:21');
INSERT INTO `teaching_application` VALUES (8, 1, 1, 0, '本人熟悉这门课程，有丰富教学经验', 1, '2026-05-15 22:47:19');

-- ----------------------------
-- Table structure for teaching_plan
-- ----------------------------
DROP TABLE IF EXISTS `teaching_plan`;
CREATE TABLE `teaching_plan`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `semester` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '学期',
  `college_id` bigint NOT NULL COMMENT '学院 逻辑外键: college.id',
  `course_id` bigint NOT NULL COMMENT '课程 逻辑外键: course.id',
  `class_id` bigint NOT NULL COMMENT '班级 逻辑外键: class.id',
  `total_hours` int NULL DEFAULT NULL COMMENT '总学时',
  `weekly_hours` int NULL DEFAULT NULL COMMENT '周学时',
  `status` tinyint NULL DEFAULT 0 COMMENT '状态 0-草稿 1-已发布',
  `create_by` bigint NULL DEFAULT NULL COMMENT '创建人 逻辑外键: sys_user.id',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 10 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '教学计划表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of teaching_plan
-- ----------------------------
INSERT INTO `teaching_plan` VALUES (1, '2025-2026-1', 1, 1, 1, 64, 4, 2, 1);
INSERT INTO `teaching_plan` VALUES (2, '2025-2026-1', 1, 2, 1, 48, 3, 2, 1);
INSERT INTO `teaching_plan` VALUES (3, '2025-2026-1', 1, 3, 3, 48, 3, 2, 1);
INSERT INTO `teaching_plan` VALUES (4, '2025-2026-1', 2, 5, 4, 48, 3, 1, 1);
INSERT INTO `teaching_plan` VALUES (5, '2025-2026-1', 2, 4, 5, 32, 2, 1, 1);
INSERT INTO `teaching_plan` VALUES (6, '2025-2026-1', 3, 6, 6, 64, 4, 1, 1);
INSERT INTO `teaching_plan` VALUES (7, '2025-2026-1', 1, 7, 2, 48, 3, 2, 1);
INSERT INTO `teaching_plan` VALUES (8, '2025-2026-1', 3, 8, 6, 32, 2, 2, 1);
INSERT INTO `teaching_plan` VALUES (9, '2025-2026-1', 1, 1, 1, 48, 4, 1, NULL);

-- ----------------------------
-- Table structure for teaching_rule
-- ----------------------------
DROP TABLE IF EXISTS `teaching_rule`;
CREATE TABLE `teaching_rule`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `rule_name` varchar(100) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '规则名称',
  `rule_type` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '规则类型',
  `rule_value` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '规则值',
  `enabled` tinyint NULL DEFAULT 1 COMMENT '是否启用 0-禁用 1-启用',
  `description` varchar(500) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '描述',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 22 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '教学规则表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of teaching_rule
-- ----------------------------
INSERT INTO `teaching_rule` VALUES (1, '中层干部最大周学时', 'MAX_HOUR', '14', 1, '中层干部周学时不超过14');
INSERT INTO `teaching_rule` VALUES (2, '普通教师最大周学时', 'MAX_HOUR', '12', 1, '普通教师周学时不超过12');
INSERT INTO `teaching_rule` VALUES (3, '主讲教师最低职称', 'TEACHER_LEVEL', '2', 1, '主讲最低为讲师');
INSERT INTO `teaching_rule` VALUES (4, '主课最低职称', 'MAIN_COURSE', '3', 1, '主课需副教授及以上');
INSERT INTO `teaching_rule` VALUES (5, 'PLAN_9', 'MAX_HOUR_NORMAL', '12', 1, NULL);
INSERT INTO `teaching_rule` VALUES (6, 'PLAN_9', 'MIN_TITLE_LEVEL', '2', 1, NULL);
INSERT INTO `teaching_rule` VALUES (7, 'PLAN_8', 'MAX_HOUR_MIDDLE', '14', 1, NULL);
INSERT INTO `teaching_rule` VALUES (8, 'PLAN_8', 'MAX_HOUR_NORMAL', '12', 1, NULL);
INSERT INTO `teaching_rule` VALUES (9, 'PLAN_8', 'MIN_TITLE_LEVEL', '2', 1, NULL);
INSERT INTO `teaching_rule` VALUES (10, 'PLAN_7', 'MAX_HOUR_MIDDLE', '14', 1, NULL);
INSERT INTO `teaching_rule` VALUES (11, 'PLAN_7', 'MAX_HOUR_NORMAL', '12', 1, NULL);
INSERT INTO `teaching_rule` VALUES (12, 'PLAN_7', 'MIN_TITLE_LEVEL', '4', 1, NULL);
INSERT INTO `teaching_rule` VALUES (13, 'PLAN_3', 'MAX_HOUR_MIDDLE', '14', 1, NULL);
INSERT INTO `teaching_rule` VALUES (14, 'PLAN_3', 'MAX_HOUR_NORMAL', '12', 1, NULL);
INSERT INTO `teaching_rule` VALUES (15, 'PLAN_3', 'MIN_TITLE_LEVEL', '4', 1, NULL);
INSERT INTO `teaching_rule` VALUES (16, 'PLAN_2', 'MAX_HOUR_MIDDLE', '14', 1, NULL);
INSERT INTO `teaching_rule` VALUES (17, 'PLAN_2', 'MAX_HOUR_NORMAL', '12', 1, NULL);
INSERT INTO `teaching_rule` VALUES (18, 'PLAN_2', 'MIN_TITLE_LEVEL', '2', 1, NULL);
INSERT INTO `teaching_rule` VALUES (19, 'PLAN_1', 'MAX_HOUR_MIDDLE', '14', 1, NULL);
INSERT INTO `teaching_rule` VALUES (20, 'PLAN_1', 'MAX_HOUR_NORMAL', '12', 1, NULL);
INSERT INTO `teaching_rule` VALUES (21, 'PLAN_1', 'MIN_TITLE_LEVEL', '3', 1, NULL);

-- ----------------------------
-- Table structure for teaching_task
-- ----------------------------
DROP TABLE IF EXISTS `teaching_task`;
CREATE TABLE `teaching_task`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `teacher_id` bigint NOT NULL COMMENT '教师 逻辑外键: teacher.id',
  `course_id` bigint NOT NULL COMMENT '课程 逻辑外键: course.id',
  `class_id` bigint NOT NULL COMMENT '班级 逻辑外键: class.id',
  `semester` varchar(50) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '学期',
  `role_type` varchar(20) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '主讲/辅讲',
  `total_hours` int NULL DEFAULT NULL COMMENT '总学时',
  `weekly_hours` int NULL DEFAULT NULL COMMENT '周学时',
  `status` tinyint NULL DEFAULT 1 COMMENT '状态',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 8 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '教学任务表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of teaching_task
-- ----------------------------
INSERT INTO `teaching_task` VALUES (1, 1, 1, 1, '2025-2026-1', '主讲', 64, 4, 1);
INSERT INTO `teaching_task` VALUES (2, 2, 2, 1, '2025-2026-1', '主讲', 48, 3, 1);
INSERT INTO `teaching_task` VALUES (3, 3, 3, 3, '2025-2026-1', '主讲', 48, 3, 1);
INSERT INTO `teaching_task` VALUES (4, 5, 5, 4, '2025-2026-1', '主讲', 48, 3, 1);
INSERT INTO `teaching_task` VALUES (5, 6, 4, 5, '2025-2026-1', '主讲', 32, 2, 1);
INSERT INTO `teaching_task` VALUES (6, 7, 6, 6, '2025-2026-1', '主讲', 64, 4, 1);
INSERT INTO `teaching_task` VALUES (7, 2, 1, 1, '2025-2026-1', 'teacher', 48, 4, 1);

-- ----------------------------
-- Table structure for time_slot
-- ----------------------------
DROP TABLE IF EXISTS `time_slot`;
CREATE TABLE `time_slot`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `weekday` int NOT NULL COMMENT '星期',
  `section_no` int NOT NULL COMMENT '节次',
  `start_time` time NULL DEFAULT NULL COMMENT '开始时间',
  `end_time` time NULL DEFAULT NULL COMMENT '结束时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 11 CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci COMMENT = '时间片表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of time_slot
-- ----------------------------
INSERT INTO `time_slot` VALUES (1, 1, 1, '08:00:00', '08:45:00');
INSERT INTO `time_slot` VALUES (2, 1, 2, '08:50:00', '09:35:00');
INSERT INTO `time_slot` VALUES (3, 1, 3, '10:00:00', '10:45:00');
INSERT INTO `time_slot` VALUES (4, 1, 4, '10:50:00', '11:35:00');
INSERT INTO `time_slot` VALUES (5, 1, 5, '14:00:00', '14:45:00');
INSERT INTO `time_slot` VALUES (6, 2, 1, '08:00:00', '08:45:00');
INSERT INTO `time_slot` VALUES (7, 2, 2, '08:50:00', '09:35:00');
INSERT INTO `time_slot` VALUES (8, 2, 3, '10:00:00', '10:45:00');
INSERT INTO `time_slot` VALUES (9, 3, 1, '08:00:00', '08:45:00');
INSERT INTO `time_slot` VALUES (10, 3, 2, '08:50:00', '09:35:00');

SET FOREIGN_KEY_CHECKS = 1;

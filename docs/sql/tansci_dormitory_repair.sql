/*
 Navicat Premium Data Transfer

 Source Server         : localhost
 Source Server Type    : MySQL
 Source Server Version : 50721
 Source Host           : localhost:3306
 Source Schema         : tansci

 Target Server Type    : MySQL
 Target Server Version : 50721
 File Encoding         : 65001

 Date: 13/06/2026 15:00:00
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for dormitory
-- ----------------------------
DROP TABLE IF EXISTS `dormitory`;
CREATE TABLE `dormitory`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键id',
  `building_no` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '宿舍楼号',
  `floor_no` int(11) NULL DEFAULT NULL COMMENT '楼层',
  `room_no` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '宿舍号',
  `dorm_type` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '宿舍类型：男生宿舍、女生宿舍',
  `capacity` int(11) NULL DEFAULT 4 COMMENT '可住人数',
  `current_count` int(11) NULL DEFAULT 0 COMMENT '已住人数',
  `status` int(1) NULL DEFAULT 0 COMMENT '宿舍状态：0、正常，1、维修中，2、停用',
  `remark` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '备注',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '宿舍信息表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of dormitory
-- ----------------------------
INSERT INTO `dormitory` VALUES (1, 'A栋', 1, 'A101', '男生宿舍', 4, 2, 0, '标准四人间', '2026-06-13 10:00:00', NULL);
INSERT INTO `dormitory` VALUES (2, 'A栋', 1, 'A102', '男生宿舍', 4, 3, 0, '标准四人间', '2026-06-13 10:00:00', NULL);
INSERT INTO `dormitory` VALUES (3, 'B栋', 2, 'B201', '女生宿舍', 6, 4, 0, '标准六人间', '2026-06-13 10:00:00', NULL);
INSERT INTO `dormitory` VALUES (4, 'B栋', 2, 'B202', '女生宿舍', 6, 2, 0, '标准六人间', '2026-06-13 10:00:00', NULL);
INSERT INTO `dormitory` VALUES (5, 'C栋', 1, 'C101', '男生宿舍', 2, 0, 1, '维修中', '2026-06-13 10:00:00', NULL);

-- ----------------------------
-- Table structure for repair_order
-- ----------------------------
DROP TABLE IF EXISTS `repair_order`;
CREATE TABLE `repair_order`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键id',
  `order_no` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '报修单编号',
  `user_id` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '报修学生ID',
  `dormitory_id` bigint(20) NULL DEFAULT NULL COMMENT '宿舍ID',
  `title` varchar(200) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '报修标题',
  `repair_type` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '报修类型：水电、门窗、家具、空调、网络、其他',
  `description` text CHARACTER SET utf8 COLLATE utf8_general_ci NULL COMMENT '问题描述',
  `contact_phone` varchar(20) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '联系电话',
  `urgency` int(1) NULL DEFAULT 0 COMMENT '紧急程度：0、普通，1、紧急',
  `status` int(1) NULL DEFAULT 0 COMMENT '报修状态：0、待处理，1、处理中，2、已完成，3、已取消',
  `handler_id` varchar(64) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '处理人ID',
  `handle_result` varchar(500) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL COMMENT '处理结果',
  `handle_time` datetime NULL DEFAULT NULL COMMENT '处理时间',
  `create_time` datetime NULL DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime NULL DEFAULT NULL COMMENT '更新时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8 COLLATE = utf8_general_ci COMMENT = '报修单表' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of repair_order
-- ----------------------------
INSERT INTO `repair_order` VALUES (1, 'REP202606130001', '37afd8dab98685df81e665dbc2cb78d6', 1, '宿舍灯管损坏', '水电', '宿舍的灯管不亮了，需要更换。', '18712354789', 0, 0, NULL, NULL, NULL, '2026-06-13 10:30:00', NULL);
INSERT INTO `repair_order` VALUES (2, 'REP202606130002', '37afd8dab98685df81e665dbc2cb78d6', 1, '空调不制冷', '空调', '空调打开后不制冷，出风口吹出的都是自然风。', '18712354789', 1, 1, 'bc3ac26e69731b617eb80274453f6dba', NULL, NULL, '2026-06-13 11:00:00', NULL);

-- ----------------------------
-- 新增菜单 (sys_menu)，使用 id 范围 20-25
-- ----------------------------
-- 先删除可能残留的数据（便于重复执行脚本）
DELETE FROM `sys_menu_role` WHERE `menu_id` >= 20;
DELETE FROM `sys_menu` WHERE `id` >= 20;

-- 宿舍管理（id=20）
INSERT INTO `sys_menu` VALUES (20, 0, 'dormitory', '/dormitory', 'HomeFilled', 1, 1, '宿舍管理', 'Dormitory', 10, NULL, '2026-06-13 10:00:00');
-- 宿舍信息管理（id=21）
INSERT INTO `sys_menu` VALUES (21, 20, 'dormitoryList', '/dormitory/Dormitory', 'Notebook', 1, 1, '宿舍信息管理', 'DormitoryList', 1, NULL, '2026-06-13 10:00:00');

-- 报修管理（id=22）
INSERT INTO `sys_menu` VALUES (22, 0, 'repairAdmin', '/repairAdmin', 'Tools', 1, 1, '报修管理', 'RepairAdmin', 11, NULL, '2026-06-13 10:00:00');
-- 报修单管理（id=23）
INSERT INTO `sys_menu` VALUES (23, 22, 'repairOrder', '/repairAdmin/RepairOrder', 'Document', 1, 1, '报修单管理', 'RepairOrder', 1, NULL, '2026-06-13 10:00:00');

-- 我要报修（id=24，学生用，独立顶层菜单）
INSERT INTO `sys_menu` VALUES (24, 0, 'addRepair', '/repair/AddRepair', 'Edit', 1, 1, '我要报修', 'AddRepair', 12, NULL, '2026-06-13 10:00:00');
-- 我的报修（id=25，学生用，独立顶层菜单）
INSERT INTO `sys_menu` VALUES (25, 0, 'myRepair', '/repair/MyRepair', 'List', 1, 1, '我的报修', 'MyRepair', 13, NULL, '2026-06-13 10:00:00');

-- ----------------------------
-- 角色-菜单关联 (sys_menu_role)
-- ----------------------------
-- 超级管理员（role_id=1）：所有新菜单
INSERT INTO `sys_menu_role` VALUES (1, 20);
INSERT INTO `sys_menu_role` VALUES (1, 21);
INSERT INTO `sys_menu_role` VALUES (1, 22);
INSERT INTO `sys_menu_role` VALUES (1, 23);
INSERT INTO `sys_menu_role` VALUES (1, 24);
INSERT INTO `sys_menu_role` VALUES (1, 25);

-- 管理员（role_id=3）：宿舍管理、报修单管理
INSERT INTO `sys_menu_role` VALUES (3, 20);
INSERT INTO `sys_menu_role` VALUES (3, 21);
INSERT INTO `sys_menu_role` VALUES (3, 22);
INSERT INTO `sys_menu_role` VALUES (3, 23);

-- 普通用户/学生（role_id=2）：我要报修、我的报修
INSERT INTO `sys_menu_role` VALUES (2, 24);
INSERT INTO `sys_menu_role` VALUES (2, 25);

SET FOREIGN_KEY_CHECKS = 1;

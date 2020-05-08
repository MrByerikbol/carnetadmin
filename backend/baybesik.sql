/*
 Navicat Premium Data Transfer

 Source Server         : localConnection
 Source Server Type    : MySQL
 Source Server Version : 80011
 Source Host           : localhost:3306
 Source Schema         : baybesik

 Target Server Type    : MySQL
 Target Server Version : 80011
 File Encoding         : 65001

 Date: 09/05/2020 02:26:44
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for banqtechcore_config
-- ----------------------------
DROP TABLE IF EXISTS `banqtechcore_config`;
CREATE TABLE `banqtechcore_config`  (
  `id` int(10) UNSIGNED NOT NULL AUTO_INCREMENT,
  `config_code` varchar(45) CHARACTER SET utf8 COLLATE utf8_unicode_ci NOT NULL,
  `config_value` varchar(45) CHARACTER SET utf8 COLLATE utf8_unicode_ci NOT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Compact;

-- ----------------------------
-- Table structure for banqtechcore_menu
-- ----------------------------
DROP TABLE IF EXISTS `banqtechcore_menu`;
CREATE TABLE `banqtechcore_menu`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `url` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `component` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `icon` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `datecreated` timestamp(0) NOT NULL DEFAULT CURRENT_TIMESTAMP(0),
  `datemodified` timestamp(0) NOT NULL ON UPDATE CURRENT_TIMESTAMP(0),
  `createduser_id` int(11) NULL DEFAULT NULL,
  `name` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `parent_id` bigint(20) NULL DEFAULT NULL,
  `iswrapper` int(11) NULL DEFAULT 0,
  `isbadge` int(11) NULL DEFAULT 0,
  `title` int(11) NULL DEFAULT 0,
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `banqtechcore_menu_ibfk_1`(`parent_id`) USING BTREE,
  CONSTRAINT `banqtechcore_menu_ibfk_1` FOREIGN KEY (`parent_id`) REFERENCES `banqtechcore_menu` (`id`) ON DELETE CASCADE ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Compact;

-- ----------------------------
-- Table structure for banqtechcore_menubadge
-- ----------------------------
DROP TABLE IF EXISTS `banqtechcore_menubadge`;
CREATE TABLE `banqtechcore_menubadge`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `menu_id` bigint(20) NULL DEFAULT NULL,
  `variant` varchar(50) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `badge` varchar(50) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `menu_id`(`menu_id`) USING BTREE,
  CONSTRAINT `banqtechcore_menubadge_ibfk_1` FOREIGN KEY (`menu_id`) REFERENCES `banqtechcore_menu` (`id`) ON DELETE CASCADE ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Compact;

-- ----------------------------
-- Table structure for banqtechcore_role
-- ----------------------------
DROP TABLE IF EXISTS `banqtechcore_role`;
CREATE TABLE `banqtechcore_role`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `name` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  `defination` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 10 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Compact;

-- ----------------------------
-- Records of banqtechcore_role
-- ----------------------------
INSERT INTO `banqtechcore_role` VALUES (6, 'ADMIN', 'Админ');
INSERT INTO `banqtechcore_role` VALUES (7, 'SLICER', 'Зүсэгч');
INSERT INTO `banqtechcore_role` VALUES (8, 'GLUER', 'Наагч');
INSERT INTO `banqtechcore_role` VALUES (9, 'MANAGER', 'Зохицуулагч');
INSERT INTO `banqtechcore_role` VALUES (10, 'CLIENT', 'КЛИЕНТ');

-- ----------------------------
-- Table structure for banqtechcore_rolemenurel
-- ----------------------------
DROP TABLE IF EXISTS `banqtechcore_rolemenurel`;
CREATE TABLE `banqtechcore_rolemenurel`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `role_id` bigint(20) NULL DEFAULT NULL,
  `menu_id` int(11) NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Compact;

-- ----------------------------
-- Table structure for banqtechcore_user
-- ----------------------------
DROP TABLE IF EXISTS `banqtechcore_user`;
CREATE TABLE `banqtechcore_user`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `username` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `password` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `createduser_id` int(11) NULL DEFAULT NULL,
  `datemodified` timestamp(0) NOT NULL DEFAULT CURRENT_TIMESTAMP(0) ON UPDATE CURRENT_TIMESTAMP(0),
  `datecreated` timestamp(0) NOT NULL DEFAULT CURRENT_TIMESTAMP(0),
  `majorid` int(11) NULL DEFAULT 0,
  `phonenumber` varchar(50) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `firstname` varchar(45) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `lastname` varchar(45) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `country` varchar(45) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `branchid` bigint(20) NULL DEFAULT NULL,
  `org_id` bigint(20) NULL DEFAULT NULL,
  `email` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `image_path` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `customer_id` bigint(20) UNSIGNED NULL DEFAULT NULL,
  `loan_limit` double NULL DEFAULT 0,
  `loan_balance` double NULL DEFAULT 0,
  `last_loan_paid_date` timestamp(0) NULL DEFAULT NULL,
  `last_loan_take_date` timestamp(0) NULL DEFAULT NULL,
  `user_type` int(11) NULL DEFAULT 0,
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `customer_fk`(`customer_id`) USING BTREE,
  CONSTRAINT `customer_fk` FOREIGN KEY (`customer_id`) REFERENCES `sys_customer` (`id`) ON DELETE SET NULL ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 31 CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Compact;

-- ----------------------------
-- Records of banqtechcore_user
-- ----------------------------
INSERT INTO `banqtechcore_user` VALUES (1, 'admin', '$2a$04$I9Q2sDc4QGGg5WNTLmsz0.fvGv3OjoZyj81PrSFyGOqMphqfS2qKu', NULL, '2019-08-27 14:41:29', '2019-08-27 14:41:31', 0, NULL, 'admin', 'admin', NULL, NULL, NULL, 'admin', NULL, NULL, 0, 0, NULL, NULL, 0);
INSERT INTO `banqtechcore_user` VALUES (10, 'berikboltt@gmail.com', '$2a$10$7VdU29lbOAUwLTDohWj9..itwZq92ntlg/CwzwzFq94Ip1u8l6aO.', NULL, '2019-11-05 17:26:44', '2019-09-25 00:26:01', NULL, '88082640', 'Берикбол', 'Тимур', NULL, NULL, NULL, 'berikboltt@gmail.com', NULL, NULL, 0, 0, NULL, NULL, 0);
INSERT INTO `banqtechcore_user` VALUES (12, 'emd@gmail.com', '$2a$10$kA49nDxIfcNy6M19DddkvexqklK6nsA5WkaCN5zQQsXpT43GCY7S.', NULL, '2019-09-25 19:43:20', '2019-09-25 12:20:37', NULL, '95968383', 'Pujee', 'Pujee', NULL, NULL, NULL, 'emd@gmail.com', NULL, NULL, 0, 0, NULL, NULL, 0);
INSERT INTO `banqtechcore_user` VALUES (13, 'test22@yahoo.com', '$2a$10$TTEXoO2ePoK4rWVAZkCnC.97g3Chnt/4U7nRSu8I0wVqFd4SWfn6S', NULL, '2019-11-07 18:54:57', '2019-10-19 16:20:28', NULL, 't', 'f', 'f', NULL, NULL, NULL, 'test22@yahoo.com', NULL, NULL, 0, 0, NULL, NULL, 0);
INSERT INTO `banqtechcore_user` VALUES (14, 'test33@gmail.com', '$2a$10$t8Lm/ExrMp6morGKutE14ObZKbMlu1RP7YaWd3VCbolqTez1T5k/q', NULL, '2019-11-03 16:38:37', '2019-10-19 17:27:17', NULL, 'fdf', 'test', 'test', NULL, NULL, NULL, 'test33@gmail.com', NULL, NULL, 0, 0, NULL, NULL, 0);
INSERT INTO `banqtechcore_user` VALUES (15, 'delivery@gmail.com', '$2a$10$q8SYVucfJv4cdC1iYICGoOaxGzDzok4iz8B.md.2FVg.pBS1b.Fkm', NULL, '2019-10-29 12:48:46', '2019-10-29 12:48:46', NULL, '44444', 'delivery', 'delivery', NULL, NULL, NULL, 'delivery@gmail.com', NULL, NULL, 0, 0, NULL, NULL, 0);
INSERT INTO `banqtechcore_user` VALUES (16, 'testuser@gmail.com', '$2a$10$FluKPyKsx2WKMfJZHnY5k.qNUETHtrmUsm6t.6Rj3xlbkfvOP5xFi', NULL, '2019-11-03 15:00:03', '2019-11-03 15:00:03', NULL, 'testuser', 'testuser', 'testuser', NULL, NULL, NULL, 'testuser@gmail.com', NULL, NULL, 0, 0, NULL, NULL, 0);
INSERT INTO `banqtechcore_user` VALUES (18, 'bek@gmail.com', '$2a$10$za8BzIc3xeOcSdV8g59PGu6map/fmFCn3vTJ3e4D5jojnbZ/1lzSy', NULL, '2019-12-12 23:55:42', '2019-12-12 23:55:42', NULL, '88082640', 'Byerikbol', 'Timur', NULL, NULL, NULL, 'bek@gmail.com', NULL, NULL, 0, 0, NULL, NULL, 0);
INSERT INTO `banqtechcore_user` VALUES (19, 'nurka@gmail.com', '$2a$10$C.MjWHEzUArC1IT5eSRZ/Oku16AsMBx570sUEhLdA2FOS/zmd9ZK2', NULL, '2019-12-13 00:42:08', '2019-12-13 00:42:08', NULL, '8808555', 'Nurka', 'Unurkhan', NULL, NULL, NULL, 'nurka@gmail.com', NULL, NULL, 0, 0, NULL, NULL, 0);
INSERT INTO `banqtechcore_user` VALUES (20, 'berikjan@gmail.com', '$2a$10$LI6nzydzWUkbYgPhY33VkeE4siZchneX61wxLlOTNAM3AzRkT1Mu.', NULL, '2019-12-13 00:42:44', '2019-12-13 00:42:44', NULL, '123456', 'Berikjam', 'Bekuovog', NULL, NULL, NULL, 'berikjan@gmail.com', NULL, NULL, 0, 0, NULL, NULL, 0);
INSERT INTO `banqtechcore_user` VALUES (21, 'em0d@gmail.com', '$2a$10$Ax.6Q/a8l64Mxz5cKQI.b.5C8T0FbbOp8YByXY6gsbviKLaEPNY7u', NULL, '2019-12-24 19:00:00', '2019-12-24 19:00:00', NULL, 'eeee', 'e', 'e', NULL, NULL, NULL, 'em0d@gmail.com', NULL, NULL, 0, 0, NULL, NULL, 0);
INSERT INTO `banqtechcore_user` VALUES (22, 'r@g.com', '$2a$10$amOo6l5jt7oNN/U9Nx/tcOA/yE.3daf4RJxUctVDc/w29rs0eB8VS', NULL, '2019-12-24 19:24:03', '2019-12-24 19:08:11', NULL, 'rr', 'rrr', 'zaival sol', NULL, NULL, NULL, 'r@g.com', NULL, NULL, 0, 0, NULL, NULL, 1);
INSERT INTO `banqtechcore_user` VALUES (23, 'nurjan@gmail.com', '$2a$10$vnZcJT2Ge3obKSk8T30pt.lMIUwGvVFas.7jQBjO03Y21jWeD6MH.', NULL, '2019-12-24 19:43:48', '2019-12-24 19:31:50', NULL, '88082640', 'Нуржан', 'Өнерхан', NULL, NULL, NULL, 'nurjan@gmail.com', NULL, NULL, 5000, 0, NULL, NULL, 1);
INSERT INTO `banqtechcore_user` VALUES (24, 'berikbolttt@gmai.com', '$2a$10$kvrGendkKm98.KTSVBYXleRS/yezY/H9xSVFxll8gVaYaZcjkQqvW', NULL, '2019-12-24 19:47:38', '2019-12-24 19:47:38', NULL, '88082640', 'Timur', 'Byerikbol Client', NULL, NULL, NULL, 'berikbolttt@gmai.com', NULL, NULL, 5000, 0, NULL, NULL, 1);
INSERT INTO `banqtechcore_user` VALUES (25, 'daulet@gmail.com', '$2a$10$md1RtpxjJd.RKzGIEzPM3ut.o3OpY3pY0gT1Phr0g2CN12s9XWcMK', NULL, '2020-01-16 21:58:14', '2019-12-25 21:42:13', NULL, '87768423016', 'Даулет', 'Даулет', NULL, NULL, NULL, 'daulet@gmail.com', NULL, NULL, 10000, 0, NULL, NULL, 1);
INSERT INTO `banqtechcore_user` VALUES (26, 'berisdsfsfdkboltt13@gmail.com', '$2a$10$/i5PQz7r55.bJ9XPffo.deK8r6tA1/ScClU4PxDa8o4xhv3Vp3J2e', NULL, '2020-02-05 01:04:12', '2020-02-05 01:04:12', NULL, '88082645', 'berik', 'Berikbolat', NULL, NULL, NULL, 'berisdsfsfdkboltt13@gmail.com', NULL, NULL, 0, 0, NULL, NULL, 1);
INSERT INTO `banqtechcore_user` VALUES (27, 'tangaragatan88@gmail.com', '$2a$10$QnztC1.Hyjh7mw9LdsBxP.DF0Jxn40PJvv4xwnSFMwvWOP2v1Ffy6', NULL, '2020-02-25 11:21:15', '2020-02-25 11:21:15', NULL, '7775256365', 'Канат', 'Өнерхан', NULL, NULL, NULL, 'tangaragatan88@gmail.com', NULL, NULL, 0, 0, NULL, NULL, 1);
INSERT INTO `banqtechcore_user` VALUES (28, 'kanat@kanat.com', '$2a$10$l4mjpA.HacMrGyEDI4CtgeDTfq1k6y7o9O5AXv31vGHYLA2PdDiju', NULL, '2020-05-09 01:27:22', '2020-03-06 13:15:15', NULL, '87775256365', 'kanat', 'Kanat', NULL, NULL, NULL, 'kanat@kanat.com', NULL, NULL, 0, 0, NULL, NULL, 0);
INSERT INTO `banqtechcore_user` VALUES (29, 'tolik@gmail.com', '$2a$10$urEOKFdueR6Qx7VAVl0IF.N0dtFNhwgLqh/ZKsiifqdfV0p5jiSo2', NULL, '2020-03-25 15:31:15', '2020-03-06 13:17:10', NULL, '99428786', 'tolik', 'tolik', NULL, NULL, NULL, 'tolik@gmail.com', NULL, NULL, 0, 0, NULL, NULL, 0);
INSERT INTO `banqtechcore_user` VALUES (30, 'dauren@gmail.com', '$2a$10$AzR.uFCQQsj9bfjEnv.LpeBN7ocenPThl6/lNTqprq44rAYcDWQNm', NULL, '2020-03-25 15:30:59', '2020-03-06 20:28:16', NULL, '8888888888', 'Dauren zusegch', 'Dauren zusegch', NULL, NULL, NULL, 'dauren@gmail.com', NULL, NULL, 0, 0, NULL, NULL, 0);
INSERT INTO `banqtechcore_user` VALUES (31, 'nurka@nurka.com', '$2a$10$eqnhfTzpQBcgCwgAworI9.O274kopOWokU5kMXWSZE4CEADnsTMxe', NULL, '2020-03-14 15:38:21', '2020-03-14 15:38:21', NULL, '112326', 'nurka', 'nurka', NULL, NULL, NULL, 'nurka@nurka.com', NULL, NULL, 0, 0, NULL, NULL, 0);

-- ----------------------------
-- Table structure for banqtechcore_userrolerel
-- ----------------------------
DROP TABLE IF EXISTS `banqtechcore_userrolerel`;
CREATE TABLE `banqtechcore_userrolerel`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `role_id` bigint(20) NULL DEFAULT NULL,
  `user_id` bigint(20) NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 79 CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Compact;

-- ----------------------------
-- Records of banqtechcore_userrolerel
-- ----------------------------
INSERT INTO `banqtechcore_userrolerel` VALUES (27, 6, 1);
INSERT INTO `banqtechcore_userrolerel` VALUES (29, 6, 3);
INSERT INTO `banqtechcore_userrolerel` VALUES (30, 6, 4);
INSERT INTO `banqtechcore_userrolerel` VALUES (31, 6, 5);
INSERT INTO `banqtechcore_userrolerel` VALUES (32, 6, 6);
INSERT INTO `banqtechcore_userrolerel` VALUES (33, 6, 7);
INSERT INTO `banqtechcore_userrolerel` VALUES (34, 6, 8);
INSERT INTO `banqtechcore_userrolerel` VALUES (38, 6, 9);
INSERT INTO `banqtechcore_userrolerel` VALUES (39, 7, 2);
INSERT INTO `banqtechcore_userrolerel` VALUES (41, 7, 11);
INSERT INTO `banqtechcore_userrolerel` VALUES (45, 7, 12);
INSERT INTO `banqtechcore_userrolerel` VALUES (51, 7, 15);
INSERT INTO `banqtechcore_userrolerel` VALUES (54, 7, 16);
INSERT INTO `banqtechcore_userrolerel` VALUES (55, 8, 14);
INSERT INTO `banqtechcore_userrolerel` VALUES (56, 7, 10);
INSERT INTO `banqtechcore_userrolerel` VALUES (57, 7, 13);
INSERT INTO `banqtechcore_userrolerel` VALUES (58, 7, 17);
INSERT INTO `banqtechcore_userrolerel` VALUES (59, 8, 18);
INSERT INTO `banqtechcore_userrolerel` VALUES (60, 7, 19);
INSERT INTO `banqtechcore_userrolerel` VALUES (61, 8, 20);
INSERT INTO `banqtechcore_userrolerel` VALUES (62, 10, 21);
INSERT INTO `banqtechcore_userrolerel` VALUES (65, 10, 22);
INSERT INTO `banqtechcore_userrolerel` VALUES (67, 10, 23);
INSERT INTO `banqtechcore_userrolerel` VALUES (68, 10, 24);
INSERT INTO `banqtechcore_userrolerel` VALUES (70, 10, 25);
INSERT INTO `banqtechcore_userrolerel` VALUES (71, 10, 26);
INSERT INTO `banqtechcore_userrolerel` VALUES (72, 10, 27);
INSERT INTO `banqtechcore_userrolerel` VALUES (76, 6, 31);
INSERT INTO `banqtechcore_userrolerel` VALUES (77, 7, 30);
INSERT INTO `banqtechcore_userrolerel` VALUES (78, 7, 29);
INSERT INTO `banqtechcore_userrolerel` VALUES (80, 8, 28);

-- ----------------------------
-- Table structure for bay_anywork_confirm
-- ----------------------------
DROP TABLE IF EXISTS `bay_anywork_confirm`;
CREATE TABLE `bay_anywork_confirm`  (
  `any_id` bigint(20) NOT NULL AUTO_INCREMENT,
  `confirmed_count` int(11) NULL DEFAULT 0,
  `list_id` bigint(20) NULL DEFAULT NULL,
  `pvh_id` bigint(20) NULL DEFAULT NULL,
  `work_id` bigint(20) NULL DEFAULT NULL,
  `created_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP(0),
  `modi_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP(0) ON UPDATE CURRENT_TIMESTAMP(0),
  `assigned_salary` double NULL DEFAULT 0,
  `is_calculation_confirmed` double NULL DEFAULT 0,
  `unit_calculation_cost` double NULL DEFAULT 0,
  `calc_id` bigint(20) NULL DEFAULT NULL,
  `user_id` bigint(20) NULL DEFAULT NULL,
  `calc_begin_date` timestamp(0) NULL DEFAULT NULL,
  `calc_end_date` timestamp(0) NULL DEFAULT NULL,
  `calc_date` timestamp(0) NULL DEFAULT NULL,
  PRIMARY KEY (`any_id`) USING BTREE,
  INDEX `list_id`(`list_id`) USING BTREE,
  INDEX `pvh_id`(`pvh_id`) USING BTREE,
  INDEX `bay_anywork_confirm_ibfk_3`(`work_id`) USING BTREE,
  INDEX `user_id`(`user_id`) USING BTREE,
  CONSTRAINT `bay_anywork_confirm_ibfk_1` FOREIGN KEY (`list_id`) REFERENCES `bay_list_user_rel` (`rel_id`) ON DELETE CASCADE ON UPDATE RESTRICT,
  CONSTRAINT `bay_anywork_confirm_ibfk_2` FOREIGN KEY (`pvh_id`) REFERENCES `bay_pvh_user_rel` (`pvh_user_rel_id`) ON DELETE CASCADE ON UPDATE RESTRICT,
  CONSTRAINT `bay_anywork_confirm_ibfk_3` FOREIGN KEY (`work_id`) REFERENCES `bay_work_user_rel` (`work_user_rel_id`) ON DELETE CASCADE ON UPDATE RESTRICT,
  CONSTRAINT `bay_anywork_confirm_ibfk_4` FOREIGN KEY (`user_id`) REFERENCES `banqtechcore_user` (`id`) ON DELETE SET NULL ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 104 CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of bay_anywork_confirm
-- ----------------------------
INSERT INTO `bay_anywork_confirm` VALUES (101, 1, 376, NULL, NULL, '2020-05-07 01:25:39', '2020-05-07 01:29:38', 100, 1, 100, 138, 29, '2020-05-07 00:00:00', '2020-05-07 00:00:00', '2020-05-07 00:00:00');
INSERT INTO `bay_anywork_confirm` VALUES (102, 1, 377, NULL, NULL, '2020-05-07 01:39:42', '2020-05-07 01:40:43', 100, 1, 100, 139, 29, '2020-05-07 00:00:00', '2020-05-07 00:00:00', '2020-05-07 00:00:00');
INSERT INTO `bay_anywork_confirm` VALUES (103, 5, NULL, NULL, 86, '2020-05-07 01:39:46', '2020-05-07 01:40:44', 1250, 1, 250, 139, 29, '2020-05-07 00:00:00', '2020-05-07 00:00:00', '2020-05-07 00:00:00');
INSERT INTO `bay_anywork_confirm` VALUES (104, 10, 378, NULL, NULL, '2020-05-07 01:50:40', '2020-05-07 01:56:21', 1000, 1, 100, 140, 29, '2020-05-07 00:00:00', '2020-05-07 00:00:00', '2020-05-07 00:00:00');
INSERT INTO `bay_anywork_confirm` VALUES (105, 2, 379, NULL, NULL, '2020-05-09 01:28:02', '2020-05-09 01:28:58', 200, 1, 100, 141, 29, '2020-05-09 00:00:00', '2020-05-09 00:00:00', '2020-05-09 00:00:00');
INSERT INTO `bay_anywork_confirm` VALUES (106, 3, NULL, NULL, 87, '2020-05-09 01:28:05', '2020-05-09 01:28:58', 600, 1, 200, 141, 29, '2020-05-09 00:00:00', '2020-05-09 00:00:00', '2020-05-09 00:00:00');
INSERT INTO `bay_anywork_confirm` VALUES (107, 4, NULL, 71, NULL, '2020-05-09 02:16:08', '2020-05-09 02:16:08', 0, 0, NULL, NULL, NULL, NULL, NULL, NULL);

-- ----------------------------
-- Table structure for bay_anywork_period
-- ----------------------------
DROP TABLE IF EXISTS `bay_anywork_period`;
CREATE TABLE `bay_anywork_period`  (
  `any_work_period_id` bigint(20) NOT NULL AUTO_INCREMENT,
  `created_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP(0),
  `modi_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP(0) ON UPDATE CURRENT_TIMESTAMP(0),
  `any_work_id` bigint(20) NULL DEFAULT NULL,
  `user_id` bigint(20) NULL DEFAULT NULL,
  PRIMARY KEY (`any_work_period_id`) USING BTREE,
  INDEX `any_work_id`(`any_work_id`) USING BTREE,
  CONSTRAINT `bay_anywork_period_ibfk_1` FOREIGN KEY (`any_work_id`) REFERENCES `bay_anywork_confirm` (`any_id`) ON DELETE CASCADE ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 21 CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for bay_const_salary
-- ----------------------------
DROP TABLE IF EXISTS `bay_const_salary`;
CREATE TABLE `bay_const_salary`  (
  `const_price_id` int(11) NOT NULL AUTO_INCREMENT,
  `const_price` double NULL DEFAULT 0,
  `product_cat_id` bigint(20) NULL DEFAULT NULL,
  PRIMARY KEY (`const_price_id`) USING BTREE,
  INDEX `product_cat_id`(`product_cat_id`) USING BTREE,
  CONSTRAINT `bay_const_salary_ibfk_1` FOREIGN KEY (`product_cat_id`) REFERENCES `bay_product_category` (`id`) ON DELETE CASCADE ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 3 CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of bay_const_salary
-- ----------------------------
INSERT INTO `bay_const_salary` VALUES (1, 100, 3);
INSERT INTO `bay_const_salary` VALUES (3, 60, 9);

-- ----------------------------
-- Table structure for bay_counting
-- ----------------------------
DROP TABLE IF EXISTS `bay_counting`;
CREATE TABLE `bay_counting`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `table_name` varchar(50) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `count_result` bigint(20) NULL DEFAULT 0,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of bay_counting
-- ----------------------------
INSERT INTO `bay_counting` VALUES (1, 'warehouse_product_rel', 0);

-- ----------------------------
-- Table structure for bay_del_waiting
-- ----------------------------
DROP TABLE IF EXISTS `bay_del_waiting`;
CREATE TABLE `bay_del_waiting`  (
  `waiting_id` bigint(20) NOT NULL AUTO_INCREMENT,
  `waiting_reason` varchar(1000) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `delivery_id` bigint(20) NOT NULL,
  `created_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP(0),
  `modi_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP(0),
  `user_id` bigint(20) NULL DEFAULT NULL,
  `is_wait` int(11) NULL DEFAULT 1,
  PRIMARY KEY (`waiting_id`) USING BTREE,
  INDEX `delivery_id`(`delivery_id`) USING BTREE,
  INDEX `user_id`(`user_id`) USING BTREE,
  CONSTRAINT `bay_del_waiting_ibfk_1` FOREIGN KEY (`delivery_id`) REFERENCES `del_delivery` (`id`) ON DELETE CASCADE ON UPDATE RESTRICT,
  CONSTRAINT `bay_del_waiting_ibfk_2` FOREIGN KEY (`user_id`) REFERENCES `banqtechcore_user` (`id`) ON DELETE SET NULL ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 23 CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for bay_delproduct_rel_detail
-- ----------------------------
DROP TABLE IF EXISTS `bay_delproduct_rel_detail`;
CREATE TABLE `bay_delproduct_rel_detail`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `rel_id` bigint(20) NULL DEFAULT NULL,
  `product_id` bigint(20) NULL DEFAULT NULL,
  `product_count` int(11) NULL DEFAULT 0,
  `product_price` double NULL DEFAULT 0,
  `total_price` double NULL DEFAULT 0,
  `created_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP(0),
  `modi_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP(0) ON UPDATE CURRENT_TIMESTAMP(0),
  `user_id` bigint(20) NULL DEFAULT NULL,
  `is_direct` int(11) NULL DEFAULT -1,
  `work_price_id` bigint(20) NULL DEFAULT NULL,
  `warehouse_id` bigint(20) NULL DEFAULT NULL,
  `is_done` int(11) NULL DEFAULT 0,
  `work_price` double NULL DEFAULT 0,
  `is_kusok` int(11) NULL DEFAULT 0,
  `pvh_kusok_id` bigint(20) NULL DEFAULT NULL,
  `d_status` int(11) NULL DEFAULT 0,
  `done_count` int(11) NULL DEFAULT 0,
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `product_id`(`product_id`) USING BTREE,
  INDEX `rel_id`(`rel_id`) USING BTREE,
  INDEX `work_price_id`(`work_price_id`) USING BTREE,
  INDEX `pvh_kusok_id`(`pvh_kusok_id`) USING BTREE,
  CONSTRAINT `bay_delproduct_rel_detail_ibfk_1` FOREIGN KEY (`product_id`) REFERENCES `del_delivery_product` (`id`) ON DELETE CASCADE ON UPDATE RESTRICT,
  CONSTRAINT `bay_delproduct_rel_detail_ibfk_2` FOREIGN KEY (`rel_id`) REFERENCES `del_deliveryproduct_rel` (`id`) ON DELETE CASCADE ON UPDATE RESTRICT,
  CONSTRAINT `bay_delproduct_rel_detail_ibfk_3` FOREIGN KEY (`work_price_id`) REFERENCES `bay_work_price` (`id`) ON DELETE SET NULL ON UPDATE RESTRICT,
  CONSTRAINT `bay_delproduct_rel_detail_ibfk_4` FOREIGN KEY (`pvh_kusok_id`) REFERENCES `bay_pvh_kusok` (`kusok_id`) ON DELETE CASCADE ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 168 CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of bay_delproduct_rel_detail
-- ----------------------------
INSERT INTO `bay_delproduct_rel_detail` VALUES (160, NULL, 126, 4, 80, 320, '2020-03-25 13:29:12', '2020-03-25 13:29:59', NULL, 1, 19, 33, 2, 320, 1, 27, 0, 4);
INSERT INTO `bay_delproduct_rel_detail` VALUES (169, 500, 126, 4, 80, 320, '2020-05-09 01:26:28', '2020-05-09 02:16:07', NULL, 0, 13, 33, 2, 2000, 0, NULL, 0, 4);

-- ----------------------------
-- Table structure for bay_delproduct_rel_work
-- ----------------------------
DROP TABLE IF EXISTS `bay_delproduct_rel_work`;
CREATE TABLE `bay_delproduct_rel_work`  (
  `work_id` bigint(20) NOT NULL AUTO_INCREMENT,
  `rel_id` bigint(20) NULL DEFAULT NULL,
  `list_work_price_id` bigint(20) NULL DEFAULT NULL,
  `work_count` int(11) NULL DEFAULT 1,
  `total_work_price` double NULL DEFAULT 0,
  `work_price` double NULL DEFAULT 0,
  `done_work_count` int(11) NULL DEFAULT 0,
  `work_status` int(11) NULL DEFAULT 0,
  PRIMARY KEY (`work_id`) USING BTREE,
  INDEX `rel_id`(`rel_id`) USING BTREE,
  INDEX `list_work_price_id`(`list_work_price_id`) USING BTREE,
  CONSTRAINT `bay_delproduct_rel_work_ibfk_1` FOREIGN KEY (`rel_id`) REFERENCES `del_deliveryproduct_rel` (`id`) ON DELETE CASCADE ON UPDATE RESTRICT,
  CONSTRAINT `bay_delproduct_rel_work_ibfk_2` FOREIGN KEY (`list_work_price_id`) REFERENCES `bay_list_work_price` (`id`) ON DELETE SET NULL ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 116 CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of bay_delproduct_rel_work
-- ----------------------------
INSERT INTO `bay_delproduct_rel_work` VALUES (116, 498, 2, 5, 2500, 500, 5, 2);
INSERT INTO `bay_delproduct_rel_work` VALUES (117, 500, 3, 3, 1200, 400, 3, 2);

-- ----------------------------
-- Table structure for bay_list_user_rel
-- ----------------------------
DROP TABLE IF EXISTS `bay_list_user_rel`;
CREATE TABLE `bay_list_user_rel`  (
  `rel_id` bigint(20) NOT NULL AUTO_INCREMENT,
  `created_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP(0),
  `modi_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP(0) ON UPDATE CURRENT_TIMESTAMP(0),
  `user_id` bigint(20) NULL DEFAULT NULL,
  `del_product_id` bigint(20) NULL DEFAULT NULL,
  `done_count` int(11) NULL DEFAULT 0,
  `is_confirmed` int(11) NULL DEFAULT 0,
  `is_active` int(11) NULL DEFAULT 1,
  `activeDate` timestamp(0) NULL DEFAULT NULL,
  `imActiveDate` timestamp(0) NULL DEFAULT NULL,
  `confirmed_done_count` int(11) NULL DEFAULT 0,
  PRIMARY KEY (`rel_id`) USING BTREE,
  INDEX `del_product_id`(`del_product_id`) USING BTREE,
  INDEX `user_id`(`user_id`) USING BTREE,
  CONSTRAINT `bay_list_user_rel_ibfk_1` FOREIGN KEY (`del_product_id`) REFERENCES `del_deliveryproduct_rel` (`id`) ON DELETE CASCADE ON UPDATE RESTRICT,
  CONSTRAINT `bay_list_user_rel_ibfk_2` FOREIGN KEY (`user_id`) REFERENCES `banqtechcore_user` (`id`) ON DELETE SET NULL ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 378 CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of bay_list_user_rel
-- ----------------------------
INSERT INTO `bay_list_user_rel` VALUES (376, '2020-05-07 01:25:31', '2020-05-07 01:25:38', 29, 497, 0, 1, 1, NULL, NULL, 1);
INSERT INTO `bay_list_user_rel` VALUES (377, '2020-05-07 01:39:34', '2020-05-07 01:39:42', 29, 498, 0, 1, 1, NULL, NULL, 1);
INSERT INTO `bay_list_user_rel` VALUES (378, '2020-05-07 01:50:34', '2020-05-07 01:50:39', 29, 499, 0, 1, 1, NULL, NULL, 10);
INSERT INTO `bay_list_user_rel` VALUES (379, '2020-05-09 01:27:54', '2020-05-09 01:28:01', 29, 500, 0, 1, 1, NULL, NULL, 2);

-- ----------------------------
-- Table structure for bay_list_user_rel_confirm
-- ----------------------------
DROP TABLE IF EXISTS `bay_list_user_rel_confirm`;
CREATE TABLE `bay_list_user_rel_confirm`  (
  `confirm_id` bigint(20) NOT NULL AUTO_INCREMENT,
  `is_confirmed` int(11) NULL DEFAULT 0,
  `list_user_rel_id` bigint(20) NULL DEFAULT NULL,
  `created_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP(0),
  `modi_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP(0) ON UPDATE CURRENT_TIMESTAMP(0),
  `user_id` bigint(20) NULL DEFAULT NULL,
  PRIMARY KEY (`confirm_id`) USING BTREE,
  INDEX `list_user_rel_id`(`list_user_rel_id`) USING BTREE,
  INDEX `user_id`(`user_id`) USING BTREE,
  CONSTRAINT `bay_list_user_rel_confirm_ibfk_1` FOREIGN KEY (`list_user_rel_id`) REFERENCES `bay_list_user_rel` (`rel_id`) ON DELETE CASCADE ON UPDATE RESTRICT,
  CONSTRAINT `bay_list_user_rel_confirm_ibfk_2` FOREIGN KEY (`user_id`) REFERENCES `banqtechcore_user` (`id`) ON DELETE SET NULL ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 315 CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for bay_list_work_price
-- ----------------------------
DROP TABLE IF EXISTS `bay_list_work_price`;
CREATE TABLE `bay_list_work_price`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `work_name` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `cat_id` bigint(20) NULL DEFAULT NULL,
  `work_price` double NULL DEFAULT 0,
  `worker_price` double NULL DEFAULT 0,
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `cat_id`(`cat_id`) USING BTREE,
  CONSTRAINT `bay_list_work_price_ibfk_1` FOREIGN KEY (`cat_id`) REFERENCES `bay_product_category` (`id`) ON DELETE CASCADE ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 5 CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of bay_list_work_price
-- ----------------------------
INSERT INTO `bay_list_work_price` VALUES (1, 'Угол Распил', 3, 100, 50);
INSERT INTO `bay_list_work_price` VALUES (2, 'фрезер 16мм ', 3, 500, 250);
INSERT INTO `bay_list_work_price` VALUES (3, 'Рамка Распил', 3, 400, 200);
INSERT INTO `bay_list_work_price` VALUES (4, 'Рамка Акрил', 11, 100, 50);
INSERT INTO `bay_list_work_price` VALUES (5, 'Ckrutka', 3, 100, 50);

-- ----------------------------
-- Table structure for bay_organization
-- ----------------------------
DROP TABLE IF EXISTS `bay_organization`;
CREATE TABLE `bay_organization`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `org_name` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for bay_product_category
-- ----------------------------
DROP TABLE IF EXISTS `bay_product_category`;
CREATE TABLE `bay_product_category`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `created_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP(0),
  `modi_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP(0) ON UPDATE CURRENT_TIMESTAMP(0),
  `cat_name` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT '',
  `user_id` bigint(20) NULL DEFAULT NULL,
  `update_user_id` bigint(20) NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 14 CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of bay_product_category
-- ----------------------------
INSERT INTO `bay_product_category` VALUES (3, '2019-12-09 18:05:39', '2019-12-09 18:07:21', 'Лдсп', NULL, NULL);
INSERT INTO `bay_product_category` VALUES (4, '2019-12-09 18:06:02', '2019-12-09 18:07:49', 'Хдф', NULL, NULL);
INSERT INTO `bay_product_category` VALUES (5, '2019-12-09 18:06:09', '2019-12-09 18:08:34', 'Столешинца', NULL, NULL);
INSERT INTO `bay_product_category` VALUES (6, '2019-12-09 18:06:19', '2019-12-09 18:08:02', 'Двп', NULL, NULL);
INSERT INTO `bay_product_category` VALUES (9, '2019-12-16 22:30:00', '2020-02-05 01:20:28', 'PVH', 1, 0);
INSERT INTO `bay_product_category` VALUES (10, '2020-01-27 20:27:56', '2020-01-27 20:27:56', 'shine baraanii turul', 1, 0);
INSERT INTO `bay_product_category` VALUES (11, '2020-01-27 20:48:14', '2020-01-27 20:48:14', 'akril', 1, 0);
INSERT INTO `bay_product_category` VALUES (13, '2020-02-25 11:16:24', '2020-02-25 11:16:24', 'КУСОК', 1, 0);

-- ----------------------------
-- Table structure for bay_product_color
-- ----------------------------
DROP TABLE IF EXISTS `bay_product_color`;
CREATE TABLE `bay_product_color`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `color_name` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 159 CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of bay_product_color
-- ----------------------------
INSERT INTO `bay_product_color` VALUES (4, 'Ирис');
INSERT INTO `bay_product_color` VALUES (5, 'Ольха');
INSERT INTO `bay_product_color` VALUES (6, 'Вишня оксфорд');
INSERT INTO `bay_product_color` VALUES (7, 'Дуб Вотан');
INSERT INTO `bay_product_color` VALUES (8, 'Дуб честерфилд темный');
INSERT INTO `bay_product_color` VALUES (9, 'Винтерберг');
INSERT INTO `bay_product_color` VALUES (10, 'Пальмира');
INSERT INTO `bay_product_color` VALUES (11, 'Бодега Белый глянец');
INSERT INTO `bay_product_color` VALUES (12, 'Сосна Средиземноморская ');
INSERT INTO `bay_product_color` VALUES (13, 'Дуб Бунратти');
INSERT INTO `bay_product_color` VALUES (14, 'Шинон');
INSERT INTO `bay_product_color` VALUES (15, 'Трансильвания светлая');
INSERT INTO `bay_product_color` VALUES (16, 'Трансильвания темная');
INSERT INTO `bay_product_color` VALUES (17, 'Индиан Эбони светлый');
INSERT INTO `bay_product_color` VALUES (18, 'Дуб честерфилд светлый');
INSERT INTO `bay_product_color` VALUES (19, 'Орех Итальянский');
INSERT INTO `bay_product_color` VALUES (20, 'Дуб сонома темный');
INSERT INTO `bay_product_color` VALUES (21, 'Дуб сонома светлый');
INSERT INTO `bay_product_color` VALUES (22, 'Орех ноче экко');
INSERT INTO `bay_product_color` VALUES (23, 'Дуб млечный ');
INSERT INTO `bay_product_color` VALUES (24, 'Бодега темный');
INSERT INTO `bay_product_color` VALUES (25, 'Индиан Эбони темный');
INSERT INTO `bay_product_color` VALUES (26, 'Бодега светлый');
INSERT INTO `bay_product_color` VALUES (27, 'Бодега белый');
INSERT INTO `bay_product_color` VALUES (28, 'Желтый');
INSERT INTO `bay_product_color` VALUES (29, 'Антрацит');
INSERT INTO `bay_product_color` VALUES (30, 'Бетон Пайн светлый');
INSERT INTO `bay_product_color` VALUES (31, 'Бетон Пайн темный');
INSERT INTO `bay_product_color` VALUES (32, 'Ясень Анкор темный');
INSERT INTO `bay_product_color` VALUES (33, 'Зеленый');
INSERT INTO `bay_product_color` VALUES (34, 'Ясень Анкор светлый');
INSERT INTO `bay_product_color` VALUES (35, 'Ясень Анкор белый');
INSERT INTO `bay_product_color` VALUES (36, 'Крем ');
INSERT INTO `bay_product_color` VALUES (37, 'Алюминий ');
INSERT INTO `bay_product_color` VALUES (38, 'Лайм ');
INSERT INTO `bay_product_color` VALUES (39, 'Белый глянец');
INSERT INTO `bay_product_color` VALUES (40, 'Венге Цаво');
INSERT INTO `bay_product_color` VALUES (41, 'Ясень Шимо светлый');
INSERT INTO `bay_product_color` VALUES (42, 'Ясень Шимо темный');
INSERT INTO `bay_product_color` VALUES (43, 'Дуб дымчатый');
INSERT INTO `bay_product_color` VALUES (44, 'Сосна Выбеленная ');
INSERT INTO `bay_product_color` VALUES (45, 'Дезира белый');
INSERT INTO `bay_product_color` VALUES (46, 'Ройал светлый');
INSERT INTO `bay_product_color` VALUES (47, 'Черный цветочный');
INSERT INTO `bay_product_color` VALUES (48, 'Белый цветочный');
INSERT INTO `bay_product_color` VALUES (49, 'Дуб Белый (Шпон)');
INSERT INTO `bay_product_color` VALUES (50, 'Ройал темный');
INSERT INTO `bay_product_color` VALUES (51, 'Дезира светлый');
INSERT INTO `bay_product_color` VALUES (52, 'Дезира темный');
INSERT INTO `bay_product_color` VALUES (53, 'Кедр светлый');
INSERT INTO `bay_product_color` VALUES (54, 'Кедр темный');
INSERT INTO `bay_product_color` VALUES (55, 'Кедр Шоколадный');
INSERT INTO `bay_product_color` VALUES (56, 'Дуб белый (текстурный)');
INSERT INTO `bay_product_color` VALUES (57, 'Черный молет');
INSERT INTO `bay_product_color` VALUES (58, 'Дуб Каньон Монумент темный');
INSERT INTO `bay_product_color` VALUES (59, 'Дуб Каньон Монумент светлый');
INSERT INTO `bay_product_color` VALUES (60, 'Неон Черный глянец');
INSERT INTO `bay_product_color` VALUES (61, 'Пепель (Серий)');
INSERT INTO `bay_product_color` VALUES (62, 'Ясень Рибейра Темный');
INSERT INTO `bay_product_color` VALUES (63, 'Синий');
INSERT INTO `bay_product_color` VALUES (64, 'Катхульт');
INSERT INTO `bay_product_color` VALUES (65, 'Арабика');
INSERT INTO `bay_product_color` VALUES (66, 'Цемент');
INSERT INTO `bay_product_color` VALUES (67, 'Королевский Синий');
INSERT INTO `bay_product_color` VALUES (68, 'Крем Цветочный');
INSERT INTO `bay_product_color` VALUES (69, 'Титан');
INSERT INTO `bay_product_color` VALUES (70, 'Бирюзовый');
INSERT INTO `bay_product_color` VALUES (71, 'Красный');
INSERT INTO `bay_product_color` VALUES (72, 'Розовый');
INSERT INTO `bay_product_color` VALUES (73, 'Салатовый');
INSERT INTO `bay_product_color` VALUES (74, 'Ледяное дерево');
INSERT INTO `bay_product_color` VALUES (75, 'Дуб Юкон');
INSERT INTO `bay_product_color` VALUES (76, 'Капучино (Азия мебель)');
INSERT INTO `bay_product_color` VALUES (77, 'Выбелленое дерево');
INSERT INTO `bay_product_color` VALUES (78, 'Крем глянец');
INSERT INTO `bay_product_color` VALUES (79, 'Ясмунд');
INSERT INTO `bay_product_color` VALUES (80, 'Белый молет');
INSERT INTO `bay_product_color` VALUES (81, 'Каньон песчаный');
INSERT INTO `bay_product_color` VALUES (82, 'Дуб Солсбери');
INSERT INTO `bay_product_color` VALUES (85, 'Махагон');
INSERT INTO `bay_product_color` VALUES (86, 'Белый гладки');
INSERT INTO `bay_product_color` VALUES (87, 'Орех Балтимор');
INSERT INTO `bay_product_color` VALUES (88, 'Фиолетовый');
INSERT INTO `bay_product_color` VALUES (89, 'Клен Танзай');
INSERT INTO `bay_product_color` VALUES (90, 'Неополис');
INSERT INTO `bay_product_color` VALUES (91, 'Платина');
INSERT INTO `bay_product_color` VALUES (92, 'Розовый Жемчуг');
INSERT INTO `bay_product_color` VALUES (93, 'Белый молет 1x19 (примой)');
INSERT INTO `bay_product_color` VALUES (94, 'Белый молет 1x36 (примой)');
INSERT INTO `bay_product_color` VALUES (95, 'Белый 1x19 (оволный)');
INSERT INTO `bay_product_color` VALUES (96, 'Кейптаун');
INSERT INTO `bay_product_color` VALUES (97, 'Манго');
INSERT INTO `bay_product_color` VALUES (98, 'Венге светлый');
INSERT INTO `bay_product_color` VALUES (134, 'саарал');
INSERT INTO `bay_product_color` VALUES (135, 'shine ungu');
INSERT INTO `bay_product_color` VALUES (136, 'Бор');
INSERT INTO `bay_product_color` VALUES (137, 'saaral');
INSERT INTO `bay_product_color` VALUES (138, 'сабой');
INSERT INTO `bay_product_color` VALUES (139, 'Белый');
INSERT INTO `bay_product_color` VALUES (140, 'Черновой');
INSERT INTO `bay_product_color` VALUES (141, 'ДСП');
INSERT INTO `bay_product_color` VALUES (142, 'ДСП (Проклодка)');
INSERT INTO `bay_product_color` VALUES (143, 'Дуб Делано');
INSERT INTO `bay_product_color` VALUES (144, 'Бермуда');
INSERT INTO `bay_product_color` VALUES (145, 'Сосна Исландия');
INSERT INTO `bay_product_color` VALUES (146, 'Имбирь');
INSERT INTO `bay_product_color` VALUES (147, 'Нурка');
INSERT INTO `bay_product_color` VALUES (148, 'Неон Белый глянец');
INSERT INTO `bay_product_color` VALUES (149, 'Мрамор Оникс');
INSERT INTO `bay_product_color` VALUES (150, 'Мрамор Бьянко (Каррара)');
INSERT INTO `bay_product_color` VALUES (151, 'Радика Фигурата 106');
INSERT INTO `bay_product_color` VALUES (152, 'Радика Фигурата 108');
INSERT INTO `bay_product_color` VALUES (153, 'Дуб Атланта');
INSERT INTO `bay_product_color` VALUES (154, 'Дуб Марсала');
INSERT INTO `bay_product_color` VALUES (155, 'Береза Алтайская');
INSERT INTO `bay_product_color` VALUES (156, 'X1');
INSERT INTO `bay_product_color` VALUES (157, 'Сабой келген');
INSERT INTO `bay_product_color` VALUES (159, 'КУСОК');

-- ----------------------------
-- Table structure for bay_product_measure
-- ----------------------------
DROP TABLE IF EXISTS `bay_product_measure`;
CREATE TABLE `bay_product_measure`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `measure_name` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `cat_id` bigint(20) NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `cat_id`(`cat_id`) USING BTREE,
  CONSTRAINT `bay_product_measure_ibfk_1` FOREIGN KEY (`cat_id`) REFERENCES `bay_product_category` (`id`) ON DELETE CASCADE ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 29 CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of bay_product_measure
-- ----------------------------
INSERT INTO `bay_product_measure` VALUES (1, '1x19', 9);
INSERT INTO `bay_product_measure` VALUES (2, '1x22', 9);
INSERT INTO `bay_product_measure` VALUES (3, '2750x1830', 3);
INSERT INTO `bay_product_measure` VALUES (5, '1x36', 9);
INSERT INTO `bay_product_measure` VALUES (6, '1x42', 9);
INSERT INTO `bay_product_measure` VALUES (7, '1.5x19', 9);
INSERT INTO `bay_product_measure` VALUES (8, '1.5x22', 9);
INSERT INTO `bay_product_measure` VALUES (9, '1.5x36', 9);
INSERT INTO `bay_product_measure` VALUES (10, '1.5x42', 9);
INSERT INTO `bay_product_measure` VALUES (11, '2x19', 9);
INSERT INTO `bay_product_measure` VALUES (12, '2x22', 9);
INSERT INTO `bay_product_measure` VALUES (13, '2x36', 9);
INSERT INTO `bay_product_measure` VALUES (14, '2x42', 9);
INSERT INTO `bay_product_measure` VALUES (15, '0.8x19', 9);
INSERT INTO `bay_product_measure` VALUES (16, '0.8x22', 9);
INSERT INTO `bay_product_measure` VALUES (17, '0.8x36', 9);
INSERT INTO `bay_product_measure` VALUES (18, '0.8x42', 9);
INSERT INTO `bay_product_measure` VALUES (19, '2500x1830', 3);
INSERT INTO `bay_product_measure` VALUES (22, '2x45', 9);
INSERT INTO `bay_product_measure` VALUES (23, '2410x1210', 3);
INSERT INTO `bay_product_measure` VALUES (24, '2750 x 1700', 6);
INSERT INTO `bay_product_measure` VALUES (25, '2500 x 2070', 4);
INSERT INTO `bay_product_measure` VALUES (28, '2500x1830', 3);
INSERT INTO `bay_product_measure` VALUES (29, 'X', 13);

-- ----------------------------
-- Table structure for bay_pvh_kusok
-- ----------------------------
DROP TABLE IF EXISTS `bay_pvh_kusok`;
CREATE TABLE `bay_pvh_kusok`  (
  `kusok_id` bigint(20) NOT NULL AUTO_INCREMENT,
  `created_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP(0),
  `modi_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP(0) ON UPDATE CURRENT_TIMESTAMP(0),
  `user_id` bigint(20) NULL DEFAULT NULL,
  `total_kusok_price` double NULL DEFAULT 0,
  `order_number` varchar(50) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `kusok_status` int(11) NULL DEFAULT 0,
  PRIMARY KEY (`kusok_id`) USING BTREE,
  INDEX `user_id`(`user_id`) USING BTREE,
  CONSTRAINT `bay_pvh_kusok_ibfk_1` FOREIGN KEY (`user_id`) REFERENCES `banqtechcore_user` (`id`) ON DELETE SET NULL ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 28 CHARACTER SET = utf8 COLLATE = utf8_unicode_ci COMMENT = '0 - shine \r\n1- hiigdej baigaa \r\n2 - hiigdej duussan ' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of bay_pvh_kusok
-- ----------------------------
INSERT INTO `bay_pvh_kusok` VALUES (27, '2020-03-25 13:29:12', '2020-03-25 13:29:59', 23, 640, '2020000027', 2);

-- ----------------------------
-- Table structure for bay_pvh_user_rel
-- ----------------------------
DROP TABLE IF EXISTS `bay_pvh_user_rel`;
CREATE TABLE `bay_pvh_user_rel`  (
  `pvh_user_rel_id` bigint(20) NOT NULL AUTO_INCREMENT,
  `created_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP(0),
  `modi_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP(0) ON UPDATE CURRENT_TIMESTAMP(0),
  `detail_id` bigint(20) NULL DEFAULT NULL,
  `user_id` bigint(20) NULL DEFAULT NULL,
  `is_confirmed` int(11) NULL DEFAULT 0,
  `done_pvh_count` int(11) NULL DEFAULT 0,
  `confirmed_done_pvh_count` int(11) NULL DEFAULT 0,
  `is_active` int(11) NULL DEFAULT 0,
  `active_date` timestamp(0) NULL DEFAULT NULL,
  `im_active_date` timestamp(0) NULL DEFAULT NULL,
  PRIMARY KEY (`pvh_user_rel_id`) USING BTREE,
  INDEX `user_id`(`user_id`) USING BTREE,
  INDEX `detail_id`(`detail_id`) USING BTREE,
  CONSTRAINT `bay_pvh_user_rel_ibfk_1` FOREIGN KEY (`user_id`) REFERENCES `banqtechcore_user` (`id`) ON DELETE CASCADE ON UPDATE RESTRICT,
  CONSTRAINT `bay_pvh_user_rel_ibfk_2` FOREIGN KEY (`detail_id`) REFERENCES `bay_delproduct_rel_detail` (`id`) ON DELETE CASCADE ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of bay_pvh_user_rel
-- ----------------------------
INSERT INTO `bay_pvh_user_rel` VALUES (63, '2020-03-25 13:29:18', '2020-03-25 13:29:59', 160, 29, 0, 0, 4, 1, NULL, NULL);
INSERT INTO `bay_pvh_user_rel` VALUES (64, '2020-03-25 13:29:29', '2020-03-25 13:29:59', 160, 30, 1, 0, 4, 1, NULL, NULL);
INSERT INTO `bay_pvh_user_rel` VALUES (71, '2020-05-09 02:16:01', '2020-05-09 02:16:07', 169, 28, 1, 0, 4, 1, NULL, NULL);

-- ----------------------------
-- Table structure for bay_pvh_user_rel_confirm
-- ----------------------------
DROP TABLE IF EXISTS `bay_pvh_user_rel_confirm`;
CREATE TABLE `bay_pvh_user_rel_confirm`  (
  `pvh_confirm_id` bigint(20) NOT NULL AUTO_INCREMENT,
  `created_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP(0),
  `modi_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP(0),
  `is_confirmed` int(11) NULL DEFAULT 0,
  `pvh_user_rel_id` bigint(20) NULL DEFAULT NULL,
  `user_id` bigint(20) NULL DEFAULT NULL,
  PRIMARY KEY (`pvh_confirm_id`) USING BTREE,
  INDEX `user_id`(`user_id`) USING BTREE,
  INDEX `pvh_user_rel_id`(`pvh_user_rel_id`) USING BTREE,
  CONSTRAINT `bay_pvh_user_rel_confirm_ibfk_1` FOREIGN KEY (`user_id`) REFERENCES `banqtechcore_user` (`id`) ON DELETE CASCADE ON UPDATE RESTRICT,
  CONSTRAINT `bay_pvh_user_rel_confirm_ibfk_2` FOREIGN KEY (`pvh_user_rel_id`) REFERENCES `bay_pvh_user_rel` (`pvh_user_rel_id`) ON DELETE CASCADE ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 14 CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of bay_pvh_user_rel_confirm
-- ----------------------------
INSERT INTO `bay_pvh_user_rel_confirm` VALUES (11, '2020-03-25 13:29:29', '2020-03-25 13:29:29', 1, 64, 29);
INSERT INTO `bay_pvh_user_rel_confirm` VALUES (12, '2020-03-25 13:29:29', '2020-03-25 13:29:29', 0, 63, 30);

-- ----------------------------
-- Table structure for bay_user_loan
-- ----------------------------
DROP TABLE IF EXISTS `bay_user_loan`;
CREATE TABLE `bay_user_loan`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `is_comp` int(11) NULL DEFAULT 0,
  `loan_price` double NULL DEFAULT 0,
  `del_id` bigint(20) NULL DEFAULT NULL,
  `user_id` bigint(20) NULL DEFAULT NULL,
  `description` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `created_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP(0),
  `modi_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP(0) ON UPDATE CURRENT_TIMESTAMP(0),
  `loan_accept_user_id` bigint(20) NULL DEFAULT NULL,
  `comp_date` timestamp(0) NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `user_id`(`user_id`) USING BTREE,
  INDEX `del_id`(`del_id`) USING BTREE,
  CONSTRAINT `bay_user_loan_ibfk_1` FOREIGN KEY (`user_id`) REFERENCES `banqtechcore_user` (`id`) ON DELETE CASCADE ON UPDATE RESTRICT,
  CONSTRAINT `bay_user_loan_ibfk_2` FOREIGN KEY (`del_id`) REFERENCES `del_delivery` (`id`) ON DELETE CASCADE ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for bay_user_loan_out
-- ----------------------------
DROP TABLE IF EXISTS `bay_user_loan_out`;
CREATE TABLE `bay_user_loan_out`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `is_comp` int(11) NULL DEFAULT 0,
  `loan_price` double NULL DEFAULT 0,
  `del_id` bigint(20) NULL DEFAULT NULL,
  `user_id` bigint(20) NULL DEFAULT NULL,
  `description` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `created_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP(0),
  `modi_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP(0) ON UPDATE CURRENT_TIMESTAMP(0),
  `loan_accept_user_id` bigint(20) NULL DEFAULT NULL,
  `comp_date` timestamp(0) NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `user_id`(`user_id`) USING BTREE,
  INDEX `del_id`(`del_id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 177 CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of bay_user_loan_out
-- ----------------------------
INSERT INTO `bay_user_loan_out` VALUES (131, 0, 900, NULL, 25, 'fff', '2020-01-16 21:24:54', '2020-01-16 21:24:54', 1, NULL);
INSERT INTO `bay_user_loan_out` VALUES (132, 0, 100, NULL, 25, 'ene bol busgui chinii zurag ', '2020-01-16 21:25:29', '2020-01-16 21:25:29', 1, NULL);
INSERT INTO `bay_user_loan_out` VALUES (133, 0, 400, NULL, 25, 'sain bn shde ', '2020-01-16 21:32:13', '2020-01-16 21:32:13', 1, NULL);
INSERT INTO `bay_user_loan_out` VALUES (134, 0, 400, NULL, 25, 'sain bn shde ', '2020-01-16 21:33:17', '2020-01-16 21:33:17', 1, NULL);
INSERT INTO `bay_user_loan_out` VALUES (135, 0, 100, NULL, 25, 'dd', '2020-01-16 21:58:14', '2020-01-16 21:58:14', 1, NULL);
INSERT INTO `bay_user_loan_out` VALUES (136, 0, 0, NULL, 25, 'system', '2020-01-16 22:37:49', '2020-01-16 22:37:49', 1, NULL);
INSERT INTO `bay_user_loan_out` VALUES (137, 0, 0, NULL, 25, 'system', '2020-01-16 22:38:18', '2020-01-16 22:38:18', 1, NULL);
INSERT INTO `bay_user_loan_out` VALUES (138, 0, 0, NULL, 25, 'system', '2020-01-16 22:41:08', '2020-01-16 22:41:08', 1, NULL);
INSERT INTO `bay_user_loan_out` VALUES (139, 0, 0, NULL, 25, 'system', '2020-01-16 22:42:37', '2020-01-16 22:42:37', 1, NULL);
INSERT INTO `bay_user_loan_out` VALUES (140, 0, 0, NULL, 25, 'system', '2020-01-16 22:45:18', '2020-01-16 22:45:18', 1, NULL);
INSERT INTO `bay_user_loan_out` VALUES (141, 0, 0, NULL, 25, 'system', '2020-01-16 22:53:43', '2020-01-16 22:53:43', 1, NULL);
INSERT INTO `bay_user_loan_out` VALUES (142, 0, 0, NULL, 25, 'system', '2020-01-16 22:54:46', '2020-01-16 22:54:46', 1, NULL);
INSERT INTO `bay_user_loan_out` VALUES (143, 0, 0, NULL, 25, 'system', '2020-01-16 23:02:01', '2020-01-16 23:02:01', 1, NULL);
INSERT INTO `bay_user_loan_out` VALUES (144, 0, 0, NULL, 25, 'system', '2020-01-16 23:14:13', '2020-01-16 23:14:13', 1, NULL);
INSERT INTO `bay_user_loan_out` VALUES (145, 0, 0, NULL, 25, 'system', '2020-01-16 23:22:52', '2020-01-16 23:22:52', 1, NULL);
INSERT INTO `bay_user_loan_out` VALUES (146, 0, 0, NULL, 25, 'system', '2020-01-16 23:24:27', '2020-01-16 23:24:27', 1, NULL);
INSERT INTO `bay_user_loan_out` VALUES (147, 0, 0, NULL, 25, 'system', '2020-01-17 15:30:14', '2020-01-17 15:30:14', 1, NULL);
INSERT INTO `bay_user_loan_out` VALUES (148, 0, 0, NULL, 25, 'system', '2020-01-17 15:34:16', '2020-01-17 15:34:16', 1, NULL);
INSERT INTO `bay_user_loan_out` VALUES (149, 0, 0, NULL, 25, 'system', '2020-01-17 15:36:06', '2020-01-17 15:36:06', 1, NULL);
INSERT INTO `bay_user_loan_out` VALUES (150, 0, 0, NULL, 25, 'system', '2020-01-17 15:37:45', '2020-01-17 15:37:45', 1, NULL);
INSERT INTO `bay_user_loan_out` VALUES (151, 0, 0, NULL, 25, 'system', '2020-01-17 15:38:50', '2020-01-17 15:38:50', 1, NULL);
INSERT INTO `bay_user_loan_out` VALUES (152, 0, 0, NULL, 25, 'system', '2020-01-17 15:40:47', '2020-01-17 15:40:47', 1, NULL);
INSERT INTO `bay_user_loan_out` VALUES (153, 0, 0, NULL, 25, 'system', '2020-01-17 15:48:31', '2020-01-17 15:48:31', 1, NULL);
INSERT INTO `bay_user_loan_out` VALUES (154, 0, 0, NULL, 25, 'system', '2020-01-17 15:49:20', '2020-01-17 15:49:20', 1, NULL);
INSERT INTO `bay_user_loan_out` VALUES (155, 0, 0, NULL, 25, 'system', '2020-01-17 15:49:48', '2020-01-17 15:49:48', 1, NULL);
INSERT INTO `bay_user_loan_out` VALUES (156, 0, 0, NULL, 25, 'system', '2020-01-17 15:50:09', '2020-01-17 15:50:09', 1, NULL);
INSERT INTO `bay_user_loan_out` VALUES (157, 0, 0, NULL, 25, 'system', '2020-01-17 15:51:26', '2020-01-17 15:51:26', 1, NULL);
INSERT INTO `bay_user_loan_out` VALUES (158, 0, 0, NULL, 25, 'system', '2020-01-17 16:19:42', '2020-01-17 16:19:42', 1, NULL);
INSERT INTO `bay_user_loan_out` VALUES (159, 0, 0, NULL, 23, 'system', '2020-01-17 16:42:54', '2020-01-17 16:42:54', 1, NULL);
INSERT INTO `bay_user_loan_out` VALUES (160, 0, 0, NULL, 25, 'system', '2020-01-17 16:43:57', '2020-01-17 16:43:57', 1, NULL);
INSERT INTO `bay_user_loan_out` VALUES (161, 0, 0, NULL, 22, 'system', '2020-01-18 23:16:21', '2020-01-18 23:16:21', 1, NULL);
INSERT INTO `bay_user_loan_out` VALUES (162, 0, 0, NULL, 24, 'system', '2020-01-19 15:30:56', '2020-01-19 15:30:56', 1, NULL);
INSERT INTO `bay_user_loan_out` VALUES (163, 0, 0, NULL, 24, 'system', '2020-01-19 15:33:01', '2020-01-19 15:33:01', 1, NULL);
INSERT INTO `bay_user_loan_out` VALUES (164, 0, 0, NULL, 24, 'system', '2020-01-19 15:37:44', '2020-01-19 15:37:44', 1, NULL);
INSERT INTO `bay_user_loan_out` VALUES (165, 0, 0, NULL, 24, 'system', '2020-01-19 15:40:19', '2020-01-19 15:40:19', 1, NULL);
INSERT INTO `bay_user_loan_out` VALUES (166, 0, 0, NULL, 25, 'system', '2020-01-19 15:43:39', '2020-01-19 15:43:39', 1, NULL);
INSERT INTO `bay_user_loan_out` VALUES (167, 0, 0, NULL, 24, 'system', '2020-01-19 15:46:21', '2020-01-19 15:46:21', 1, NULL);
INSERT INTO `bay_user_loan_out` VALUES (168, 0, 0, NULL, 22, 'system', '2020-01-19 15:47:47', '2020-01-19 15:47:47', 1, NULL);
INSERT INTO `bay_user_loan_out` VALUES (169, 0, 0, NULL, 24, 'system', '2020-01-19 15:48:08', '2020-01-19 15:48:08', 1, NULL);
INSERT INTO `bay_user_loan_out` VALUES (170, 0, 0, NULL, 24, 'system', '2020-01-19 15:54:30', '2020-01-19 15:54:30', 1, NULL);
INSERT INTO `bay_user_loan_out` VALUES (171, 0, 0, NULL, 24, 'system', '2020-01-19 21:44:14', '2020-01-19 21:44:14', 1, NULL);
INSERT INTO `bay_user_loan_out` VALUES (172, 0, 0, NULL, 25, 'system', '2020-01-19 21:45:48', '2020-01-19 21:45:48', 1, NULL);
INSERT INTO `bay_user_loan_out` VALUES (173, 0, 0, NULL, 25, 'system', '2020-01-19 23:09:56', '2020-01-19 23:09:56', 1, NULL);
INSERT INTO `bay_user_loan_out` VALUES (174, 0, 0, NULL, 24, 'system', '2020-01-19 23:10:46', '2020-01-19 23:10:46', 1, NULL);
INSERT INTO `bay_user_loan_out` VALUES (175, 0, 0, NULL, 24, 'system', '2020-01-19 23:33:45', '2020-01-19 23:33:45', 1, NULL);
INSERT INTO `bay_user_loan_out` VALUES (176, 0, 0, NULL, 24, 'system', '2020-01-20 02:07:48', '2020-01-20 02:07:48', 1, NULL);
INSERT INTO `bay_user_loan_out` VALUES (177, 0, 0, NULL, 24, 'system', '2020-01-30 19:31:33', '2020-01-30 19:31:33', 1, NULL);

-- ----------------------------
-- Table structure for bay_user_salary_calculation
-- ----------------------------
DROP TABLE IF EXISTS `bay_user_salary_calculation`;
CREATE TABLE `bay_user_salary_calculation`  (
  `calculation_id` bigint(20) NOT NULL AUTO_INCREMENT,
  `user_id` bigint(20) NULL DEFAULT NULL,
  `created_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP(0),
  `modi_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP(0),
  `calculation_date` timestamp(0) NULL DEFAULT NULL,
  `is_confirmed` int(11) NULL DEFAULT 0,
  `total_assigned_salary` double NULL DEFAULT 0,
  `by_cash` double NULL DEFAULT 0,
  `by_card` double NULL DEFAULT 0,
  `current_balance` double NULL DEFAULT 0,
  `current_assigned_salary` double NULL DEFAULT 0,
  `calc_begin_date` timestamp(0) NULL DEFAULT NULL,
  `calc_end_date` timestamp(0) NULL DEFAULT NULL,
  `bonus_salary` double NULL DEFAULT 0,
  `tax_salary` double NULL DEFAULT 0,
  `tax_description` varchar(1000) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `bonus_description` varchar(1000) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `list_salary_sum` double NULL DEFAULT 0,
  `work_salary_sum` double NULL DEFAULT 0,
  `pvh_salary_sum` double NULL DEFAULT 0,
  PRIMARY KEY (`calculation_id`) USING BTREE,
  INDEX `user_id`(`user_id`) USING BTREE,
  CONSTRAINT `bay_user_salary_calculation_ibfk_1` FOREIGN KEY (`user_id`) REFERENCES `banqtechcore_user` (`id`) ON DELETE CASCADE ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 140 CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of bay_user_salary_calculation
-- ----------------------------
INSERT INTO `bay_user_salary_calculation` VALUES (138, 29, '2020-05-07 01:29:39', '2020-05-07 01:37:09', NULL, 0, 150, 70, 10, 70, 150, '2020-05-07 00:00:00', '2020-05-07 00:00:00', 100, 70, NULL, NULL, 100, 0, 0);
INSERT INTO `bay_user_salary_calculation` VALUES (139, 29, '2020-05-07 01:40:44', '2020-05-07 01:40:44', NULL, 0, 1350, 100, 0, 1250, 200, '2020-05-07 00:00:00', '2020-05-07 00:00:00', 100, 100, NULL, NULL, 100, 1250, 0);
INSERT INTO `bay_user_salary_calculation` VALUES (140, 29, '2020-05-07 01:56:21', '2020-05-07 01:59:16', NULL, 0, 1000, 100, 900, 0, 1100, '2020-05-07 00:00:00', '2020-05-07 00:00:00', 20, 100, NULL, NULL, 1000, 0, 0);
INSERT INTO `bay_user_salary_calculation` VALUES (141, 29, '2020-05-09 01:28:58', '2020-05-09 01:28:59', NULL, 0, 800, 800, 0, 0, 800, '2020-05-09 00:00:00', '2020-05-09 00:00:00', 0, 0, NULL, NULL, 200, 600, NULL);

-- ----------------------------
-- Table structure for bay_warehouse_product_out_rel
-- ----------------------------
DROP TABLE IF EXISTS `bay_warehouse_product_out_rel`;
CREATE TABLE `bay_warehouse_product_out_rel`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `created_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP(0),
  `modi_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP(0) ON UPDATE CURRENT_TIMESTAMP(0),
  `user_id` bigint(20) NULL DEFAULT NULL,
  `update_user_id` bigint(20) NULL DEFAULT NULL,
  `warehouse_id` bigint(20) NULL DEFAULT NULL,
  `product_id` bigint(20) NULL DEFAULT NULL,
  `product_count` int(11) NULL DEFAULT 0,
  `product_price` double NULL DEFAULT 0,
  `defination` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `is_new` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT '0',
  `charge_off_date` timestamp(0) NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `product_id`(`product_id`) USING BTREE,
  INDEX `bay_warehouse_product_out_rel_ibfk_3`(`warehouse_id`) USING BTREE,
  CONSTRAINT `bay_warehouse_product_out_rel_ibfk_1` FOREIGN KEY (`product_id`) REFERENCES `del_delivery_product` (`id`) ON DELETE CASCADE ON UPDATE RESTRICT,
  CONSTRAINT `bay_warehouse_product_out_rel_ibfk_3` FOREIGN KEY (`warehouse_id`) REFERENCES `del_warehouse` (`id`) ON DELETE CASCADE ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 479 CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of bay_warehouse_product_out_rel
-- ----------------------------
INSERT INTO `bay_warehouse_product_out_rel` VALUES (202, '2020-02-19 13:14:15', '2020-02-19 13:14:15', NULL, NULL, 33, 21, 1, 9200, 'ordering', '0', '2020-02-19 13:14:15');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (203, '2020-02-19 13:14:42', '2020-02-19 13:14:42', NULL, NULL, 33, 21, 5, 9200, 'ordering', '0', '2020-02-19 13:14:42');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (204, '2020-02-19 14:23:32', '2020-02-19 14:23:32', NULL, NULL, 33, 81, 5, 10000, 'ordering', '0', '2020-02-19 14:23:32');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (206, '2020-02-23 16:43:15', '2020-02-23 16:43:15', NULL, NULL, 33, 21, 10, 9200, 'ordering', '0', '2020-02-23 16:43:15');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (207, '2020-03-03 23:32:25', '2020-03-03 23:32:25', NULL, NULL, 33, 126, 6, 80, 'ordering', '0', '2020-03-03 23:32:25');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (208, '2020-03-06 20:32:09', '2020-03-06 20:32:09', NULL, NULL, 33, 126, 1, 80, 'ordering', '0', '2020-03-06 20:32:09');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (209, '2020-03-08 19:26:32', '2020-03-08 19:26:32', NULL, NULL, 33, 135, 11, 10000, 'ordering', '0', '2020-03-08 19:26:32');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (210, '2020-03-08 19:28:54', '2020-03-08 19:28:54', NULL, NULL, 33, 135, 11, 10000, 'ordering', '0', '2020-03-08 19:28:54');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (211, '2020-03-08 19:29:36', '2020-03-08 19:29:36', NULL, NULL, 33, 135, 11, 10000, 'ordering', '0', '2020-03-08 19:29:36');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (212, '2020-03-08 19:30:37', '2020-03-08 19:30:37', NULL, NULL, 33, 135, 11, 10000, 'ordering', '0', '2020-03-08 19:30:37');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (213, '2020-03-08 19:31:21', '2020-03-08 19:31:21', NULL, NULL, 33, 21, 3, 9200, 'ordering', '0', '2020-03-08 19:31:21');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (214, '2020-03-08 19:40:59', '2020-03-08 19:40:59', NULL, NULL, 33, 146, 1, 10000, 'ordering', '0', '2020-03-08 19:40:59');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (215, '2020-03-08 19:51:01', '2020-03-08 19:51:01', NULL, NULL, 33, 146, 1, 10000, 'ordering', '0', '2020-03-08 19:51:01');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (216, '2020-03-08 19:54:40', '2020-03-08 19:54:40', NULL, NULL, 33, 146, 1, 10000, 'ordering', '0', '2020-03-08 19:54:40');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (217, '2020-03-08 19:57:52', '2020-03-08 19:57:52', NULL, NULL, 33, 146, 1, 10000, 'ordering', '0', '2020-03-08 19:57:52');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (218, '2020-03-08 19:59:51', '2020-03-08 19:59:51', NULL, NULL, 33, 146, 1, 10000, 'ordering', '0', '2020-03-08 19:59:51');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (219, '2020-03-08 20:02:33', '2020-03-08 20:02:33', NULL, NULL, 33, 146, 1, 10000, 'ordering', '0', '2020-03-08 20:02:33');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (220, '2020-03-08 20:03:21', '2020-03-08 20:03:21', NULL, NULL, 33, 146, 1, 10000, 'ordering', '0', '2020-03-08 20:03:21');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (221, '2020-03-08 20:07:07', '2020-03-08 20:07:07', NULL, NULL, 33, 146, 1, 10000, 'ordering', '0', '2020-03-08 20:07:07');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (222, '2020-03-08 20:12:12', '2020-03-08 20:12:12', NULL, NULL, 33, 146, 1, 10000, 'ordering', '0', '2020-03-08 20:12:12');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (223, '2020-03-08 20:16:49', '2020-03-08 20:16:49', NULL, NULL, 33, 146, 1, 10000, 'ordering', '0', '2020-03-08 20:16:49');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (224, '2020-03-08 20:20:49', '2020-03-08 20:20:49', NULL, NULL, 33, 146, 1, 10000, 'ordering', '0', '2020-03-08 20:20:49');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (225, '2020-03-08 20:22:36', '2020-03-08 20:22:36', NULL, NULL, 33, 146, 1, 10000, 'ordering', '0', '2020-03-08 20:22:36');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (226, '2020-03-08 20:34:20', '2020-03-08 20:34:20', NULL, NULL, 33, 146, 11, 10000, 'ordering', '0', '2020-03-08 20:34:20');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (227, '2020-03-08 20:34:42', '2020-03-08 20:34:42', NULL, NULL, 33, 146, 11, 10000, 'ordering', '0', '2020-03-08 20:34:42');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (228, '2020-03-09 13:51:34', '2020-03-09 13:51:34', NULL, NULL, 33, 146, 11, 10000, 'ordering', '0', '2020-03-09 13:51:34');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (229, '2020-03-09 13:51:44', '2020-03-09 13:51:44', NULL, NULL, 33, 146, 11, 10000, 'ordering', '0', '2020-03-09 13:51:44');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (230, '2020-03-10 00:02:21', '2020-03-10 00:02:21', NULL, NULL, 33, 146, 1, 10000, 'ordering', '0', '2020-03-10 00:02:21');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (231, '2020-03-10 00:06:09', '2020-03-10 00:06:09', NULL, NULL, 33, 135, 1, 10000, 'ordering', '0', '2020-03-10 00:06:09');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (232, '2020-03-10 00:07:27', '2020-03-10 00:07:27', NULL, NULL, 33, 102, 1, 9200, 'ordering', '0', '2020-03-10 00:07:27');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (233, '2020-03-10 00:35:38', '2020-03-10 00:35:38', NULL, NULL, 33, 46, 1, 10000, 'ordering', '0', '2020-03-10 00:35:38');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (234, '2020-03-10 00:38:54', '2020-03-10 00:38:54', NULL, NULL, 33, 102, 1, 9200, 'ordering', '0', '2020-03-10 00:38:54');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (235, '2020-03-10 00:39:46', '2020-03-10 00:39:46', NULL, NULL, 33, 135, 1, 10000, 'ordering', '0', '2020-03-10 00:39:46');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (236, '2020-03-10 00:54:47', '2020-03-10 00:54:47', NULL, NULL, 33, 46, 1, 10000, 'ordering', '0', '2020-03-10 00:54:47');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (237, '2020-03-10 00:59:10', '2020-03-10 00:59:10', NULL, NULL, 33, 46, 1, 10000, 'ordering', '0', '2020-03-10 00:59:10');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (238, '2020-03-10 01:02:21', '2020-03-10 01:02:21', NULL, NULL, 33, 102, 1, 9200, 'ordering', '0', '2020-03-10 01:02:21');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (239, '2020-03-10 01:04:25', '2020-03-10 01:04:25', NULL, NULL, 33, 146, 1, 10000, 'ordering', '0', '2020-03-10 01:04:25');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (240, '2020-03-10 01:07:17', '2020-03-10 01:07:17', NULL, NULL, 33, 135, 4, 10000, 'ordering', '0', '2020-03-10 01:07:17');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (241, '2020-03-10 01:07:50', '2020-03-10 01:07:50', NULL, NULL, 33, 135, 4, 10000, 'ordering', '0', '2020-03-10 01:07:50');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (242, '2020-03-10 01:11:16', '2020-03-10 01:11:16', NULL, NULL, 33, 113, 5, 9700, 'ordering', '0', '2020-03-10 01:11:16');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (243, '2020-03-10 01:11:35', '2020-03-10 01:11:35', NULL, NULL, 33, 113, 5, 9700, 'ordering', '0', '2020-03-10 01:11:35');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (244, '2020-03-10 01:11:57', '2020-03-10 01:11:57', NULL, NULL, 33, 113, 5, 9700, 'ordering', '0', '2020-03-10 01:11:57');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (245, '2020-03-10 01:22:44', '2020-03-10 01:22:44', NULL, NULL, 33, 135, 5, 10000, 'ordering', '0', '2020-03-10 01:22:44');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (246, '2020-03-10 01:22:48', '2020-03-10 01:22:48', NULL, NULL, 33, 135, 5, 10000, 'ordering', '0', '2020-03-10 01:22:48');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (247, '2020-03-10 01:22:54', '2020-03-10 01:22:54', NULL, NULL, 33, 135, 5, 10000, 'ordering', '0', '2020-03-10 01:22:54');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (248, '2020-03-10 01:23:55', '2020-03-10 01:23:55', NULL, NULL, 33, 64, 2, 9400, 'ordering', '0', '2020-03-10 01:23:55');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (249, '2020-03-10 01:24:00', '2020-03-10 01:24:00', NULL, NULL, 33, 64, 2, 9400, 'ordering', '0', '2020-03-10 01:24:00');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (250, '2020-03-10 01:26:48', '2020-03-10 01:26:48', NULL, NULL, 33, 47, 3, 10000, 'ordering', '0', '2020-03-10 01:26:48');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (251, '2020-03-10 01:26:52', '2020-03-10 01:26:52', NULL, NULL, 33, 47, 3, 10000, 'ordering', '0', '2020-03-10 01:26:52');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (252, '2020-03-10 01:26:55', '2020-03-10 01:26:55', NULL, NULL, 33, 47, 3, 10000, 'ordering', '0', '2020-03-10 01:26:55');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (253, '2020-03-10 01:27:58', '2020-03-10 01:27:58', NULL, NULL, 33, 146, 5, 10000, 'ordering', '0', '2020-03-10 01:27:58');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (254, '2020-03-10 01:30:58', '2020-03-10 01:30:58', NULL, NULL, 33, 64, 3, 9400, 'ordering', '0', '2020-03-10 01:30:58');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (255, '2020-03-10 01:31:03', '2020-03-10 01:31:03', NULL, NULL, 33, 64, 3, 9400, 'ordering', '0', '2020-03-10 01:31:03');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (256, '2020-03-10 01:31:09', '2020-03-10 01:31:09', NULL, NULL, 33, 53, 1, 9700, 'ordering', '0', '2020-03-10 01:31:09');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (257, '2020-03-10 01:31:16', '2020-03-10 01:31:16', NULL, NULL, 33, 86, 6, 11000, 'ordering', '0', '2020-03-10 01:31:16');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (258, '2020-03-10 01:31:36', '2020-03-10 01:31:36', NULL, NULL, 33, 86, 6, 11000, 'ordering', '0', '2020-03-10 01:31:36');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (259, '2020-03-10 01:31:39', '2020-03-10 01:31:39', NULL, NULL, 33, 86, 6, 11000, 'ordering', '0', '2020-03-10 01:31:39');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (260, '2020-03-10 01:31:43', '2020-03-10 01:31:43', NULL, NULL, 33, 86, 6, 11000, 'ordering', '0', '2020-03-10 01:31:43');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (261, '2020-03-10 01:33:15', '2020-03-10 01:33:15', NULL, NULL, 33, 135, 2, 10000, 'ordering', '0', '2020-03-10 01:33:15');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (262, '2020-03-10 01:33:49', '2020-03-10 01:33:49', NULL, NULL, 33, 135, 2, 10000, 'ordering', '0', '2020-03-10 01:33:49');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (263, '2020-03-10 19:41:59', '2020-03-10 19:41:59', NULL, NULL, 33, 64, 10, 9400, 'ordering', '0', '2020-03-10 19:41:59');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (264, '2020-03-10 19:45:44', '2020-03-10 19:45:44', NULL, NULL, 33, 64, 10, 9400, 'ordering', '0', '2020-03-10 19:45:44');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (265, '2020-03-10 19:49:14', '2020-03-10 19:49:14', NULL, NULL, 33, 64, 10, 9400, 'ordering', '0', '2020-03-10 19:49:14');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (266, '2020-03-10 19:49:29', '2020-03-10 19:49:29', NULL, NULL, 33, 64, 10, 9400, 'ordering', '0', '2020-03-10 19:49:29');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (267, '2020-03-10 19:50:28', '2020-03-10 19:50:28', NULL, NULL, 33, 64, 10, 9400, 'ordering', '0', '2020-03-10 19:50:28');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (268, '2020-03-10 19:52:26', '2020-03-10 19:52:26', NULL, NULL, 33, 64, 10, 9400, 'ordering', '0', '2020-03-10 19:52:26');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (269, '2020-03-10 19:56:17', '2020-03-10 19:56:17', NULL, NULL, 33, 64, 10, 9400, 'ordering', '0', '2020-03-10 19:56:17');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (270, '2020-03-10 19:56:59', '2020-03-10 19:56:59', NULL, NULL, 33, 64, 10, 9400, 'ordering', '0', '2020-03-10 19:56:59');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (271, '2020-03-10 20:08:40', '2020-03-10 20:08:40', NULL, NULL, 33, 55, 10, 9400, 'ordering', '0', '2020-03-10 20:08:40');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (272, '2020-03-10 20:08:49', '2020-03-10 20:08:49', NULL, NULL, 33, 55, 10, 9400, 'ordering', '0', '2020-03-10 20:08:49');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (273, '2020-03-10 20:13:15', '2020-03-10 20:13:15', NULL, NULL, 33, 46, 2, 10000, 'ordering', '0', '2020-03-10 20:13:15');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (274, '2020-03-10 20:24:59', '2020-03-10 20:24:59', NULL, NULL, 33, 135, 10, 10000, 'ordering', '0', '2020-03-10 20:24:59');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (277, '2020-03-12 22:00:14', '2020-03-12 22:00:14', NULL, NULL, 33, 64, 1, 9400, 'ordering', '0', '2020-03-12 22:00:14');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (278, '2020-03-13 00:53:49', '2020-03-13 00:53:49', NULL, NULL, 33, 87, 1, 9700, 'ordering', '0', '2020-03-13 00:53:49');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (279, '2020-03-13 02:07:07', '2020-03-13 02:07:07', NULL, NULL, 33, 87, 3, 9700, 'ordering', '0', '2020-03-13 02:07:07');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (280, '2020-03-13 02:23:37', '2020-03-13 02:23:37', NULL, NULL, 33, 46, 20, 10000, 'ordering', '0', '2020-03-13 02:23:37');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (281, '2020-03-13 02:26:31', '2020-03-13 02:26:31', NULL, NULL, 33, 46, 20, 10000, 'ordering', '0', '2020-03-13 02:26:31');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (282, '2020-03-13 02:26:56', '2020-03-13 02:26:56', NULL, NULL, 33, 46, 20, 10000, 'ordering', '0', '2020-03-13 02:26:56');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (283, '2020-03-13 02:37:24', '2020-03-13 02:37:24', NULL, NULL, 33, 46, 1, 10000, 'ordering', '0', '2020-03-13 02:37:24');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (284, '2020-03-13 12:53:02', '2020-03-13 12:53:02', NULL, NULL, 33, 46, 6, 10000, 'ordering', '0', '2020-03-13 12:53:02');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (285, '2020-03-13 14:09:12', '2020-03-13 14:09:12', NULL, NULL, 33, 47, 100, 10000, 'ordering', '0', '2020-03-13 14:09:12');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (286, '2020-03-13 14:16:05', '2020-03-13 14:16:05', NULL, NULL, 33, 47, 2, 10000, 'ordering', '0', '2020-03-13 14:16:05');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (287, '2020-03-13 14:50:45', '2020-03-13 14:50:45', NULL, NULL, 33, 71, 50, 9700, 'ordering', '0', '2020-03-13 14:50:45');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (288, '2020-03-13 14:53:40', '2020-03-13 14:53:40', NULL, NULL, 33, 71, 1, 9700, 'ordering', '0', '2020-03-13 14:53:40');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (289, '2020-03-13 14:54:13', '2020-03-13 14:54:13', NULL, NULL, 33, 71, 50, 9700, 'ordering', '0', '2020-03-13 14:54:13');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (290, '2020-03-13 14:54:24', '2020-03-13 14:54:24', NULL, NULL, 33, 71, 50, 9700, 'ordering', '0', '2020-03-13 14:54:24');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (291, '2020-03-13 15:46:27', '2020-03-13 15:46:27', NULL, NULL, 33, 33, 100, 10000, 'ordering', '0', '2020-03-13 15:46:27');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (292, '2020-03-13 15:47:51', '2020-03-13 15:47:51', NULL, NULL, 33, 33, 2, 10000, 'ordering', '0', '2020-03-13 15:47:51');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (293, '2020-03-13 15:48:14', '2020-03-13 15:48:14', NULL, NULL, 33, 33, 100, 10000, 'ordering', '0', '2020-03-13 15:48:14');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (294, '2020-03-13 15:49:30', '2020-03-13 15:49:30', NULL, NULL, 33, 112, 100, 11000, 'ordering', '0', '2020-03-13 15:49:30');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (295, '2020-03-13 15:52:12', '2020-03-13 15:52:12', NULL, NULL, 33, 112, 30, 11000, 'ordering', '0', '2020-03-13 15:52:12');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (296, '2020-03-13 15:55:03', '2020-03-13 15:55:03', NULL, NULL, 33, 69, 100, 9700, 'ordering', '0', '2020-03-13 15:55:03');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (297, '2020-03-13 15:57:29', '2020-03-13 15:57:29', NULL, NULL, 33, 69, 20, 9700, 'ordering', '0', '2020-03-13 15:57:29');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (298, '2020-03-13 16:11:48', '2020-03-13 16:11:48', NULL, NULL, 33, 69, 10, 9700, 'ordering', '0', '2020-03-13 16:11:48');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (299, '2020-03-13 16:13:17', '2020-03-13 16:13:17', NULL, NULL, 33, 69, 3, 9700, 'ordering', '0', '2020-03-13 16:13:17');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (300, '2020-03-13 16:18:32', '2020-03-13 16:18:32', NULL, NULL, 33, 113, 100, 9700, 'ordering', '0', '2020-03-13 16:18:32');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (301, '2020-03-13 16:19:42', '2020-03-13 16:19:42', NULL, NULL, 33, 113, 100, 9700, 'ordering', '0', '2020-03-13 16:19:42');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (302, '2020-03-13 16:21:21', '2020-03-13 16:21:21', NULL, NULL, 33, 113, 100, 9700, 'ordering', '0', '2020-03-13 16:21:21');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (303, '2020-03-13 16:26:20', '2020-03-13 16:26:20', NULL, NULL, 33, 87, 50, 9700, 'ordering', '0', '2020-03-13 16:26:20');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (304, '2020-03-13 16:27:48', '2020-03-13 16:27:48', NULL, NULL, 33, 87, 20, 9700, 'ordering', '0', '2020-03-13 16:27:48');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (305, '2020-03-13 20:03:46', '2020-03-13 20:03:46', NULL, NULL, 33, 135, 3, 10000, 'ordering', '0', '2020-03-13 20:03:46');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (306, '2020-03-13 20:04:29', '2020-03-13 20:04:29', NULL, NULL, 33, 135, 5, 10000, 'ordering', '0', '2020-03-13 20:04:29');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (307, '2020-03-13 20:04:55', '2020-03-13 20:04:55', NULL, NULL, 33, 135, 3, 10000, 'ordering', '0', '2020-03-13 20:04:55');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (308, '2020-03-13 20:26:38', '2020-03-13 20:26:38', NULL, NULL, 33, 70, 2, 9700, 'ordering', '0', '2020-03-13 20:26:38');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (309, '2020-03-13 20:27:07', '2020-03-13 20:27:07', NULL, NULL, 33, 70, 4, 9700, 'ordering', '0', '2020-03-13 20:27:07');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (310, '2020-03-13 20:27:44', '2020-03-13 20:27:44', NULL, NULL, 33, 70, 4, 9700, 'ordering', '0', '2020-03-13 20:27:44');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (311, '2020-03-13 20:49:23', '2020-03-13 20:49:23', NULL, NULL, 33, 71, 2, 9700, 'ordering', '0', '2020-03-13 20:49:23');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (312, '2020-03-13 20:56:04', '2020-03-13 20:56:04', NULL, NULL, 33, 83, 2, 10000, 'ordering', '0', '2020-03-13 20:56:04');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (313, '2020-03-13 20:56:40', '2020-03-13 20:56:40', NULL, NULL, 33, 83, 10, 10000, 'ordering', '0', '2020-03-13 20:56:40');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (314, '2020-03-13 20:57:39', '2020-03-13 20:57:39', NULL, NULL, 33, 83, 1, 10000, 'ordering', '0', '2020-03-13 20:57:39');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (315, '2020-03-13 20:58:19', '2020-03-13 20:58:19', NULL, NULL, 33, 83, 1, 10000, 'ordering', '0', '2020-03-13 20:58:19');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (316, '2020-03-13 21:15:12', '2020-03-13 21:15:12', NULL, NULL, 33, 55, 10, 9400, 'ordering', '0', '2020-03-13 21:15:12');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (317, '2020-03-13 21:16:54', '2020-03-13 21:16:54', NULL, NULL, 33, 55, 2, 9400, 'ordering', '0', '2020-03-13 21:16:54');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (318, '2020-03-13 21:18:21', '2020-03-13 21:18:21', NULL, NULL, 33, 55, 8, 9400, 'ordering', '0', '2020-03-13 21:18:21');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (319, '2020-03-13 21:21:03', '2020-03-13 21:21:03', NULL, NULL, 33, 70, 10, 9700, 'ordering', '0', '2020-03-13 21:21:03');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (320, '2020-03-13 21:24:08', '2020-03-13 21:24:08', NULL, NULL, 33, 53, 10, 9700, 'ordering', '0', '2020-03-13 21:24:08');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (321, '2020-03-13 21:24:26', '2020-03-13 21:24:26', NULL, NULL, 33, 43, 20, 9400, 'ordering', '0', '2020-03-13 21:24:26');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (322, '2020-03-13 21:27:36', '2020-03-13 21:27:36', NULL, NULL, 33, 43, 5, 9400, 'ordering', '0', '2020-03-13 21:27:36');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (323, '2020-03-13 21:28:03', '2020-03-13 21:28:03', NULL, NULL, 33, 43, 3, 9400, 'ordering', '0', '2020-03-13 21:28:03');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (324, '2020-03-13 21:29:38', '2020-03-13 21:29:38', NULL, NULL, 33, 43, 7, 9400, 'ordering', '0', '2020-03-13 21:29:38');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (325, '2020-03-13 21:41:18', '2020-03-13 21:41:18', NULL, NULL, 33, 151, 55, 9200, 'ordering', '0', '2020-03-13 21:41:18');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (326, '2020-03-13 21:45:18', '2020-03-13 21:45:18', NULL, NULL, 33, 131, 1, 3500, 'ordering', '0', '2020-03-13 21:45:18');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (327, '2020-03-14 14:54:24', '2020-03-14 14:54:24', NULL, NULL, 33, 112, 2, 11000, 'ordering', '0', '2020-03-14 14:54:24');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (330, '2020-03-14 15:09:07', '2020-03-14 15:09:07', NULL, NULL, 33, 112, 2, 11000, 'ordering', '0', '2020-03-14 15:09:07');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (331, '2020-03-14 15:09:51', '2020-03-14 15:09:51', NULL, NULL, 33, 112, 1, 11000, 'ordering', '0', '2020-03-14 15:09:51');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (332, '2020-03-14 15:19:39', '2020-03-14 15:19:39', NULL, NULL, 33, 49, 2, 11000, 'ordering', '0', '2020-03-14 15:19:39');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (333, '2020-03-14 15:20:16', '2020-03-14 15:20:16', NULL, NULL, 33, 49, 3, 11000, 'ordering', '0', '2020-03-14 15:20:16');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (334, '2020-03-14 15:20:42', '2020-03-14 15:20:42', NULL, NULL, 33, 49, 10, 11000, 'ordering', '0', '2020-03-14 15:20:42');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (335, '2020-03-14 15:41:07', '2020-03-14 15:41:07', NULL, NULL, 33, 70, 10, 9700, 'ordering', '0', '2020-03-14 15:41:07');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (336, '2020-03-14 15:41:43', '2020-03-14 15:41:43', NULL, NULL, 33, 70, 20, 9700, 'ordering', '0', '2020-03-14 15:41:43');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (337, '2020-03-14 15:42:38', '2020-03-14 15:42:38', NULL, NULL, 33, 70, 20, 9700, 'ordering', '0', '2020-03-14 15:42:38');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (338, '2020-03-14 15:44:07', '2020-03-14 15:44:07', NULL, NULL, 33, 102, 20, 9200, 'ordering', '0', '2020-03-14 15:44:07');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (339, '2020-03-14 15:45:57', '2020-03-14 15:45:57', NULL, NULL, 33, 102, 5, 9200, 'ordering', '0', '2020-03-14 15:45:57');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (340, '2020-03-14 15:47:59', '2020-03-14 15:47:59', NULL, NULL, 33, 102, 2, 9200, 'ordering', '0', '2020-03-14 15:47:59');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (341, '2020-03-14 23:17:29', '2020-03-14 23:17:29', NULL, NULL, 33, 54, 1, 9700, 'ordering', '0', '2020-03-14 23:17:29');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (342, '2020-03-14 23:17:51', '2020-03-14 23:17:51', NULL, NULL, 33, 54, 1, 9700, 'ordering', '0', '2020-03-14 23:17:51');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (343, '2020-03-14 23:18:38', '2020-03-14 23:18:38', NULL, NULL, 33, 112, 30, 11000, 'ordering', '0', '2020-03-14 23:18:38');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (344, '2020-03-14 23:19:20', '2020-03-14 23:19:20', NULL, NULL, 33, 112, 30, 11000, 'ordering', '0', '2020-03-14 23:19:20');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (345, '2020-03-14 23:26:22', '2020-03-14 23:26:22', NULL, NULL, 33, 26, 1, 10000, 'ordering', '0', '2020-03-14 23:26:22');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (346, '2020-03-14 23:31:15', '2020-03-14 23:31:15', NULL, NULL, 33, 113, 1, 9700, 'ordering', '0', '2020-03-14 23:31:15');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (347, '2020-03-14 23:33:30', '2020-03-14 23:33:30', NULL, NULL, 33, 113, 1, 9700, 'ordering', '0', '2020-03-14 23:33:30');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (348, '2020-03-14 23:40:27', '2020-03-14 23:40:27', NULL, NULL, 33, 54, 1, 9700, 'ordering', '0', '2020-03-14 23:40:27');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (349, '2020-03-14 23:49:32', '2020-03-14 23:49:32', NULL, NULL, 33, 53, 2, 9700, 'ordering', '0', '2020-03-14 23:49:32');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (350, '2020-03-14 23:49:42', '2020-03-14 23:49:42', NULL, NULL, 33, 53, 2, 9700, 'ordering', '0', '2020-03-14 23:49:42');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (351, '2020-03-14 23:50:50', '2020-03-14 23:50:50', NULL, NULL, 33, 53, 1, 9700, 'ordering', '0', '2020-03-14 23:50:50');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (352, '2020-03-14 23:54:04', '2020-03-14 23:54:04', NULL, NULL, 33, 53, 1, 9700, 'ordering', '0', '2020-03-14 23:54:04');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (353, '2020-03-14 23:56:47', '2020-03-14 23:56:47', NULL, NULL, 33, 80, 1, 9700, 'ordering', '0', '2020-03-14 23:56:47');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (354, '2020-03-14 23:59:16', '2020-03-14 23:59:16', NULL, NULL, 33, 69, 1, 9700, 'ordering', '0', '2020-03-14 23:59:16');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (355, '2020-03-15 00:00:52', '2020-03-15 00:00:52', NULL, NULL, 33, 102, 1, 9200, 'ordering', '0', '2020-03-15 00:00:52');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (356, '2020-03-19 20:19:37', '2020-03-19 20:19:37', NULL, NULL, 33, 137, 10, 9700, 'ordering', '0', '2020-03-19 20:19:37');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (357, '2020-03-19 20:19:42', '2020-03-19 20:19:42', NULL, NULL, 33, 137, 10, 9700, 'ordering', '0', '2020-03-19 20:19:42');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (358, '2020-03-19 20:20:34', '2020-03-19 20:20:34', NULL, NULL, 33, 137, 1, 9700, 'ordering', '0', '2020-03-19 20:20:34');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (359, '2020-03-19 20:21:01', '2020-03-19 20:21:01', NULL, NULL, 33, 137, 10, 9700, 'ordering', '0', '2020-03-19 20:21:01');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (360, '2020-03-19 20:36:05', '2020-03-19 20:36:05', NULL, NULL, 33, 137, 10, 9700, 'ordering', '0', '2020-03-19 20:36:05');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (361, '2020-03-21 19:22:11', '2020-03-21 19:22:11', NULL, NULL, 33, 135, 1, 10000, 'ordering', '0', '2020-03-21 19:22:11');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (362, '2020-03-21 20:47:59', '2020-03-21 20:47:59', NULL, NULL, 33, 39, 1, 9200, 'ordering', '0', '2020-03-21 20:47:59');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (363, '2020-03-21 20:51:04', '2020-03-21 20:51:04', NULL, NULL, 33, 135, 1, 10000, 'ordering', '0', '2020-03-21 20:51:04');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (364, '2020-03-21 20:55:42', '2020-03-21 20:55:42', NULL, NULL, 33, 64, 1, 9400, 'ordering', '0', '2020-03-21 20:55:42');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (365, '2020-03-21 21:02:14', '2020-03-21 21:02:14', NULL, NULL, 33, 65, 3, 10000, 'ordering', '0', '2020-03-21 21:02:14');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (366, '2020-03-21 21:04:47', '2020-03-21 21:04:47', NULL, NULL, 33, 33, 1, 10000, 'ordering', '0', '2020-03-21 21:04:47');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (367, '2020-03-21 21:38:22', '2020-03-21 21:38:22', NULL, NULL, 33, 46, 1, 10000, 'ordering', '0', '2020-03-21 21:38:22');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (368, '2020-03-21 21:52:53', '2020-03-21 21:52:53', NULL, NULL, 33, 45, 2, 11000, 'ordering', '0', '2020-03-21 21:52:53');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (369, '2020-03-21 21:53:04', '2020-03-21 21:53:04', NULL, NULL, 33, 45, 2, 11000, 'ordering', '0', '2020-03-21 21:53:04');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (370, '2020-03-21 22:09:17', '2020-03-21 22:09:17', NULL, NULL, 33, 54, 2, 9700, 'ordering', '0', '2020-03-21 22:09:17');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (371, '2020-03-21 22:09:31', '2020-03-21 22:09:31', NULL, NULL, 33, 87, 1, 9700, 'ordering', '0', '2020-03-21 22:09:31');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (372, '2020-03-21 22:26:48', '2020-03-21 22:26:48', NULL, NULL, 33, 54, 2, 9700, 'ordering', '0', '2020-03-21 22:26:48');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (373, '2020-03-21 22:29:26', '2020-03-21 22:29:26', NULL, NULL, 33, 151, 3, 9200, 'ordering', '0', '2020-03-21 22:29:26');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (374, '2020-03-21 22:29:38', '2020-03-21 22:29:38', NULL, NULL, 33, 98, 1, 11000, 'ordering', '0', '2020-03-21 22:29:38');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (375, '2020-03-21 22:31:23', '2020-03-21 22:31:23', NULL, NULL, 33, 151, 3, 9200, 'ordering', '0', '2020-03-21 22:31:23');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (376, '2020-03-21 22:34:27', '2020-03-21 22:34:27', NULL, NULL, 33, 70, 1, 9700, 'ordering', '0', '2020-03-21 22:34:27');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (377, '2020-03-21 22:37:04', '2020-03-21 22:37:04', NULL, NULL, 33, 45, 3, 11000, 'ordering', '0', '2020-03-21 22:37:04');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (378, '2020-03-21 22:53:27', '2020-03-21 22:53:27', NULL, NULL, 33, 53, 2, 9700, 'ordering', '0', '2020-03-21 22:53:27');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (379, '2020-03-21 22:55:35', '2020-03-21 22:55:35', NULL, NULL, 33, 45, 2, 11000, 'ordering', '0', '2020-03-21 22:55:35');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (380, '2020-03-21 22:56:05', '2020-03-21 22:56:05', NULL, NULL, 33, 45, 2, 11000, 'ordering', '0', '2020-03-21 22:56:05');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (381, '2020-03-21 22:59:17', '2020-03-21 22:59:17', NULL, NULL, 33, 79, 1, 9700, 'ordering', '0', '2020-03-21 22:59:17');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (382, '2020-03-21 23:01:11', '2020-03-21 23:01:11', NULL, NULL, 33, 112, 4, 11000, 'ordering', '0', '2020-03-21 23:01:11');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (383, '2020-03-21 23:01:58', '2020-03-21 23:01:58', NULL, NULL, 33, 27, 1, 9400, 'ordering', '0', '2020-03-21 23:01:58');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (384, '2020-03-21 23:14:32', '2020-03-21 23:14:32', NULL, NULL, 33, 53, 5, 9700, 'ordering', '0', '2020-03-21 23:14:32');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (385, '2020-03-21 23:19:26', '2020-03-21 23:19:26', NULL, NULL, 33, 151, 2, 9200, 'ordering', '0', '2020-03-21 23:19:26');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (386, '2020-03-21 23:21:57', '2020-03-21 23:21:57', NULL, NULL, 33, 81, 2, 10000, 'ordering', '0', '2020-03-21 23:21:57');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (387, '2020-03-21 23:22:15', '2020-03-21 23:22:15', NULL, NULL, 33, 81, 0, 10000, 'ordering', '0', '2020-03-21 23:22:15');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (388, '2020-03-21 23:25:39', '2020-03-21 23:25:39', NULL, NULL, 33, 81, 3, 10000, 'ordering', '0', '2020-03-21 23:25:39');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (389, '2020-03-21 23:25:45', '2020-03-21 23:25:45', NULL, NULL, 33, 81, 0, 10000, 'ordering', '0', '2020-03-21 23:25:45');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (390, '2020-03-21 23:33:40', '2020-03-21 23:33:40', NULL, NULL, 33, 105, 1, 9200, 'ordering', '0', '2020-03-21 23:33:40');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (391, '2020-03-21 23:38:55', '2020-03-21 23:38:55', NULL, NULL, 33, 105, 1, 9200, 'ordering', '0', '2020-03-21 23:38:55');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (392, '2020-03-21 23:39:37', '2020-03-21 23:39:37', NULL, NULL, 33, 137, 2, 9700, 'ordering', '0', '2020-03-21 23:39:37');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (393, '2020-03-21 23:40:31', '2020-03-21 23:40:31', NULL, NULL, 33, 137, 1, 9700, 'ordering', '0', '2020-03-21 23:40:31');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (394, '2020-03-21 23:41:30', '2020-03-21 23:41:30', NULL, NULL, 33, 46, 1, 10000, 'ordering', '0', '2020-03-21 23:41:30');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (395, '2020-03-21 23:49:54', '2020-03-21 23:49:54', NULL, NULL, 33, 80, 1, 9700, 'ordering', '0', '2020-03-21 23:49:54');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (396, '2020-03-21 23:50:17', '2020-03-21 23:50:17', NULL, NULL, 33, 80, 1, 9700, 'ordering', '0', '2020-03-21 23:50:17');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (397, '2020-03-21 23:52:43', '2020-03-21 23:52:43', NULL, NULL, 33, 71, 3, 9700, 'ordering', '0', '2020-03-21 23:52:43');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (398, '2020-03-21 23:55:16', '2020-03-21 23:55:16', NULL, NULL, 33, 145, 1, 11000, 'ordering', '0', '2020-03-21 23:55:16');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (399, '2020-03-22 00:08:07', '2020-03-22 00:08:07', NULL, NULL, 33, 53, 3, 9700, 'ordering', '0', '2020-03-22 00:08:07');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (400, '2020-03-22 00:08:36', '2020-03-22 00:08:36', NULL, NULL, 33, 53, 2, 9700, 'ordering', '0', '2020-03-22 00:08:36');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (401, '2020-03-22 22:27:46', '2020-03-22 22:27:46', NULL, NULL, 33, 101, 1, 9200, 'ordering', '0', '2020-03-22 22:27:46');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (402, '2020-03-22 22:39:40', '2020-03-22 22:39:40', NULL, NULL, 33, 113, 1, 9700, 'ordering', '0', '2020-03-22 22:39:40');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (403, '2020-03-22 22:43:36', '2020-03-22 22:43:36', NULL, NULL, 33, 137, 1, 9700, 'ordering', '0', '2020-03-22 22:43:36');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (404, '2020-03-22 22:47:14', '2020-03-22 22:47:14', NULL, NULL, 33, 137, 1, 9700, 'ordering', '0', '2020-03-22 22:47:14');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (405, '2020-03-22 22:52:08', '2020-03-22 22:52:08', NULL, NULL, 33, 85, 1, 9700, 'ordering', '0', '2020-03-22 22:52:08');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (406, '2020-03-22 22:58:56', '2020-03-22 22:58:56', NULL, NULL, 33, 135, 1, 10000, 'ordering', '0', '2020-03-22 22:58:56');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (409, '2020-03-22 23:15:37', '2020-03-22 23:15:37', NULL, NULL, 33, 52, 2, 9200, 'ordering', '0', '2020-03-22 23:15:37');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (410, '2020-03-25 13:30:56', '2020-03-25 13:30:56', NULL, NULL, 33, 105, 4, 9200, 'ordering', '0', '2020-03-25 13:30:56');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (411, '2020-03-25 22:12:03', '2020-03-25 22:12:03', NULL, NULL, 33, 87, 2, 9700, 'ordering', '0', '2020-03-25 22:12:03');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (412, '2020-03-25 22:18:51', '2020-03-25 22:18:51', NULL, NULL, 33, 66, 4, 10000, 'ordering', '0', '2020-03-25 22:18:51');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (413, '2020-03-25 22:24:30', '2020-03-25 22:24:30', NULL, NULL, 33, 52, 3, 9200, 'ordering', '0', '2020-03-25 22:24:30');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (414, '2020-03-25 22:26:37', '2020-03-25 22:26:37', NULL, NULL, 33, 52, 3, 9200, 'ordering', '0', '2020-03-25 22:26:37');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (415, '2020-03-25 22:28:31', '2020-03-25 22:28:31', NULL, NULL, 33, 52, 3, 9200, 'ordering', '0', '2020-03-25 22:28:31');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (416, '2020-03-27 21:45:39', '2020-03-27 21:45:39', NULL, NULL, 33, 87, 2, 9700, 'ordering', '0', '2020-03-27 21:45:39');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (417, '2020-03-27 21:49:01', '2020-03-27 21:49:01', NULL, NULL, 33, 49, 10, 11000, 'ordering', '0', '2020-03-27 21:49:01');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (418, '2020-03-27 21:53:09', '2020-03-27 21:53:09', NULL, NULL, 33, 49, 10, 11000, 'ordering', '0', '2020-03-27 21:53:09');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (419, '2020-03-27 21:55:12', '2020-03-27 21:55:12', NULL, NULL, 33, 49, 2, 11000, 'ordering', '0', '2020-03-27 21:55:12');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (420, '2020-03-27 22:05:36', '2020-03-27 22:05:36', NULL, NULL, 33, 139, 10, 10000, 'ordering', '0', '2020-03-27 22:05:36');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (421, '2020-03-27 22:07:05', '2020-03-27 22:07:05', NULL, NULL, 33, 139, 2, 10000, 'ordering', '0', '2020-03-27 22:07:05');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (422, '2020-03-27 22:54:29', '2020-03-27 22:54:29', NULL, NULL, 33, 87, 5, 9700, 'ordering', '0', '2020-03-27 22:54:29');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (423, '2020-03-27 22:56:47', '2020-03-27 22:56:47', NULL, NULL, 33, 87, 2, 9700, 'ordering', '0', '2020-03-27 22:56:47');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (424, '2020-03-27 23:07:53', '2020-03-27 23:07:53', NULL, NULL, 33, 87, 1, 9700, 'ordering', '0', '2020-03-27 23:07:53');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (425, '2020-03-27 23:14:32', '2020-03-27 23:14:32', NULL, NULL, 33, 87, 1, 9700, 'ordering', '0', '2020-03-27 23:14:32');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (426, '2020-03-27 23:41:03', '2020-03-27 23:41:03', NULL, NULL, 33, 112, 10, 11000, 'ordering', '0', '2020-03-27 23:41:03');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (427, '2020-03-27 23:42:20', '2020-03-27 23:42:20', NULL, NULL, 33, 112, 2, 11000, 'ordering', '0', '2020-03-27 23:42:20');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (428, '2020-03-28 13:42:44', '2020-03-28 13:42:44', NULL, NULL, 33, 69, 1, 9700, 'ordering', '0', '2020-03-28 13:42:44');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (429, '2020-03-28 17:51:59', '2020-03-28 17:51:59', NULL, NULL, 33, 20, 10, 9700, 'ordering', '0', '2020-03-28 17:51:59');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (430, '2020-03-28 17:54:02', '2020-03-28 17:54:02', NULL, NULL, 33, 26, 6, 10000, 'ordering', '0', '2020-03-28 17:54:02');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (431, '2020-03-29 18:42:31', '2020-03-29 18:42:31', NULL, NULL, 33, 105, 4, 9200, 'ordering', '0', '2020-03-29 18:42:31');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (432, '2020-03-29 18:42:55', '2020-03-29 18:42:55', NULL, NULL, 33, 105, 4, 9200, 'ordering', '0', '2020-03-29 18:42:55');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (433, '2020-04-03 15:15:45', '2020-04-03 15:15:45', NULL, NULL, 33, 20, 2, 9700, 'ordering', '0', '2020-04-03 15:15:45');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (434, '2020-04-06 20:36:33', '2020-04-06 20:36:33', NULL, NULL, 33, 20, 2, 9700, 'ordering', '0', '2020-04-06 20:36:33');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (435, '2020-04-06 20:38:05', '2020-04-06 20:38:05', NULL, NULL, 33, 36, 10, 9500, 'ordering', '0', '2020-04-06 20:38:05');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (436, '2020-04-06 22:25:18', '2020-04-06 22:25:18', NULL, NULL, 33, 33, 10, 10000, 'ordering', '0', '2020-04-06 22:25:18');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (437, '2020-04-16 23:19:02', '2020-04-16 23:19:02', NULL, NULL, 33, 82, 10, 10000, 'ordering', '0', '2020-04-16 23:19:02');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (438, '2020-04-17 00:32:45', '2020-04-17 00:32:45', NULL, NULL, 33, 49, 10, 11000, 'ordering', '0', '2020-04-17 00:32:45');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (439, '2020-04-18 23:38:13', '2020-04-18 23:38:13', NULL, NULL, 33, 101, 10, 9200, 'ordering', '0', '2020-04-18 23:38:13');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (440, '2020-04-20 20:01:17', '2020-04-20 20:01:17', NULL, NULL, 33, 90, 10, 10000, 'ordering', '0', '2020-04-20 20:01:17');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (441, '2020-05-04 18:44:48', '2020-05-04 18:44:48', NULL, NULL, 33, 105, 10, 9200, 'ordering', '0', '2020-05-04 18:44:48');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (442, '2020-05-04 18:53:42', '2020-05-04 18:53:42', NULL, NULL, 33, 52, 50, 9200, 'ordering', '0', '2020-05-04 18:53:42');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (443, '2020-05-04 19:04:25', '2020-05-04 19:04:25', NULL, NULL, 33, 26, 10, 10000, 'ordering', '0', '2020-05-04 19:04:25');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (444, '2020-05-04 22:24:30', '2020-05-04 22:24:30', NULL, NULL, 33, 74, 20, 9700, 'ordering', '0', '2020-05-04 22:24:30');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (445, '2020-05-04 22:26:19', '2020-05-04 22:26:19', NULL, NULL, 33, 74, 20, 9700, 'ordering', '0', '2020-05-04 22:26:19');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (446, '2020-05-04 22:32:06', '2020-05-04 22:32:06', NULL, NULL, 34, 101, 10, 9200, 'ordering', '0', '2020-05-04 22:32:06');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (447, '2020-05-04 22:34:10', '2020-05-04 22:34:10', NULL, NULL, 34, 101, 10, 9200, 'ordering', '0', '2020-05-04 22:34:09');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (448, '2020-05-04 22:40:32', '2020-05-04 22:40:32', NULL, NULL, 33, 102, 10, 9200, 'ordering', '0', '2020-05-04 22:40:32');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (449, '2020-05-04 22:41:34', '2020-05-04 22:41:34', NULL, NULL, 33, 102, 10, 9200, 'ordering', '0', '2020-05-04 22:41:34');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (450, '2020-05-04 23:03:26', '2020-05-04 23:03:26', NULL, NULL, 33, 87, 2, 9700, 'ordering', '0', '2020-05-04 23:03:26');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (451, '2020-05-05 14:42:54', '2020-05-05 14:42:54', NULL, NULL, 33, 33, 10, 10000, 'ordering', '0', '2020-05-05 14:42:54');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (452, '2020-05-05 14:43:59', '2020-05-05 14:43:59', NULL, NULL, 33, 33, 10, 10000, 'ordering', '0', '2020-05-05 14:43:59');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (453, '2020-05-05 14:55:49', '2020-05-05 14:55:49', NULL, NULL, 33, 112, 10, 11000, 'ordering', '0', '2020-05-05 14:55:49');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (454, '2020-05-05 14:57:35', '2020-05-05 14:57:35', NULL, NULL, 33, 112, 10, 11000, 'ordering', '0', '2020-05-05 14:57:35');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (455, '2020-05-06 00:48:51', '2020-05-06 00:48:51', NULL, NULL, 33, 112, 10, 11000, 'ordering', '0', '2020-05-06 00:48:51');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (456, '2020-05-06 00:53:34', '2020-05-06 00:53:34', NULL, NULL, 33, 51, 2, 9400, 'ordering', '0', '2020-05-06 00:53:34');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (457, '2020-05-06 14:56:49', '2020-05-06 14:56:49', NULL, NULL, 34, 48, 5, 9400, 'ordering', '0', '2020-05-06 14:56:49');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (458, '2020-05-06 15:12:50', '2020-05-06 15:12:50', NULL, NULL, 34, 112, 10, 11000, 'ordering', '0', '2020-05-06 15:12:50');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (459, '2020-05-06 15:45:04', '2020-05-06 15:45:04', NULL, NULL, 33, 145, 10, 11000, 'ordering', '0', '2020-05-06 15:45:04');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (460, '2020-05-06 15:58:39', '2020-05-06 15:58:39', NULL, NULL, 33, 83, 5, 10000, 'ordering', '0', '2020-05-06 15:58:39');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (461, '2020-05-06 16:01:47', '2020-05-06 16:01:47', NULL, NULL, 34, 105, 10, 9200, 'ordering', '0', '2020-05-06 16:01:47');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (462, '2020-05-06 16:05:59', '2020-05-06 16:05:59', NULL, NULL, 34, 87, 10, 9700, 'ordering', '0', '2020-05-06 16:05:59');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (463, '2020-05-06 18:09:49', '2020-05-06 18:09:49', NULL, NULL, 34, 87, 10, 9700, 'ordering', '0', '2020-05-06 18:09:49');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (464, '2020-05-06 18:20:35', '2020-05-06 18:20:35', NULL, NULL, 33, 75, 1, 9700, 'ordering', '0', '2020-05-06 18:20:35');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (465, '2020-05-06 18:24:34', '2020-05-06 18:24:34', NULL, NULL, 34, 140, 1, 10000, 'ordering', '0', '2020-05-06 18:24:34');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (466, '2020-05-06 18:29:32', '2020-05-06 18:29:32', NULL, NULL, 33, 87, 1, 9700, 'ordering', '0', '2020-05-06 18:29:32');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (467, '2020-05-06 18:41:46', '2020-05-06 18:41:46', NULL, NULL, 34, 87, 100, 9700, 'ordering', '0', '2020-05-06 18:41:46');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (468, '2020-05-06 18:43:18', '2020-05-06 18:43:18', NULL, NULL, 33, 113, 1, 9700, 'ordering', '0', '2020-05-06 18:43:18');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (469, '2020-05-06 18:47:20', '2020-05-06 18:47:20', NULL, NULL, 34, 105, 1, 9200, 'ordering', '0', '2020-05-06 18:47:20');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (470, '2020-05-06 19:17:38', '2020-05-06 19:17:38', NULL, NULL, 34, 33, 1, 10000, 'ordering', '0', '2020-05-06 19:17:38');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (471, '2020-05-06 19:38:36', '2020-05-06 19:38:36', NULL, NULL, 34, 57, 1, 9200, 'ordering', '0', '2020-05-06 19:38:36');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (472, '2020-05-06 19:41:47', '2020-05-06 19:41:47', NULL, NULL, 34, 87, 1, 9700, 'ordering', '0', '2020-05-06 19:41:47');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (473, '2020-05-06 19:47:08', '2020-05-06 19:47:08', NULL, NULL, 34, 141, 1, 10000, 'ordering', '0', '2020-05-06 19:47:08');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (474, '2020-05-06 19:53:05', '2020-05-06 19:53:05', NULL, NULL, 33, 101, 1, 9200, 'ordering', '0', '2020-05-06 19:53:05');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (475, '2020-05-07 00:47:27', '2020-05-07 00:47:27', NULL, NULL, 34, 135, 2, 10000, 'ordering', '0', '2020-05-07 00:47:27');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (476, '2020-05-07 01:14:55', '2020-05-07 01:14:55', NULL, NULL, 34, 92, 2, 11000, 'ordering', '0', '2020-05-07 01:14:55');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (477, '2020-05-07 01:25:39', '2020-05-07 01:25:39', NULL, NULL, 33, 140, 1, 10000, 'ordering', '0', '2020-05-07 01:25:39');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (478, '2020-05-07 01:39:42', '2020-05-07 01:39:42', NULL, NULL, 34, 135, 1, 10000, 'ordering', '0', '2020-05-07 01:39:42');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (479, '2020-05-07 01:50:40', '2020-05-07 01:50:40', NULL, NULL, 34, 83, 10, 10000, 'ordering', '0', '2020-05-07 01:50:40');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (480, '2020-05-09 01:28:02', '2020-05-09 01:28:02', NULL, NULL, 33, 75, 2, 9700, 'ordering', '0', '2020-05-09 01:28:02');

-- ----------------------------
-- Table structure for bay_warehouse_product_static_rel
-- ----------------------------
DROP TABLE IF EXISTS `bay_warehouse_product_static_rel`;
CREATE TABLE `bay_warehouse_product_static_rel`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `created_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP(0),
  `modi_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP(0) ON UPDATE CURRENT_TIMESTAMP(0),
  `user_id` bigint(20) NULL DEFAULT NULL,
  `update_user_id` bigint(20) NULL DEFAULT NULL,
  `warehouse_id` bigint(20) NULL DEFAULT NULL,
  `product_id` bigint(20) NULL DEFAULT NULL,
  `product_count` int(11) NULL DEFAULT 0,
  `last_charge_date` timestamp(0) NULL DEFAULT NULL,
  `pre_count` int(11) NULL DEFAULT 0,
  `sum_of_price` int(11) NULL DEFAULT 0,
  `last_chargeoff_date` timestamp(0) NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `warehouse_id`(`warehouse_id`) USING BTREE,
  INDEX `product_id`(`product_id`) USING BTREE,
  CONSTRAINT `bay_warehouse_product_static_rel_ibfk_1` FOREIGN KEY (`warehouse_id`) REFERENCES `del_warehouse` (`id`) ON DELETE CASCADE ON UPDATE RESTRICT,
  CONSTRAINT `bay_warehouse_product_static_rel_ibfk_2` FOREIGN KEY (`product_id`) REFERENCES `del_delivery_product` (`id`) ON DELETE CASCADE ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 467 CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of bay_warehouse_product_static_rel
-- ----------------------------
INSERT INTO `bay_warehouse_product_static_rel` VALUES (303, '2020-02-18 23:29:27', '2020-02-18 23:29:27', 1, NULL, 32, 140, 5, '2020-02-17 00:00:00', 5, 42500, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (304, '2020-02-18 23:32:51', '2020-02-18 23:32:51', 1, NULL, 32, 27, 5, '2020-02-17 00:00:00', 5, 39000, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (305, '2020-02-18 23:33:10', '2020-02-18 23:33:10', 1, NULL, 32, 28, 7, '2020-02-17 00:00:00', 7, 66500, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (306, '2020-02-18 23:34:47', '2020-02-18 23:34:47', 1, NULL, 32, 144, 13, '2020-02-17 00:00:00', 13, 101400, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (307, '2020-02-18 23:36:10', '2020-02-18 23:36:10', 1, NULL, 32, 145, 5, '2020-02-17 00:00:00', 5, 45000, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (308, '2020-02-18 23:36:49', '2020-02-18 23:36:49', 1, NULL, 32, 29, 6, '2020-02-17 00:00:00', 6, 51000, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (309, '2020-02-18 23:37:06', '2020-02-18 23:37:06', 1, NULL, 32, 30, 7, '2020-02-17 00:00:00', 7, 63000, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (310, '2020-02-18 23:37:20', '2020-02-18 23:37:20', 1, NULL, 32, 23, 7, '2020-02-17 00:00:00', 7, 57400, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (311, '2020-02-18 23:37:39', '2020-02-18 23:37:39', 1, NULL, 32, 32, 9, '2020-02-17 00:00:00', 9, 76500, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (312, '2020-02-18 23:38:02', '2020-02-18 23:38:02', 1, NULL, 32, 33, 9, '2020-02-17 00:00:00', 9, 76500, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (313, '2020-02-18 23:38:20', '2020-02-18 23:38:20', 1, NULL, 32, 34, 6, '2020-02-17 00:00:00', 6, 51000, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (314, '2020-02-18 23:38:53', '2020-02-18 23:38:53', 1, NULL, 32, 31, 7, '2020-02-17 00:00:00', 7, 59500, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (315, '2020-02-18 23:39:10', '2020-02-18 23:39:10', 1, NULL, 32, 92, 7, '2020-02-17 00:00:00', 7, 61600, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (316, '2020-02-18 23:39:29', '2020-02-18 23:39:29', 1, NULL, 32, 114, 8, '2020-02-17 00:00:00', 8, 65200, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (317, '2020-02-18 23:39:49', '2020-02-18 23:39:49', 1, NULL, 32, 21, 7, '2020-02-17 00:00:00', 7, 54600, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (318, '2020-02-18 23:40:04', '2020-02-18 23:40:04', 1, NULL, 32, 26, 4, '2020-02-17 00:00:00', 4, 34000, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (319, '2020-02-18 23:40:18', '2020-02-18 23:40:18', 1, NULL, 32, 24, 10, '2020-02-17 00:00:00', 10, 85000, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (320, '2020-02-18 23:40:33', '2020-02-18 23:40:33', 1, NULL, 32, 25, 3, '2020-02-17 00:00:00', 3, 24600, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (321, '2020-02-18 23:40:54', '2020-02-18 23:40:54', 1, NULL, 32, 41, 6, '2020-02-17 00:00:00', 6, 49200, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (322, '2020-02-18 23:41:13', '2020-02-18 23:41:13', 1, NULL, 32, 53, 14, '2020-02-17 00:00:00', 14, 112000, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (323, '2020-02-18 23:42:23', '2020-02-18 23:42:23', 1, NULL, 32, 133, 10, '2020-02-17 00:00:00', 10, 40000, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (324, '2020-02-18 23:42:48', '2020-02-18 23:42:48', 1, NULL, 32, 35, 27, '2020-02-17 00:00:00', 27, 210600, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (325, '2020-02-18 23:43:07', '2020-02-18 23:43:07', 1, NULL, 32, 36, 15, '2020-02-17 00:00:00', 15, 120000, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (326, '2020-02-18 23:43:24', '2020-02-18 23:43:24', 1, NULL, 32, 37, 20, '2020-02-17 00:00:00', 20, 156000, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (327, '2020-02-18 23:43:39', '2020-02-18 23:43:39', 1, NULL, 32, 38, 18, '2020-02-17 00:00:00', 18, 140400, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (328, '2020-02-18 23:44:02', '2020-02-18 23:44:02', 1, NULL, 32, 39, 24, '2020-02-17 00:00:00', 24, 187200, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (329, '2020-02-18 23:44:21', '2020-02-18 23:44:21', 1, NULL, 32, 40, 17, '2020-02-17 00:00:00', 17, 136000, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (330, '2020-02-18 23:44:40', '2020-02-18 23:44:40', 1, NULL, 32, 42, 26, '2020-02-17 00:00:00', 26, 208000, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (331, '2020-02-18 23:44:55', '2020-02-18 23:44:55', 1, NULL, 32, 43, 22, '2020-02-17 00:00:00', 22, 176000, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (332, '2020-02-18 23:45:10', '2020-02-18 23:45:10', 1, NULL, 32, 46, 6, '2020-02-17 00:00:00', 6, 49200, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (333, '2020-02-18 23:45:28', '2020-02-18 23:45:28', 1, NULL, 32, 47, 20, '2020-02-17 00:00:00', 20, 164000, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (334, '2020-02-18 23:46:08', '2020-02-18 23:46:08', 1, NULL, 32, 48, 12, '2020-02-17 00:00:00', 12, 93600, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (335, '2020-02-18 23:46:23', '2020-02-18 23:46:23', 1, NULL, 32, 50, 23, '2020-02-17 00:00:00', 23, 179400, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (336, '2020-02-18 23:46:46', '2020-02-18 23:46:46', 1, NULL, 32, 51, 33, '2020-02-17 00:00:00', 33, 257400, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (337, '2020-02-18 23:47:15', '2020-02-18 23:47:15', 1, NULL, 32, 52, 16, '2020-02-17 00:00:00', 16, 124800, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (338, '2020-02-18 23:47:37', '2020-02-18 23:47:37', 1, NULL, 32, 94, 14, '2020-02-17 00:00:00', 14, 112000, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (339, '2020-02-18 23:47:55', '2020-02-18 23:47:55', 1, NULL, 32, 57, 12, '2020-02-17 00:00:00', 12, 93600, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (340, '2020-02-18 23:48:14', '2020-02-18 23:48:14', 1, NULL, 32, 58, 19, '2020-02-17 00:00:00', 19, 148200, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (341, '2020-02-18 23:48:42', '2020-02-18 23:48:42', 1, NULL, 32, 56, 21, '2020-02-17 00:00:00', 21, 163800, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (342, '2020-02-18 23:49:00', '2020-02-18 23:49:00', 1, NULL, 32, 96, 25, '2020-02-17 00:00:00', 25, 195000, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (343, '2020-02-18 23:49:19', '2020-02-18 23:49:19', 1, NULL, 32, 55, 24, '2020-02-17 00:00:00', 24, 187200, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (344, '2020-02-18 23:49:34', '2020-02-18 23:49:34', 1, NULL, 32, 141, 10, '2020-02-17 00:00:00', 10, 85000, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (345, '2020-02-18 23:49:52', '2020-02-18 23:49:52', 1, NULL, 32, 22, 10, '2020-02-17 00:00:00', 10, 78000, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (346, '2020-02-18 23:50:13', '2020-02-18 23:50:13', 1, NULL, 32, 59, 4, '2020-02-17 00:00:00', 4, 33600, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (347, '2020-02-18 23:50:39', '2020-02-18 23:50:39', 1, NULL, 32, 93, 11, '2020-02-17 00:00:00', 11, 90200, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (348, '2020-02-18 23:50:56', '2020-02-18 23:50:56', 1, NULL, 32, 62, 22, '2020-02-17 00:00:00', 22, 191400, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (349, '2020-02-18 23:51:24', '2020-02-18 23:51:24', 1, NULL, 32, 66, 13, '2020-02-17 00:00:00', 13, 113100, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (350, '2020-02-18 23:51:46', '2020-02-18 23:51:46', 1, NULL, 32, 61, 15, '2020-02-17 00:00:00', 15, 120000, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (351, '2020-02-18 23:52:03', '2020-02-18 23:52:03', 1, NULL, 32, 67, 2, '2020-02-17 00:00:00', 2, 16400, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (352, '2020-02-18 23:52:25', '2020-02-18 23:52:25', 1, NULL, 32, 68, 5, '2020-02-17 00:00:00', 5, 41000, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (353, '2020-02-18 23:52:53', '2020-02-18 23:52:53', 1, NULL, 32, 69, 12, '2020-02-17 00:00:00', 12, 98400, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (354, '2020-02-18 23:53:17', '2020-02-18 23:53:17', 1, NULL, 32, 70, 13, '2020-02-17 00:00:00', 13, 106600, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (355, '2020-02-18 23:53:39', '2020-02-18 23:53:39', 1, NULL, 32, 71, 11, '2020-02-17 00:00:00', 11, 90200, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (356, '2020-02-18 23:54:03', '2020-02-18 23:54:03', 1, NULL, 32, 72, 14, '2020-02-17 00:00:00', 14, 109200, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (357, '2020-02-18 23:54:40', '2020-02-18 23:54:40', 1, NULL, 32, 74, 5, '2020-02-17 00:00:00', 5, 41000, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (358, '2020-02-18 23:54:57', '2020-02-18 23:54:57', 1, NULL, 32, 75, 12, '2020-02-17 00:00:00', 12, 98400, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (359, '2020-02-18 23:55:17', '2020-02-18 23:55:17', 1, NULL, 32, 65, 11, '2020-02-17 00:00:00', 11, 93500, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (360, '2020-02-18 23:55:33', '2020-02-18 23:55:33', 1, NULL, 32, 76, 10, '2020-02-17 00:00:00', 10, 82000, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (361, '2020-02-18 23:55:53', '2020-02-18 23:55:53', 1, NULL, 32, 77, 4, '2020-02-17 00:00:00', 4, 31200, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (362, '2020-02-18 23:56:22', '2020-02-18 23:56:22', 1, NULL, 32, 78, 1, '2020-02-17 00:00:00', 1, 8000, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (363, '2020-02-18 23:56:40', '2020-02-18 23:56:40', 1, NULL, 32, 81, 7, '2020-02-17 00:00:00', 7, 58800, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (364, '2020-02-18 23:56:54', '2020-02-18 23:56:54', 1, NULL, 32, 45, 15, '2020-02-17 00:00:00', 15, 132000, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (365, '2020-02-18 23:57:12', '2020-02-18 23:57:12', 1, NULL, 32, 79, 4, '2020-02-17 00:00:00', 4, 32800, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (366, '2020-02-18 23:57:30', '2020-02-18 23:57:30', 1, NULL, 32, 80, 6, '2020-02-17 00:00:00', 6, 48000, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (367, '2020-02-18 23:57:45', '2020-02-18 23:57:45', 1, NULL, 32, 139, 8, '2020-02-17 00:00:00', 8, 68000, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (368, '2020-02-18 23:57:58', '2020-02-18 23:57:58', 1, NULL, 32, 83, 9, '2020-02-17 00:00:00', 9, 73800, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (369, '2020-02-18 23:58:17', '2020-02-18 23:58:17', 1, NULL, 32, 84, 9, '2020-02-17 00:00:00', 9, 72000, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (370, '2020-02-18 23:58:33', '2020-02-18 23:58:33', 1, NULL, 32, 20, 8, '2020-02-17 00:00:00', 8, 65600, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (371, '2020-02-18 23:58:49', '2020-02-18 23:58:49', 1, NULL, 32, 85, 8, '2020-02-17 00:00:00', 8, 65600, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (372, '2020-02-18 23:59:09', '2020-02-18 23:59:09', 1, NULL, 32, 49, 9, '2020-02-17 00:00:00', 9, 79200, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (373, '2020-02-18 23:59:23', '2020-02-18 23:59:23', 1, NULL, 32, 86, 14, '2020-02-17 00:00:00', 14, 123200, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (374, '2020-02-18 23:59:38', '2020-02-18 23:59:38', 1, NULL, 32, 87, 3, '2020-02-17 00:00:00', 3, 24600, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (375, '2020-02-19 00:00:00', '2020-02-19 00:00:00', 1, NULL, 32, 54, 2, '2020-02-17 00:00:00', 2, 16400, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (376, '2020-02-19 00:00:15', '2020-02-19 00:00:15', 1, NULL, 32, 44, 14, '2020-02-17 00:00:00', 14, 114800, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (377, '2020-02-19 00:00:33', '2020-02-19 00:00:33', 1, NULL, 32, 88, 5, '2020-02-17 00:00:00', 5, 44000, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (378, '2020-02-19 00:00:50', '2020-02-19 00:00:50', 1, NULL, 32, 89, 4, '2020-02-17 00:00:00', 4, 32800, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (379, '2020-02-19 00:01:06', '2020-02-19 00:01:06', 1, NULL, 32, 132, 14, '2020-02-17 00:00:00', 14, 67200, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (380, '2020-02-19 00:01:24', '2020-02-19 00:01:24', 1, NULL, 32, 103, 9, '2020-02-17 00:00:00', 9, 76500, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (381, '2020-02-19 00:01:45', '2020-02-19 00:01:45', 1, NULL, 32, 104, 5, '2020-02-17 00:00:00', 5, 41000, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (382, '2020-02-19 00:03:04', '2020-02-19 00:03:04', 1, NULL, 32, 106, 1, '2020-02-17 00:00:00', 1, 8400, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (383, '2020-02-19 00:03:19', '2020-02-19 00:03:19', 1, NULL, 32, 108, 3, '2020-02-17 00:00:00', 3, 26100, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (384, '2020-02-19 00:03:35', '2020-02-19 00:03:35', 1, NULL, 32, 107, 3, '2020-02-17 00:00:00', 3, 24600, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (385, '2020-02-19 00:04:03', '2020-02-19 00:04:03', 1, NULL, 32, 136, 10, '2020-02-17 00:00:00', 10, 90000, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (386, '2020-02-19 00:06:05', '2020-02-19 00:06:05', 1, NULL, 32, 146, 10, '2020-02-17 00:00:00', 10, 85000, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (387, '2020-02-19 00:06:28', '2020-02-19 00:06:28', 1, NULL, 32, 95, 10, '2020-02-17 00:00:00', 10, 80000, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (388, '2020-02-19 00:06:42', '2020-02-19 00:06:42', 1, NULL, 32, 137, 10, '2020-02-17 00:00:00', 10, 82000, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (389, '2020-02-19 00:07:14', '2020-02-19 00:07:14', 1, NULL, 32, 82, 10, '2020-02-17 00:00:00', 10, 85000, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (390, '2020-02-19 00:07:26', '2020-02-19 00:07:26', 1, NULL, 32, 135, 10, '2020-02-17 00:00:00', 10, 85000, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (391, '2020-02-19 00:07:44', '2020-02-19 00:07:44', 1, NULL, 32, 113, 11, '2020-02-17 00:00:00', 11, 90200, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (392, '2020-02-19 00:08:19', '2020-02-19 00:08:19', 1, NULL, 32, 143, 10, '2020-02-17 00:00:00', 10, 85000, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (393, '2020-02-19 00:08:35', '2020-02-19 00:08:35', 1, NULL, 32, 142, 10, '2020-02-17 00:00:00', 10, 85000, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (394, '2020-02-19 00:08:53', '2020-02-19 00:08:53', 1, NULL, 32, 90, 10, '2020-02-17 00:00:00', 10, 84000, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (395, '2020-02-19 00:09:06', '2020-02-19 00:09:06', 1, NULL, 32, 91, 10, '2020-02-17 00:00:00', 10, 84000, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (396, '2020-02-19 00:09:27', '2020-02-19 00:09:27', 1, NULL, 32, 97, 6, '2020-02-17 00:00:00', 6, 54000, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (397, '2020-02-19 00:09:46', '2020-02-19 00:09:46', 1, NULL, 32, 98, 9, '2020-02-17 00:00:00', 9, 81000, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (398, '2020-02-19 00:10:04', '2020-02-19 00:10:04', 1, NULL, 32, 64, 5, '2020-02-17 00:00:00', 5, 39000, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (399, '2020-02-19 00:10:21', '2020-02-19 00:10:21', 1, NULL, 32, 63, 12, '2020-02-17 00:00:00', 12, 93600, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (400, '2020-02-19 00:10:36', '2020-02-19 00:10:36', 1, NULL, 32, 101, 5, '2020-02-17 00:00:00', 5, 39000, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (401, '2020-02-19 00:10:52', '2020-02-19 00:10:52', 1, NULL, 32, 73, 5, '2020-02-17 00:00:00', 5, 39000, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (402, '2020-02-19 00:11:06', '2020-02-19 00:11:06', 1, NULL, 32, 134, 1, '2020-02-17 00:00:00', 1, 8200, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (403, '2020-02-19 00:15:45', '2020-02-19 00:15:45', 1, NULL, 32, 147, 10, '2020-02-17 00:00:00', 10, 85000, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (404, '2020-02-19 00:17:56', '2020-02-19 00:17:56', 1, NULL, 32, 131, 127, '2020-02-17 00:00:00', 127, 336550, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (405, '2020-02-19 00:19:37', '2020-02-19 00:19:37', 1, NULL, 32, 130, 57, '2020-02-17 00:00:00', 57, 74100, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (406, '2020-02-19 12:54:31', '2020-03-08 19:31:20', 1, 29, 33, 21, 151, '2020-03-08 19:31:21', 154, 1151200, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (407, '2020-02-19 14:23:33', '2020-03-21 23:25:45', 1, 28, 33, 81, -10, '2020-03-21 23:25:45', -10, -100000, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (408, '2020-02-25 09:49:22', '2020-03-21 23:19:25', 1, 28, 33, 151, 37, '2020-03-21 23:19:26', 39, 220400, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (409, '2020-02-29 21:48:35', '2020-02-29 21:48:35', 1, NULL, 34, 22, 10, '2020-02-17 00:00:00', 10, 78000, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (410, '2020-03-03 23:32:25', '2020-03-06 20:32:08', 1, 29, 33, 126, -7, '2020-03-06 20:32:09', -6, -560, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (411, '2020-03-08 19:26:32', '2020-03-22 22:58:55', 29, 1, 33, 135, -97, '2020-03-22 22:58:56', -96, -970000, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (412, '2020-03-08 19:40:59', '2020-03-10 01:27:57', 29, 29, 33, 146, -63, '2020-03-10 01:27:58', -58, -630000, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (413, '2020-03-10 00:07:27', '2020-05-04 22:41:33', 29, 29, 33, 102, -51, '2020-05-04 22:41:34', -41, -469200, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (414, '2020-03-10 00:35:39', '2020-03-21 23:41:30', 29, 30, 33, 46, -74, '2020-03-21 23:41:30', -73, -740000, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (415, '2020-03-10 01:11:16', '2020-05-06 18:43:18', 29, 29, 33, 113, -319, '2020-05-06 18:43:18', -318, -3094300, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (416, '2020-03-10 01:23:55', '2020-03-21 20:55:42', 29, 30, 33, 64, -92, '2020-03-21 20:55:42', -91, -864800, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (417, '2020-03-10 01:26:48', '2020-03-13 14:16:05', 29, 30, 33, 47, -111, '2020-03-13 14:16:05', -109, -1110000, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (418, '2020-03-10 01:31:09', '2020-03-22 00:08:36', 29, 28, 33, 53, -29, '2020-03-22 00:08:36', -27, -281300, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (419, '2020-03-10 01:31:17', '2020-03-10 01:31:42', 29, 29, 33, 86, -24, '2020-03-10 01:31:43', -18, -264000, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (420, '2020-03-10 20:08:40', '2020-03-13 21:18:21', 29, 28, 33, 55, -40, '2020-03-13 21:18:21', -32, -376000, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (421, '2020-03-13 00:53:49', '2020-05-06 18:29:32', 30, 29, 33, 87, -91, '2020-05-06 18:29:32', -90, -882700, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (422, '2020-03-13 14:50:45', '2020-03-21 23:52:43', 30, 31, 33, 71, -156, '2020-03-21 23:52:43', -153, -1513200, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (423, '2020-03-13 15:46:27', '2020-05-05 14:43:59', 29, 29, 33, 33, -233, '2020-05-05 14:43:59', -223, -2330000, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (424, '2020-03-13 15:49:30', '2020-05-06 00:48:51', 30, 29, 33, 112, -241, '2020-05-06 00:48:51', -231, -2651000, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (425, '2020-03-13 15:55:03', '2020-03-28 13:42:44', 30, 30, 33, 69, -135, '2020-03-28 13:42:44', -134, -1309500, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (426, '2020-03-13 20:26:38', '2020-03-21 22:34:27', 30, 29, 33, 70, -71, '2020-03-21 22:34:27', -70, -688700, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (427, '2020-03-13 20:56:04', '2020-05-06 15:58:39', 30, 29, 33, 83, -19, '2020-05-06 15:58:39', -14, -190000, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (428, '2020-03-13 21:24:26', '2020-03-13 21:29:37', 28, 29, 33, 43, -35, '2020-03-13 21:29:38', -28, -329000, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (429, '2020-03-13 21:45:18', '2020-03-13 21:45:18', 28, NULL, 33, 131, -1, '2020-03-13 21:45:18', -1, -3500, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (430, '2020-03-14 15:19:39', '2020-04-17 00:32:44', 29, 29, 33, 49, -47, '2020-04-17 00:32:45', -37, -517000, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (431, '2020-03-14 23:17:29', '2020-03-21 22:26:48', 29, 30, 33, 54, -7, '2020-03-21 22:26:48', -5, -67900, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (432, '2020-03-14 23:26:22', '2020-05-04 19:04:24', 29, 29, 33, 26, -17, '2020-05-04 19:04:25', -7, -170000, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (433, '2020-03-14 23:56:47', '2020-03-21 23:50:17', 29, 31, 33, 80, -3, '2020-03-21 23:50:17', -2, -29100, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (434, '2020-03-19 20:19:37', '2020-03-22 22:47:13', 29, 1, 33, 137, -46, '2020-03-22 22:47:14', -45, -446200, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (435, '2020-03-21 20:47:59', '2020-03-21 20:47:59', 30, NULL, 33, 39, -1, '2020-03-21 20:47:59', -1, -9200, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (436, '2020-03-21 21:02:14', '2020-03-21 21:02:14', 30, NULL, 33, 65, -3, '2020-03-21 21:02:14', -3, -30000, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (437, '2020-03-21 21:52:53', '2020-03-21 22:56:05', 30, 28, 33, 45, -11, '2020-03-21 22:56:05', -9, -121000, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (438, '2020-03-21 22:29:38', '2020-03-21 22:29:38', 29, NULL, 33, 98, -1, '2020-03-21 22:29:38', -1, -11000, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (439, '2020-03-21 22:59:17', '2020-03-21 22:59:17', 28, NULL, 33, 79, -1, '2020-03-21 22:59:17', -1, -9700, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (440, '2020-03-21 23:01:58', '2020-03-21 23:01:58', 28, NULL, 33, 27, -1, '2020-03-21 23:01:58', -1, -9400, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (441, '2020-03-21 23:33:40', '2020-05-04 18:44:47', 29, 29, 33, 105, -24, '2020-05-04 18:44:48', -14, -220800, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (442, '2020-03-21 23:55:16', '2020-05-06 15:45:03', 31, 29, 33, 145, -11, '2020-05-06 15:45:04', -1, -121000, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (443, '2020-03-22 22:27:46', '2020-05-06 19:53:04', 1, 29, 33, 101, -12, '2020-05-06 19:53:05', -11, -110400, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (444, '2020-03-22 22:52:08', '2020-03-22 22:52:08', 1, NULL, 33, 85, -1, '2020-03-22 22:52:08', -1, -9700, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (445, '2020-03-22 23:15:37', '2020-05-04 18:53:42', 1, 29, 33, 52, -61, '2020-05-04 18:53:42', -11, -561200, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (446, '2020-03-25 22:18:51', '2020-03-25 22:18:51', 29, NULL, 33, 66, -4, '2020-03-25 22:18:51', -4, -40000, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (447, '2020-03-27 22:05:36', '2020-03-27 22:07:04', 29, 30, 33, 139, -12, '2020-03-27 22:07:05', -10, -120000, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (448, '2020-03-28 17:51:59', '2020-04-06 20:36:33', 30, 29, 33, 20, -14, '2020-04-06 20:36:33', -12, -135800, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (449, '2020-04-06 20:38:05', '2020-04-06 20:38:05', 29, NULL, 33, 36, -10, '2020-04-06 20:38:05', -10, -95000, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (450, '2020-04-16 23:19:02', '2020-04-16 23:19:02', 29, NULL, 33, 82, -10, '2020-04-16 23:19:02', -10, -100000, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (451, '2020-04-20 20:01:17', '2020-04-20 20:01:17', 29, NULL, 33, 90, -10, '2020-04-20 20:01:17', -10, -100000, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (452, '2020-05-04 22:24:30', '2020-05-04 22:26:19', 29, 29, 33, 74, -40, '2020-05-04 22:26:19', -20, -388000, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (453, '2020-05-04 22:32:06', '2020-05-04 22:34:09', 29, 29, 34, 101, -20, '2020-05-04 22:34:09', -10, -184000, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (454, '2020-05-06 00:53:34', '2020-05-06 00:53:34', 29, NULL, 33, 51, -2, '2020-05-06 00:53:34', -2, -18800, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (455, '2020-05-06 14:56:49', '2020-05-06 14:56:49', 29, NULL, 34, 48, -5, '2020-05-06 14:56:49', -5, -47000, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (456, '2020-05-06 15:12:50', '2020-05-06 15:12:50', 29, NULL, 34, 112, -10, '2020-05-06 15:12:50', -10, -110000, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (457, '2020-05-06 16:01:47', '2020-05-06 18:47:20', 29, 29, 34, 105, -11, '2020-05-06 18:47:20', -10, -101200, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (458, '2020-05-06 16:05:59', '2020-05-06 19:41:46', 29, 29, 34, 87, -121, '2020-05-06 19:41:47', -120, -1173700, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (459, '2020-05-06 18:20:35', '2020-05-09 01:28:01', 29, 29, 33, 75, -3, '2020-05-09 01:28:02', -1, -29100, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (460, '2020-05-06 18:24:34', '2020-05-06 18:24:34', 29, NULL, 34, 140, -1, '2020-05-06 18:24:34', -1, -10000, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (461, '2020-05-06 19:17:38', '2020-05-06 19:17:38', 29, NULL, 34, 33, -1, '2020-05-06 19:17:38', -1, -10000, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (462, '2020-05-06 19:38:36', '2020-05-06 19:38:36', 29, NULL, 34, 57, -1, '2020-05-06 19:38:36', -1, -9200, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (463, '2020-05-06 19:47:08', '2020-05-06 19:47:08', 29, NULL, 34, 141, -1, '2020-05-06 19:47:08', -1, -10000, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (464, '2020-05-07 00:47:27', '2020-05-07 01:39:42', 29, 29, 34, 135, -3, '2020-05-07 01:39:42', -2, -30000, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (465, '2020-05-07 01:14:55', '2020-05-07 01:14:55', 29, NULL, 34, 92, -2, '2020-05-07 01:14:55', -2, -22000, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (466, '2020-05-07 01:25:39', '2020-05-07 01:25:39', 29, NULL, 33, 140, -1, '2020-05-07 01:25:39', -1, -10000, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (467, '2020-05-07 01:50:40', '2020-05-07 01:50:40', 29, NULL, 34, 83, -10, '2020-05-07 01:50:40', -10, -100000, NULL);

-- ----------------------------
-- Table structure for bay_work_price
-- ----------------------------
DROP TABLE IF EXISTS `bay_work_price`;
CREATE TABLE `bay_work_price`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `work_price` double NULL DEFAULT 0,
  `work_type_id` int(11) NULL DEFAULT 0,
  `work_name` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `worker_price` double NULL DEFAULT 0,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 19 CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of bay_work_price
-- ----------------------------
INSERT INTO `bay_work_price` VALUES (3, 200, 1, '1 x 36', 0);
INSERT INTO `bay_work_price` VALUES (4, 80, 1, '1 x 19', 0);
INSERT INTO `bay_work_price` VALUES (5, 220, 1, '1 x 42', 0);
INSERT INTO `bay_work_price` VALUES (6, 80, 1, '1 x 22', 0);
INSERT INTO `bay_work_price` VALUES (7, 260, 0, '1 x 19', 0);
INSERT INTO `bay_work_price` VALUES (8, 300, 0, '1 x 22', 0);
INSERT INTO `bay_work_price` VALUES (9, 500, 0, '1 x 36', 0);
INSERT INTO `bay_work_price` VALUES (10, 500, 0, '1 x 42', 0);
INSERT INTO `bay_work_price` VALUES (11, 500, 0, 'фрезер 16мм ', 0);
INSERT INTO `bay_work_price` VALUES (12, 1000, 0, 'фрезер 32мм ', 0);
INSERT INTO `bay_work_price` VALUES (13, 500, 0, 'Столешница Овальная', 0);
INSERT INTO `bay_work_price` VALUES (14, 300, 1, 'Столешница', 0);
INSERT INTO `bay_work_price` VALUES (16, 80, 0, 'Сабой келген', 0);
INSERT INTO `bay_work_price` VALUES (17, 200, 0, 'сабой фрезер- 1 x 19', 0);
INSERT INTO `bay_work_price` VALUES (18, 500, 0, 'сабой фрезер- 1 x 36', 0);
INSERT INTO `bay_work_price` VALUES (19, 80, 1, 'Сабой келген', 0);

-- ----------------------------
-- Table structure for bay_work_user_rel
-- ----------------------------
DROP TABLE IF EXISTS `bay_work_user_rel`;
CREATE TABLE `bay_work_user_rel`  (
  `work_user_rel_id` bigint(20) NOT NULL AUTO_INCREMENT,
  `created_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP(0),
  `modi_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP(0) ON UPDATE CURRENT_TIMESTAMP(0),
  `work_id` bigint(20) NULL DEFAULT NULL,
  `user_id` bigint(20) NULL DEFAULT NULL,
  `is_confirmed` int(11) NULL DEFAULT 0,
  `done_work_count` int(11) NULL DEFAULT 0,
  `confirmed_done_work_count` int(11) NULL DEFAULT 0,
  `is_active` int(11) NULL DEFAULT 1,
  `activeDate` timestamp(0) NULL DEFAULT NULL,
  `imActiveDate` timestamp(0) NULL DEFAULT NULL,
  PRIMARY KEY (`work_user_rel_id`) USING BTREE,
  INDEX `user_id`(`user_id`) USING BTREE,
  INDEX `work_id`(`work_id`) USING BTREE,
  CONSTRAINT `bay_work_user_rel_ibfk_1` FOREIGN KEY (`user_id`) REFERENCES `banqtechcore_user` (`id`) ON DELETE CASCADE ON UPDATE RESTRICT,
  CONSTRAINT `bay_work_user_rel_ibfk_2` FOREIGN KEY (`work_id`) REFERENCES `bay_delproduct_rel_work` (`work_id`) ON DELETE CASCADE ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 86 CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of bay_work_user_rel
-- ----------------------------
INSERT INTO `bay_work_user_rel` VALUES (86, '2020-05-07 01:39:35', '2020-05-07 01:39:45', 116, 29, 1, 0, 5, 1, NULL, NULL);
INSERT INTO `bay_work_user_rel` VALUES (87, '2020-05-09 01:27:56', '2020-05-09 01:28:05', 117, 29, 1, 0, 3, 1, NULL, NULL);

-- ----------------------------
-- Table structure for bay_work_user_rel_confirm
-- ----------------------------
DROP TABLE IF EXISTS `bay_work_user_rel_confirm`;
CREATE TABLE `bay_work_user_rel_confirm`  (
  `work_confirm_id` bigint(20) NOT NULL AUTO_INCREMENT,
  `is_confirmed` int(11) NULL DEFAULT 0,
  `work_user_rel_id` bigint(20) NULL DEFAULT NULL,
  `created_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP(0),
  `modi_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP(0) ON UPDATE CURRENT_TIMESTAMP(0),
  `user_id` bigint(20) NULL DEFAULT NULL,
  PRIMARY KEY (`work_confirm_id`) USING BTREE,
  INDEX `work_user_rel_id`(`work_user_rel_id`) USING BTREE,
  INDEX `user_id`(`user_id`) USING BTREE,
  CONSTRAINT `bay_work_user_rel_confirm_ibfk_1` FOREIGN KEY (`work_user_rel_id`) REFERENCES `bay_work_user_rel` (`work_user_rel_id`) ON DELETE CASCADE ON UPDATE RESTRICT,
  CONSTRAINT `bay_work_user_rel_confirm_ibfk_2` FOREIGN KEY (`user_id`) REFERENCES `banqtechcore_user` (`id`) ON DELETE CASCADE ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 21 CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for del_delivery
-- ----------------------------
DROP TABLE IF EXISTS `del_delivery`;
CREATE TABLE `del_delivery`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `created_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP(0),
  `modi_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP(0) ON UPDATE CURRENT_TIMESTAMP(0),
  `description` varchar(500) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT '',
  `deleted_date` timestamp(0) NULL DEFAULT NULL,
  `delivery_date` timestamp(0) NULL DEFAULT NULL,
  `user_id` bigint(20) NULL DEFAULT NULL,
  `delivery_shop_id` bigint(20) NULL DEFAULT NULL,
  `del_status` int(11) NULL DEFAULT 0,
  `destination_org` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT '',
  `destination_org_address` varchar(1000) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT '',
  `reg_user_id` bigint(20) NULL DEFAULT NULL,
  `confirmed_date` timestamp(0) NULL DEFAULT NULL,
  `delivery_cost` int(11) NULL DEFAULT 0,
  `is_loan` int(11) NULL DEFAULT 0,
  `total_cost` double NULL DEFAULT 0,
  `total_cash` double NULL DEFAULT 0,
  `loan` double NULL DEFAULT 0,
  `order_number` varchar(100) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `is_waiting` int(11) NULL DEFAULT 0,
  `list_status` int(11) NULL DEFAULT 0,
  `pvh_status` int(11) NULL DEFAULT 0,
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `user_id`(`user_id`) USING BTREE,
  INDEX `reg_user_id`(`reg_user_id`) USING BTREE,
  CONSTRAINT `del_delivery_ibfk_1` FOREIGN KEY (`user_id`) REFERENCES `banqtechcore_user` (`id`) ON DELETE SET NULL ON UPDATE RESTRICT,
  CONSTRAINT `del_delivery_ibfk_2` FOREIGN KEY (`reg_user_id`) REFERENCES `banqtechcore_user` (`id`) ON DELETE SET NULL ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 436 CHARACTER SET = utf8 COLLATE = utf8_unicode_ci COMMENT = '0 -  shine  zahialaga \r\n1- hiigdej baigaa zahialaga \r\n2-duussan zahialaga ' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of del_delivery
-- ----------------------------
INSERT INTO `del_delivery` VALUES (434, '2020-05-07 01:25:14', '2020-05-07 01:25:38', NULL, NULL, NULL, 23, NULL, 2, NULL, NULL, NULL, NULL, 0, 0, 10000, 0, 0, '2020000434', 0, 2, 2);
INSERT INTO `del_delivery` VALUES (435, '2020-05-07 01:39:21', '2020-05-07 01:39:45', NULL, NULL, NULL, 27, NULL, 2, NULL, NULL, NULL, NULL, 0, 0, 12500, 0, 0, '2020000435', 0, 2, 2);
INSERT INTO `del_delivery` VALUES (436, '2020-05-07 01:50:16', '2020-05-07 01:50:40', NULL, NULL, NULL, 27, NULL, 2, NULL, NULL, NULL, NULL, 0, 0, 100000, 0, 0, '2020000436', 0, 2, 2);
INSERT INTO `del_delivery` VALUES (437, '2020-05-09 01:26:28', '2020-05-09 02:16:07', NULL, NULL, NULL, 25, NULL, 2, NULL, NULL, NULL, NULL, 0, 0, 22920, 0, 0, '2020000437', 0, 2, 2);

-- ----------------------------
-- Table structure for del_delivery_calculation
-- ----------------------------
DROP TABLE IF EXISTS `del_delivery_calculation`;
CREATE TABLE `del_delivery_calculation`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `user_id` bigint(20) NULL DEFAULT NULL,
  `income_account` double NULL DEFAULT 0,
  `income_cash` double NULL DEFAULT 0,
  `total_outcome` double NULL DEFAULT 0,
  `calculated` double NULL DEFAULT 0,
  `calculation_date` timestamp(0) NULL DEFAULT NULL,
  `tax_included` double NULL DEFAULT 0,
  `last_balance` double NULL DEFAULT 0,
  `created_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP(0),
  `modi_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP(0) ON UPDATE CURRENT_TIMESTAMP(0),
  `is_confirmed` int(11) NULL DEFAULT 0,
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `user_id`(`user_id`) USING BTREE,
  CONSTRAINT `del_delivery_calculation_ibfk_1` FOREIGN KEY (`user_id`) REFERENCES `banqtechcore_user` (`id`) ON DELETE CASCADE ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 23 CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of del_delivery_calculation
-- ----------------------------
INSERT INTO `del_delivery_calculation` VALUES (20, 15, 0, 71000, 0, 71000, '2019-11-07 00:00:00', 71000, 71000, '2019-11-07 17:29:57', '2019-11-07 17:29:57', 1);
INSERT INTO `del_delivery_calculation` VALUES (23, 19, 100, 5600, 50, 5750, '2019-12-13 00:00:00', 5750, 3518, '2019-12-13 00:46:54', '2019-12-13 00:47:42', 1);

-- ----------------------------
-- Table structure for del_delivery_product
-- ----------------------------
DROP TABLE IF EXISTS `del_delivery_product`;
CREATE TABLE `del_delivery_product`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `product_name` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT '',
  `product_price` double NULL DEFAULT 0,
  `cat_id` bigint(20) NULL DEFAULT NULL,
  `product_out_price` double NULL DEFAULT 0,
  `color_id` bigint(20) NULL DEFAULT NULL,
  `measure_id` bigint(20) NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `cat_id`(`cat_id`) USING BTREE,
  INDEX `color_id`(`color_id`) USING BTREE,
  INDEX `measure_id`(`measure_id`) USING BTREE,
  CONSTRAINT `del_delivery_product_ibfk_1` FOREIGN KEY (`cat_id`) REFERENCES `bay_product_category` (`id`) ON DELETE SET NULL ON UPDATE RESTRICT,
  CONSTRAINT `del_delivery_product_ibfk_2` FOREIGN KEY (`color_id`) REFERENCES `bay_product_color` (`id`) ON DELETE SET NULL ON UPDATE RESTRICT,
  CONSTRAINT `del_delivery_product_ibfk_3` FOREIGN KEY (`measure_id`) REFERENCES `bay_product_measure` (`id`) ON DELETE SET NULL ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 157 CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of del_delivery_product
-- ----------------------------
INSERT INTO `del_delivery_product` VALUES (20, 'Ирис', 8200, 3, 9700, 4, 3);
INSERT INTO `del_delivery_product` VALUES (21, 'Ольха', 7800, 3, 9200, 5, 3);
INSERT INTO `del_delivery_product` VALUES (22, 'Вишня оксфорд', 7800, 3, 9200, 6, 3);
INSERT INTO `del_delivery_product` VALUES (23, 'Дуб Вотан', 8200, 3, 10000, 7, 3);
INSERT INTO `del_delivery_product` VALUES (24, 'Дуб честерфилд темный', 8500, 3, 10000, 8, 3);
INSERT INTO `del_delivery_product` VALUES (25, 'Винтерберг', 8200, 3, 9500, 9, 3);
INSERT INTO `del_delivery_product` VALUES (26, 'Пальмира', 8500, 3, 10000, 10, 3);
INSERT INTO `del_delivery_product` VALUES (27, 'Бодега Белый глянец', 7800, 3, 9400, 11, 3);
INSERT INTO `del_delivery_product` VALUES (28, 'Сосна Средиземноморская ', 9500, 3, 11000, 12, 3);
INSERT INTO `del_delivery_product` VALUES (29, 'Дуб Бунратти', 8500, 3, 10000, 13, 3);
INSERT INTO `del_delivery_product` VALUES (30, 'Шинон', 9000, 3, 11000, 14, 3);
INSERT INTO `del_delivery_product` VALUES (31, 'Трансильвания светлая', 8500, 3, 10000, 15, 3);
INSERT INTO `del_delivery_product` VALUES (32, 'Трансильвания темная', 8500, 3, 10000, 16, 3);
INSERT INTO `del_delivery_product` VALUES (33, 'Индиан Эбони светлый', 8500, 3, 10000, 17, 3);
INSERT INTO `del_delivery_product` VALUES (34, 'Дуб честерфилд светлый', 8500, 3, 10000, 18, 3);
INSERT INTO `del_delivery_product` VALUES (35, 'Орех Итальянский', 7800, 3, 9200, 19, 3);
INSERT INTO `del_delivery_product` VALUES (36, 'Дуб сонома темный', 8000, 3, 9500, 20, 3);
INSERT INTO `del_delivery_product` VALUES (37, 'Дуб сонома светлый', 7800, 3, 9200, 21, 3);
INSERT INTO `del_delivery_product` VALUES (38, 'Орех ноче экко', 7800, 3, 9200, 22, 3);
INSERT INTO `del_delivery_product` VALUES (39, 'Дуб млечный ', 7800, 3, 9200, 23, 3);
INSERT INTO `del_delivery_product` VALUES (40, 'Бодега темный', 8000, 3, 9400, 24, 3);
INSERT INTO `del_delivery_product` VALUES (41, 'Индиан Эбони темный', 8200, 3, 10000, 25, 3);
INSERT INTO `del_delivery_product` VALUES (42, 'Бодега светлый', 8000, 3, 9400, 26, 3);
INSERT INTO `del_delivery_product` VALUES (43, 'Бодега белый', 8000, 3, 9400, 27, 3);
INSERT INTO `del_delivery_product` VALUES (44, 'Желтый', 8200, 3, 9700, 28, 3);
INSERT INTO `del_delivery_product` VALUES (45, 'Антрацит', 8800, 3, 11000, 29, 3);
INSERT INTO `del_delivery_product` VALUES (46, 'Бетон Пайн светлый', 8200, 3, 10000, 30, 3);
INSERT INTO `del_delivery_product` VALUES (47, 'Бетон Пайн темный', 8200, 3, 10000, 31, 3);
INSERT INTO `del_delivery_product` VALUES (48, 'Ясень Анкор темный', 7800, 3, 9400, 32, 3);
INSERT INTO `del_delivery_product` VALUES (49, 'Зеленый', 8800, 3, 11000, 33, 3);
INSERT INTO `del_delivery_product` VALUES (50, 'Ясень Анкор светлый', 7800, 3, 9400, 34, 3);
INSERT INTO `del_delivery_product` VALUES (51, 'Ясень Анкор белый', 7800, 3, 9400, 35, 3);
INSERT INTO `del_delivery_product` VALUES (52, 'Крем ', 7800, 3, 9200, 36, 3);
INSERT INTO `del_delivery_product` VALUES (53, 'Алюминий ', 8000, 3, 9700, 37, 3);
INSERT INTO `del_delivery_product` VALUES (54, 'Лайм ', 8200, 3, 9700, 38, 3);
INSERT INTO `del_delivery_product` VALUES (55, 'Белый глянец', 7800, 3, 9400, 39, 3);
INSERT INTO `del_delivery_product` VALUES (56, 'Венге Цаво', 7800, 3, 9200, 40, 3);
INSERT INTO `del_delivery_product` VALUES (57, 'Ясень Шимо светлый', 7800, 3, 9200, 41, 3);
INSERT INTO `del_delivery_product` VALUES (58, 'Ясень Шимо темный', 7800, 3, 9200, 42, 3);
INSERT INTO `del_delivery_product` VALUES (59, 'Дуб дымчатый', 8400, 3, 10000, 43, 3);
INSERT INTO `del_delivery_product` VALUES (60, 'Сосна Выбеленная ', 8200, 3, 9500, 44, 3);
INSERT INTO `del_delivery_product` VALUES (61, 'Дезира белый', 8000, 3, 9500, 45, 3);
INSERT INTO `del_delivery_product` VALUES (62, 'Ройал светлый', 8700, 3, 10000, 46, 3);
INSERT INTO `del_delivery_product` VALUES (63, 'Черный цветочный', 7800, 3, 9400, 47, 3);
INSERT INTO `del_delivery_product` VALUES (64, 'Белый цветочный', 7800, 3, 9400, 48, 3);
INSERT INTO `del_delivery_product` VALUES (65, 'Дуб Белый (Шпон)', 8500, 3, 10000, 49, 3);
INSERT INTO `del_delivery_product` VALUES (66, 'Ройал темный', 8700, 3, 10000, 50, 3);
INSERT INTO `del_delivery_product` VALUES (67, 'Дезира светлый', 8200, 3, 9500, 51, 3);
INSERT INTO `del_delivery_product` VALUES (68, 'Дезира темный', 8200, 3, 9500, 52, 3);
INSERT INTO `del_delivery_product` VALUES (69, 'Кедр светлый', 8200, 3, 9700, 53, 3);
INSERT INTO `del_delivery_product` VALUES (70, 'Кедр темный', 8200, 3, 9700, 54, 3);
INSERT INTO `del_delivery_product` VALUES (71, 'Кедр Шоколадный', 8200, 3, 9700, 55, 3);
INSERT INTO `del_delivery_product` VALUES (72, 'Дуб белый (текстурный)', 7800, 3, 9400, 56, 3);
INSERT INTO `del_delivery_product` VALUES (73, 'Черный молет', 7800, 3, 9400, 57, 3);
INSERT INTO `del_delivery_product` VALUES (74, 'Дуб Каньон Монумент темный', 8200, 3, 9700, 58, 3);
INSERT INTO `del_delivery_product` VALUES (75, 'Дуб Каньон Монумент светлый', 8200, 3, 9700, 59, 3);
INSERT INTO `del_delivery_product` VALUES (76, 'Неон Черный глянец', 8200, 3, 10000, 60, 3);
INSERT INTO `del_delivery_product` VALUES (77, 'Пепель (Серий)', 7800, 3, 9200, 61, 3);
INSERT INTO `del_delivery_product` VALUES (78, 'Ясень Рибейра Темный', 8000, 3, 9700, 62, 3);
INSERT INTO `del_delivery_product` VALUES (79, 'Синий', 8200, 3, 9700, 63, 3);
INSERT INTO `del_delivery_product` VALUES (80, 'Катхульт', 8000, 3, 9700, 64, 3);
INSERT INTO `del_delivery_product` VALUES (81, 'Арабика', 8400, 3, 10000, 65, 3);
INSERT INTO `del_delivery_product` VALUES (82, 'Неон Белый', 8500, 3, 10000, 66, 3);
INSERT INTO `del_delivery_product` VALUES (83, 'Королевский Синий', 8200, 3, 10000, 67, 3);
INSERT INTO `del_delivery_product` VALUES (84, 'Крем Цветочный', 8000, 3, 9400, 68, 3);
INSERT INTO `del_delivery_product` VALUES (85, 'Титан', 8200, 3, 9700, 69, 3);
INSERT INTO `del_delivery_product` VALUES (86, 'Бирюзовый', 8800, 3, 11000, 70, 3);
INSERT INTO `del_delivery_product` VALUES (87, 'Красный', 8200, 3, 9700, 71, 3);
INSERT INTO `del_delivery_product` VALUES (88, 'Розовый', 8800, 3, 11000, 72, 3);
INSERT INTO `del_delivery_product` VALUES (89, 'Салатовый', 8200, 3, 9700, 73, 3);
INSERT INTO `del_delivery_product` VALUES (90, 'Ледяное дерево', 8400, 3, 10000, 74, 3);
INSERT INTO `del_delivery_product` VALUES (91, 'Дуб Юкон', 8400, 3, 10000, 75, 3);
INSERT INTO `del_delivery_product` VALUES (92, 'Капучино (Азия мебель)', 8800, 3, 11000, 76, 3);
INSERT INTO `del_delivery_product` VALUES (93, 'Выбелленое дерево', 8200, 3, 10000, 77, 3);
INSERT INTO `del_delivery_product` VALUES (94, 'Крем глянец', 8000, 3, 9400, 78, 3);
INSERT INTO `del_delivery_product` VALUES (95, 'Ясмунд', 8000, 3, 9500, 79, 3);
INSERT INTO `del_delivery_product` VALUES (96, 'Белый молет', 7800, 3, 9200, 80, 3);
INSERT INTO `del_delivery_product` VALUES (97, 'Каньон песчаный', 9000, 3, 11000, 81, 3);
INSERT INTO `del_delivery_product` VALUES (98, 'Дуб Солсбери', 9000, 3, 11000, 82, 3);
INSERT INTO `del_delivery_product` VALUES (99, 'ДСП', 4800, NULL, 6500, NULL, NULL);
INSERT INTO `del_delivery_product` VALUES (101, 'Махагон', 7800, 3, 9200, 85, 3);
INSERT INTO `del_delivery_product` VALUES (102, 'Белый гладки', 7800, 3, 9200, 86, 3);
INSERT INTO `del_delivery_product` VALUES (103, 'Орех Балтимор', 8500, 3, 10000, 87, 3);
INSERT INTO `del_delivery_product` VALUES (104, 'Фиолетовый', 8200, 3, 9700, 88, 3);
INSERT INTO `del_delivery_product` VALUES (105, 'Клен Танзай', 7800, 3, 9200, 89, 3);
INSERT INTO `del_delivery_product` VALUES (106, 'Неополис', 8400, 3, 10000, 90, 3);
INSERT INTO `del_delivery_product` VALUES (107, 'Платина', 8200, 3, 9700, 91, 3);
INSERT INTO `del_delivery_product` VALUES (108, 'Розовый Жемчуг', 8700, 3, 11000, 92, 3);
INSERT INTO `del_delivery_product` VALUES (112, 'Кейптаун', 9075, 3, 11000, 96, 3);
INSERT INTO `del_delivery_product` VALUES (113, 'Манго', 8200, 3, 9700, 97, 3);
INSERT INTO `del_delivery_product` VALUES (114, 'Венге светлый', 8150, 3, 9500, 98, 3);
INSERT INTO `del_delivery_product` VALUES (118, '', 15, 3, 0, 134, 15);
INSERT INTO `del_delivery_product` VALUES (120, '', 100, 10, 200, 136, 22);
INSERT INTO `del_delivery_product` VALUES (121, '', 12500, 11, 13500, 137, 23);
INSERT INTO `del_delivery_product` VALUES (124, '', 15, 3, 111, 93, 3);
INSERT INTO `del_delivery_product` VALUES (125, '', 5, 9, 10, 137, 13);
INSERT INTO `del_delivery_product` VALUES (126, '', 60, 9, 80, 29, 12);
INSERT INTO `del_delivery_product` VALUES (127, '', 30, 9, 40, 69, 1);
INSERT INTO `del_delivery_product` VALUES (128, '', 27, 9, 40, 37, 1);
INSERT INTO `del_delivery_product` VALUES (129, '', 0, 9, 0, 138, 1);
INSERT INTO `del_delivery_product` VALUES (130, '', 1300, 6, 1700, 140, 24);
INSERT INTO `del_delivery_product` VALUES (131, '', 2650, 4, 3500, 139, 25);
INSERT INTO `del_delivery_product` VALUES (132, '', 4800, 3, 6500, 141, 3);
INSERT INTO `del_delivery_product` VALUES (133, '', 4000, 3, 5500, 142, 3);
INSERT INTO `del_delivery_product` VALUES (134, '', 8200, 3, 10000, 143, 3);
INSERT INTO `del_delivery_product` VALUES (135, '', 8500, 3, 10000, 144, 3);
INSERT INTO `del_delivery_product` VALUES (136, '', 9000, 3, 11000, 145, 3);
INSERT INTO `del_delivery_product` VALUES (137, '', 8200, 3, 9700, 146, 3);
INSERT INTO `del_delivery_product` VALUES (138, '', 8500, 3, 10000, 147, 3);
INSERT INTO `del_delivery_product` VALUES (139, '', 8500, 3, 10000, 148, 3);
INSERT INTO `del_delivery_product` VALUES (140, '', 8500, 3, 10000, 149, 3);
INSERT INTO `del_delivery_product` VALUES (141, '', 8500, 3, 10000, 150, 3);
INSERT INTO `del_delivery_product` VALUES (142, '', 8500, 3, 10000, 151, 3);
INSERT INTO `del_delivery_product` VALUES (143, '', 8500, 3, 10000, 152, 3);
INSERT INTO `del_delivery_product` VALUES (144, '', 7800, 3, 9500, 153, 3);
INSERT INTO `del_delivery_product` VALUES (145, '', 9000, 3, 11000, 154, 3);
INSERT INTO `del_delivery_product` VALUES (146, '', 8500, 3, 10000, 155, 3);
INSERT INTO `del_delivery_product` VALUES (147, '', 8500, 3, 10000, 156, 3);
INSERT INTO `del_delivery_product` VALUES (148, '', 0, 3, 1200, 157, 3);
INSERT INTO `del_delivery_product` VALUES (150, '', 0, 9, 0, 157, 2);
INSERT INTO `del_delivery_product` VALUES (151, '', 8000, 3, 9200, 139, 3);
INSERT INTO `del_delivery_product` VALUES (152, '', 28, 9, 40, 139, 1);
INSERT INTO `del_delivery_product` VALUES (153, '', 0, 9, 100, 139, 5);
INSERT INTO `del_delivery_product` VALUES (154, '', 0, 9, 0, 157, 1);
INSERT INTO `del_delivery_product` VALUES (155, '', 0, 9, 0, 157, 5);
INSERT INTO `del_delivery_product` VALUES (156, '', 0, 9, 40, 139, 2);
INSERT INTO `del_delivery_product` VALUES (157, '', 0, 13, 100, 159, 29);

-- ----------------------------
-- Table structure for del_delivery_shop
-- ----------------------------
DROP TABLE IF EXISTS `del_delivery_shop`;
CREATE TABLE `del_delivery_shop`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `address` varchar(500) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT '',
  `phone` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT '',
  `created_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP(0),
  `modi_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP(0) ON UPDATE CURRENT_TIMESTAMP(0),
  `name` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT '',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 9 CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of del_delivery_shop
-- ----------------------------
INSERT INTO `del_delivery_shop` VALUES (8, 'hayagnuudaa zov oruulna', '75556004', '2019-09-25 12:18:12', '2019-09-25 12:18:12', 'ebrand');
INSERT INTO `del_delivery_shop` VALUES (9, 'hayag zov oruulna', '95108380', '2019-09-25 12:19:50', '2019-09-25 12:19:50', 'chop ');

-- ----------------------------
-- Table structure for del_deliveryproduct_rel
-- ----------------------------
DROP TABLE IF EXISTS `del_deliveryproduct_rel`;
CREATE TABLE `del_deliveryproduct_rel`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `delivery_id` bigint(20) NULL DEFAULT NULL,
  `product_id` bigint(20) NULL DEFAULT NULL,
  `product_price` double NULL DEFAULT 0,
  `product_count` int(11) NULL DEFAULT 0,
  `total_price` double NULL DEFAULT 0,
  `has_detail` int(11) NULL DEFAULT 0,
  `warehouse_id` bigint(20) NULL DEFAULT NULL,
  `is_done` int(11) NULL DEFAULT 0,
  `done_count` int(11) NULL DEFAULT 0,
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `del_deliveryproduct_rel_ibfk_1`(`delivery_id`) USING BTREE,
  CONSTRAINT `del_deliveryproduct_rel_ibfk_1` FOREIGN KEY (`delivery_id`) REFERENCES `del_delivery` (`id`) ON DELETE CASCADE ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 499 CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of del_deliveryproduct_rel
-- ----------------------------
INSERT INTO `del_deliveryproduct_rel` VALUES (497, 434, 140, 10000, 1, 10000, 0, 33, 2, 1);
INSERT INTO `del_deliveryproduct_rel` VALUES (498, 435, 135, 10000, 1, 10000, 0, 34, 1, 1);
INSERT INTO `del_deliveryproduct_rel` VALUES (499, 436, 83, 10000, 10, 100000, 0, 34, 2, 10);
INSERT INTO `del_deliveryproduct_rel` VALUES (500, 437, 75, 9700, 2, 19400, 1, 33, 1, 2);

-- ----------------------------
-- Table structure for del_user_product_rel
-- ----------------------------
DROP TABLE IF EXISTS `del_user_product_rel`;
CREATE TABLE `del_user_product_rel`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `product_id` bigint(20) NULL DEFAULT NULL,
  `user_id` bigint(20) NULL DEFAULT NULL,
  `product_count` int(11) NULL DEFAULT 0,
  `created_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP(0),
  `modi_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP(0) ON UPDATE CURRENT_TIMESTAMP(0),
  `is_confirmed` int(11) NULL DEFAULT 0,
  `pre_count` int(11) NULL DEFAULT 0,
  `from_warehouse_id` bigint(20) NULL DEFAULT 0,
  `from_user_id` bigint(20) NULL DEFAULT 0,
  `to_warehouse_id` bigint(20) NULL DEFAULT 0,
  `charged_count` int(11) NULL DEFAULT 0,
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `user_id`(`user_id`) USING BTREE,
  INDEX `product_id`(`product_id`) USING BTREE,
  CONSTRAINT `del_user_product_rel_ibfk_1` FOREIGN KEY (`user_id`) REFERENCES `banqtechcore_user` (`id`) ON DELETE CASCADE ON UPDATE RESTRICT,
  CONSTRAINT `del_user_product_rel_ibfk_2` FOREIGN KEY (`product_id`) REFERENCES `del_delivery_product` (`id`) ON DELETE CASCADE ON UPDATE RESTRICT,
  CONSTRAINT `del_user_product_rel_ibfk_3` FOREIGN KEY (`product_id`) REFERENCES `del_delivery_product` (`id`) ON DELETE CASCADE ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 47 CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for del_warehouse
-- ----------------------------
DROP TABLE IF EXISTS `del_warehouse`;
CREATE TABLE `del_warehouse`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `warehouse_name` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT '',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 34 CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of del_warehouse
-- ----------------------------
INSERT INTO `del_warehouse` VALUES (32, 'Склад ЛДСП');
INSERT INTO `del_warehouse` VALUES (33, 'beku');
INSERT INTO `del_warehouse` VALUES (34, 'Erka Sclad');

-- ----------------------------
-- Table structure for del_warehouse_product_rel
-- ----------------------------
DROP TABLE IF EXISTS `del_warehouse_product_rel`;
CREATE TABLE `del_warehouse_product_rel`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `product_id` bigint(20) NULL DEFAULT NULL,
  `warehouse_id` bigint(20) NULL DEFAULT NULL,
  `product_count` int(11) NULL DEFAULT 0,
  `modi_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP(0) ON UPDATE CURRENT_TIMESTAMP(0),
  `created_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP(0),
  `pre_count` int(11) NULL DEFAULT 0,
  `product_price` double NULL DEFAULT 0,
  `charge_date` timestamp(0) NULL DEFAULT NULL,
  `is_new` int(11) NULL DEFAULT 1,
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `product_id`(`product_id`) USING BTREE,
  INDEX `warehouse_id`(`warehouse_id`) USING BTREE,
  CONSTRAINT `del_warehouse_product_rel_ibfk_1` FOREIGN KEY (`product_id`) REFERENCES `del_delivery_product` (`id`) ON DELETE CASCADE ON UPDATE RESTRICT,
  CONSTRAINT `del_warehouse_product_rel_ibfk_2` FOREIGN KEY (`warehouse_id`) REFERENCES `del_warehouse` (`id`) ON DELETE CASCADE ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 414 CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of del_warehouse_product_rel
-- ----------------------------
INSERT INTO `del_warehouse_product_rel` VALUES (308, 140, 32, 5, '2020-02-18 23:33:34', '2020-02-18 23:29:27', 0, 8500, '2020-02-17 00:00:00', 0);
INSERT INTO `del_warehouse_product_rel` VALUES (309, 27, 32, 5, '2020-02-18 23:33:34', '2020-02-18 23:32:51', 0, 7800, '2020-02-17 00:00:00', 0);
INSERT INTO `del_warehouse_product_rel` VALUES (310, 28, 32, 7, '2020-02-18 23:33:34', '2020-02-18 23:33:10', 0, 9500, '2020-02-17 00:00:00', 0);
INSERT INTO `del_warehouse_product_rel` VALUES (311, 144, 32, 13, '2020-02-18 23:35:01', '2020-02-18 23:34:47', 0, 7800, '2020-02-17 00:00:00', 0);
INSERT INTO `del_warehouse_product_rel` VALUES (312, 145, 32, 5, '2020-02-18 23:38:24', '2020-02-18 23:36:10', 0, 9000, '2020-02-17 00:00:00', 0);
INSERT INTO `del_warehouse_product_rel` VALUES (313, 29, 32, 6, '2020-02-18 23:38:24', '2020-02-18 23:36:49', 0, 8500, '2020-02-17 00:00:00', 0);
INSERT INTO `del_warehouse_product_rel` VALUES (314, 30, 32, 7, '2020-02-18 23:38:24', '2020-02-18 23:37:06', 0, 9000, '2020-02-17 00:00:00', 0);
INSERT INTO `del_warehouse_product_rel` VALUES (315, 23, 32, 7, '2020-02-18 23:38:24', '2020-02-18 23:37:20', 0, 8200, '2020-02-17 00:00:00', 0);
INSERT INTO `del_warehouse_product_rel` VALUES (316, 32, 32, 9, '2020-02-18 23:38:24', '2020-02-18 23:37:39', 0, 8500, '2020-02-17 00:00:00', 0);
INSERT INTO `del_warehouse_product_rel` VALUES (317, 33, 32, 9, '2020-02-18 23:38:24', '2020-02-18 23:38:02', 0, 8500, '2020-02-17 00:00:00', 0);
INSERT INTO `del_warehouse_product_rel` VALUES (318, 34, 32, 6, '2020-02-18 23:38:24', '2020-02-18 23:38:20', 0, 8500, '2020-02-17 00:00:00', 0);
INSERT INTO `del_warehouse_product_rel` VALUES (319, 31, 32, 7, '2020-02-18 23:41:36', '2020-02-18 23:38:53', 0, 8500, '2020-02-17 00:00:00', 0);
INSERT INTO `del_warehouse_product_rel` VALUES (320, 92, 32, 7, '2020-02-18 23:41:36', '2020-02-18 23:39:10', 0, 8800, '2020-02-17 00:00:00', 0);
INSERT INTO `del_warehouse_product_rel` VALUES (321, 114, 32, 8, '2020-02-18 23:41:36', '2020-02-18 23:39:30', 0, 8150, '2020-02-17 00:00:00', 0);
INSERT INTO `del_warehouse_product_rel` VALUES (322, 21, 32, 7, '2020-02-18 23:41:36', '2020-02-18 23:39:49', 0, 7800, '2020-02-17 00:00:00', 0);
INSERT INTO `del_warehouse_product_rel` VALUES (323, 26, 32, 4, '2020-02-18 23:41:36', '2020-02-18 23:40:04', 0, 8500, '2020-02-17 00:00:00', 0);
INSERT INTO `del_warehouse_product_rel` VALUES (324, 24, 32, 10, '2020-02-18 23:41:36', '2020-02-18 23:40:18', 0, 8500, '2020-02-17 00:00:00', 0);
INSERT INTO `del_warehouse_product_rel` VALUES (325, 25, 32, 3, '2020-02-18 23:41:36', '2020-02-18 23:40:33', 0, 8200, '2020-02-17 00:00:00', 0);
INSERT INTO `del_warehouse_product_rel` VALUES (326, 41, 32, 6, '2020-02-18 23:41:36', '2020-02-18 23:40:54', 0, 8200, '2020-02-17 00:00:00', 0);
INSERT INTO `del_warehouse_product_rel` VALUES (327, 53, 32, 14, '2020-02-18 23:41:36', '2020-02-18 23:41:13', 0, 8000, '2020-02-17 00:00:00', 0);
INSERT INTO `del_warehouse_product_rel` VALUES (328, 133, 32, 10, '2020-02-19 00:04:26', '2020-02-18 23:42:23', 0, 4000, '2020-02-17 00:00:00', 0);
INSERT INTO `del_warehouse_product_rel` VALUES (329, 35, 32, 27, '2020-02-19 00:04:26', '2020-02-18 23:42:48', 0, 7800, '2020-02-17 00:00:00', 0);
INSERT INTO `del_warehouse_product_rel` VALUES (330, 36, 32, 15, '2020-02-19 00:04:26', '2020-02-18 23:43:07', 0, 8000, '2020-02-17 00:00:00', 0);
INSERT INTO `del_warehouse_product_rel` VALUES (331, 37, 32, 20, '2020-02-19 00:04:26', '2020-02-18 23:43:24', 0, 7800, '2020-02-17 00:00:00', 0);
INSERT INTO `del_warehouse_product_rel` VALUES (332, 38, 32, 18, '2020-02-19 00:04:26', '2020-02-18 23:43:40', 0, 7800, '2020-02-17 00:00:00', 0);
INSERT INTO `del_warehouse_product_rel` VALUES (333, 39, 32, 24, '2020-02-19 00:04:26', '2020-02-18 23:44:02', 0, 7800, '2020-02-17 00:00:00', 0);
INSERT INTO `del_warehouse_product_rel` VALUES (334, 40, 32, 17, '2020-02-19 00:04:26', '2020-02-18 23:44:21', 0, 8000, '2020-02-17 00:00:00', 0);
INSERT INTO `del_warehouse_product_rel` VALUES (335, 42, 32, 26, '2020-02-19 00:04:26', '2020-02-18 23:44:40', 0, 8000, '2020-02-17 00:00:00', 0);
INSERT INTO `del_warehouse_product_rel` VALUES (336, 43, 32, 22, '2020-02-19 00:04:26', '2020-02-18 23:44:55', 0, 8000, '2020-02-17 00:00:00', 0);
INSERT INTO `del_warehouse_product_rel` VALUES (337, 46, 32, 6, '2020-02-19 00:04:26', '2020-02-18 23:45:10', 0, 8200, '2020-02-17 00:00:00', 0);
INSERT INTO `del_warehouse_product_rel` VALUES (338, 47, 32, 20, '2020-02-19 00:04:26', '2020-02-18 23:45:28', 0, 8200, '2020-02-17 00:00:00', 0);
INSERT INTO `del_warehouse_product_rel` VALUES (339, 48, 32, 12, '2020-02-19 00:04:26', '2020-02-18 23:46:08', 0, 7800, '2020-02-17 00:00:00', 0);
INSERT INTO `del_warehouse_product_rel` VALUES (340, 50, 32, 23, '2020-02-19 00:04:26', '2020-02-18 23:46:23', 0, 7800, '2020-02-17 00:00:00', 0);
INSERT INTO `del_warehouse_product_rel` VALUES (341, 51, 32, 33, '2020-02-19 00:04:26', '2020-02-18 23:46:46', 0, 7800, '2020-02-17 00:00:00', 0);
INSERT INTO `del_warehouse_product_rel` VALUES (342, 52, 32, 16, '2020-02-19 00:04:26', '2020-02-18 23:47:15', 0, 7800, '2020-02-17 00:00:00', 0);
INSERT INTO `del_warehouse_product_rel` VALUES (343, 94, 32, 14, '2020-02-19 00:04:26', '2020-02-18 23:47:37', 0, 8000, '2020-02-17 00:00:00', 0);
INSERT INTO `del_warehouse_product_rel` VALUES (344, 57, 32, 12, '2020-02-19 00:04:26', '2020-02-18 23:47:55', 0, 7800, '2020-02-17 00:00:00', 0);
INSERT INTO `del_warehouse_product_rel` VALUES (345, 58, 32, 19, '2020-02-19 00:04:26', '2020-02-18 23:48:14', 0, 7800, '2020-02-17 00:00:00', 0);
INSERT INTO `del_warehouse_product_rel` VALUES (346, 56, 32, 21, '2020-02-19 00:04:26', '2020-02-18 23:48:43', 0, 7800, '2020-02-17 00:00:00', 0);
INSERT INTO `del_warehouse_product_rel` VALUES (347, 96, 32, 25, '2020-02-19 00:04:26', '2020-02-18 23:49:00', 0, 7800, '2020-02-17 00:00:00', 0);
INSERT INTO `del_warehouse_product_rel` VALUES (348, 55, 32, 24, '2020-02-19 00:04:26', '2020-02-18 23:49:19', 0, 7800, '2020-02-17 00:00:00', 0);
INSERT INTO `del_warehouse_product_rel` VALUES (349, 141, 32, 10, '2020-02-19 00:04:26', '2020-02-18 23:49:34', 0, 8500, '2020-02-17 00:00:00', 0);
INSERT INTO `del_warehouse_product_rel` VALUES (350, 22, 32, 10, '2020-02-19 00:04:26', '2020-02-18 23:49:52', 0, 7800, '2020-02-17 00:00:00', 0);
INSERT INTO `del_warehouse_product_rel` VALUES (351, 59, 32, 4, '2020-02-19 00:04:26', '2020-02-18 23:50:13', 0, 8400, '2020-02-17 00:00:00', 0);
INSERT INTO `del_warehouse_product_rel` VALUES (352, 93, 32, 11, '2020-02-19 00:04:26', '2020-02-18 23:50:39', 0, 8200, '2020-02-17 00:00:00', 0);
INSERT INTO `del_warehouse_product_rel` VALUES (353, 62, 32, 22, '2020-02-19 00:04:26', '2020-02-18 23:50:56', 0, 8700, '2020-02-17 00:00:00', 0);
INSERT INTO `del_warehouse_product_rel` VALUES (354, 66, 32, 13, '2020-02-19 00:04:26', '2020-02-18 23:51:24', 0, 8700, '2020-02-17 00:00:00', 0);
INSERT INTO `del_warehouse_product_rel` VALUES (355, 61, 32, 15, '2020-02-19 00:04:26', '2020-02-18 23:51:46', 0, 8000, '2020-02-17 00:00:00', 0);
INSERT INTO `del_warehouse_product_rel` VALUES (356, 67, 32, 2, '2020-02-19 00:04:26', '2020-02-18 23:52:03', 0, 8200, '2020-02-17 00:00:00', 0);
INSERT INTO `del_warehouse_product_rel` VALUES (357, 68, 32, 5, '2020-02-19 00:04:26', '2020-02-18 23:52:25', 0, 8200, '2020-02-17 00:00:00', 0);
INSERT INTO `del_warehouse_product_rel` VALUES (358, 69, 32, 12, '2020-02-19 00:04:26', '2020-02-18 23:52:53', 0, 8200, '2020-02-17 00:00:00', 0);
INSERT INTO `del_warehouse_product_rel` VALUES (359, 70, 32, 13, '2020-02-19 00:04:26', '2020-02-18 23:53:17', 0, 8200, '2020-02-17 00:00:00', 0);
INSERT INTO `del_warehouse_product_rel` VALUES (360, 71, 32, 11, '2020-02-19 00:04:26', '2020-02-18 23:53:39', 0, 8200, '2020-02-17 00:00:00', 0);
INSERT INTO `del_warehouse_product_rel` VALUES (361, 72, 32, 14, '2020-02-19 00:04:26', '2020-02-18 23:54:04', 0, 7800, '2020-02-17 00:00:00', 0);
INSERT INTO `del_warehouse_product_rel` VALUES (362, 74, 32, 5, '2020-02-19 00:04:26', '2020-02-18 23:54:40', 0, 8200, '2020-02-17 00:00:00', 0);
INSERT INTO `del_warehouse_product_rel` VALUES (363, 75, 32, 12, '2020-02-19 00:04:26', '2020-02-18 23:54:57', 0, 8200, '2020-02-17 00:00:00', 0);
INSERT INTO `del_warehouse_product_rel` VALUES (364, 65, 32, 11, '2020-02-19 00:04:26', '2020-02-18 23:55:17', 0, 8500, '2020-02-17 00:00:00', 0);
INSERT INTO `del_warehouse_product_rel` VALUES (365, 76, 32, 10, '2020-02-19 00:04:26', '2020-02-18 23:55:34', 0, 8200, '2020-02-17 00:00:00', 0);
INSERT INTO `del_warehouse_product_rel` VALUES (366, 77, 32, 4, '2020-02-19 00:04:26', '2020-02-18 23:55:53', 0, 7800, '2020-02-17 00:00:00', 0);
INSERT INTO `del_warehouse_product_rel` VALUES (367, 78, 32, 1, '2020-02-19 00:04:26', '2020-02-18 23:56:22', 0, 8000, '2020-02-17 00:00:00', 0);
INSERT INTO `del_warehouse_product_rel` VALUES (368, 81, 32, 7, '2020-02-19 00:04:26', '2020-02-18 23:56:40', 0, 8400, '2020-02-17 00:00:00', 0);
INSERT INTO `del_warehouse_product_rel` VALUES (369, 45, 32, 15, '2020-02-19 00:04:26', '2020-02-18 23:56:54', 0, 8800, '2020-02-17 00:00:00', 0);
INSERT INTO `del_warehouse_product_rel` VALUES (370, 79, 32, 4, '2020-02-19 00:04:26', '2020-02-18 23:57:13', 0, 8200, '2020-02-17 00:00:00', 0);
INSERT INTO `del_warehouse_product_rel` VALUES (371, 80, 32, 6, '2020-02-19 00:04:26', '2020-02-18 23:57:30', 0, 8000, '2020-02-17 00:00:00', 0);
INSERT INTO `del_warehouse_product_rel` VALUES (372, 139, 32, 8, '2020-02-19 00:04:26', '2020-02-18 23:57:45', 0, 8500, '2020-02-17 00:00:00', 0);
INSERT INTO `del_warehouse_product_rel` VALUES (373, 83, 32, 9, '2020-02-19 00:04:26', '2020-02-18 23:57:58', 0, 8200, '2020-02-17 00:00:00', 0);
INSERT INTO `del_warehouse_product_rel` VALUES (374, 84, 32, 9, '2020-02-19 00:04:26', '2020-02-18 23:58:17', 0, 8000, '2020-02-17 00:00:00', 0);
INSERT INTO `del_warehouse_product_rel` VALUES (375, 20, 32, 8, '2020-02-19 00:04:26', '2020-02-18 23:58:33', 0, 8200, '2020-02-17 00:00:00', 0);
INSERT INTO `del_warehouse_product_rel` VALUES (376, 85, 32, 8, '2020-02-19 00:04:26', '2020-02-18 23:58:49', 0, 8200, '2020-02-17 00:00:00', 0);
INSERT INTO `del_warehouse_product_rel` VALUES (377, 49, 32, 9, '2020-02-19 00:04:26', '2020-02-18 23:59:10', 0, 8800, '2020-02-17 00:00:00', 0);
INSERT INTO `del_warehouse_product_rel` VALUES (378, 86, 32, 14, '2020-02-19 00:04:26', '2020-02-18 23:59:24', 0, 8800, '2020-02-17 00:00:00', 0);
INSERT INTO `del_warehouse_product_rel` VALUES (379, 87, 32, 3, '2020-02-19 00:04:26', '2020-02-18 23:59:38', 0, 8200, '2020-02-17 00:00:00', 0);
INSERT INTO `del_warehouse_product_rel` VALUES (380, 54, 32, 2, '2020-02-19 00:04:26', '2020-02-19 00:00:00', 0, 8200, '2020-02-17 00:00:00', 0);
INSERT INTO `del_warehouse_product_rel` VALUES (381, 44, 32, 14, '2020-02-19 00:04:26', '2020-02-19 00:00:15', 0, 8200, '2020-02-17 00:00:00', 0);
INSERT INTO `del_warehouse_product_rel` VALUES (382, 88, 32, 5, '2020-02-19 00:04:26', '2020-02-19 00:00:34', 0, 8800, '2020-02-17 00:00:00', 0);
INSERT INTO `del_warehouse_product_rel` VALUES (383, 89, 32, 4, '2020-02-19 00:04:26', '2020-02-19 00:00:50', 0, 8200, '2020-02-17 00:00:00', 0);
INSERT INTO `del_warehouse_product_rel` VALUES (384, 132, 32, 14, '2020-02-19 00:04:26', '2020-02-19 00:01:06', 0, 4800, '2020-02-17 00:00:00', 0);
INSERT INTO `del_warehouse_product_rel` VALUES (385, 103, 32, 9, '2020-02-19 00:04:26', '2020-02-19 00:01:24', 0, 8500, '2020-02-17 00:00:00', 0);
INSERT INTO `del_warehouse_product_rel` VALUES (386, 104, 32, 5, '2020-02-19 00:04:26', '2020-02-19 00:01:45', 0, 8200, '2020-02-17 00:00:00', 0);
INSERT INTO `del_warehouse_product_rel` VALUES (387, 106, 32, 1, '2020-02-19 00:04:26', '2020-02-19 00:03:04', 0, 8400, '2020-02-17 00:00:00', 0);
INSERT INTO `del_warehouse_product_rel` VALUES (388, 108, 32, 3, '2020-02-19 00:04:26', '2020-02-19 00:03:19', 0, 8700, '2020-02-17 00:00:00', 0);
INSERT INTO `del_warehouse_product_rel` VALUES (389, 107, 32, 3, '2020-02-19 00:04:26', '2020-02-19 00:03:35', 0, 8200, '2020-02-17 00:00:00', 0);
INSERT INTO `del_warehouse_product_rel` VALUES (390, 136, 32, 10, '2020-02-19 00:04:26', '2020-02-19 00:04:03', 0, 9000, '2020-02-17 00:00:00', 0);
INSERT INTO `del_warehouse_product_rel` VALUES (391, 146, 32, 10, '2020-02-19 00:11:11', '2020-02-19 00:06:05', 0, 8500, '2020-02-17 00:00:00', 0);
INSERT INTO `del_warehouse_product_rel` VALUES (392, 95, 32, 10, '2020-02-19 00:11:11', '2020-02-19 00:06:28', 0, 8000, '2020-02-17 00:00:00', 0);
INSERT INTO `del_warehouse_product_rel` VALUES (393, 137, 32, 10, '2020-02-19 00:11:11', '2020-02-19 00:06:42', 0, 8200, '2020-02-17 00:00:00', 0);
INSERT INTO `del_warehouse_product_rel` VALUES (394, 82, 32, 10, '2020-02-19 00:11:11', '2020-02-19 00:07:14', 0, 8500, '2020-02-17 00:00:00', 0);
INSERT INTO `del_warehouse_product_rel` VALUES (395, 135, 32, 10, '2020-02-19 00:11:11', '2020-02-19 00:07:26', 0, 8500, '2020-02-17 00:00:00', 0);
INSERT INTO `del_warehouse_product_rel` VALUES (396, 113, 32, 11, '2020-02-19 00:11:11', '2020-02-19 00:07:44', 0, 8200, '2020-02-17 00:00:00', 0);
INSERT INTO `del_warehouse_product_rel` VALUES (397, 143, 32, 10, '2020-02-19 00:11:11', '2020-02-19 00:08:19', 0, 8500, '2020-02-17 00:00:00', 0);
INSERT INTO `del_warehouse_product_rel` VALUES (398, 142, 32, 10, '2020-02-19 00:11:11', '2020-02-19 00:08:35', 0, 8500, '2020-02-17 00:00:00', 0);
INSERT INTO `del_warehouse_product_rel` VALUES (399, 90, 32, 10, '2020-02-19 00:11:11', '2020-02-19 00:08:53', 0, 8400, '2020-02-17 00:00:00', 0);
INSERT INTO `del_warehouse_product_rel` VALUES (400, 91, 32, 10, '2020-02-19 00:11:11', '2020-02-19 00:09:06', 0, 8400, '2020-02-17 00:00:00', 0);
INSERT INTO `del_warehouse_product_rel` VALUES (401, 97, 32, 6, '2020-02-19 00:11:11', '2020-02-19 00:09:27', 0, 9000, '2020-02-17 00:00:00', 0);
INSERT INTO `del_warehouse_product_rel` VALUES (402, 98, 32, 9, '2020-02-19 00:11:11', '2020-02-19 00:09:46', 0, 9000, '2020-02-17 00:00:00', 0);
INSERT INTO `del_warehouse_product_rel` VALUES (403, 64, 32, 5, '2020-02-19 00:11:11', '2020-02-19 00:10:04', 0, 7800, '2020-02-17 00:00:00', 0);
INSERT INTO `del_warehouse_product_rel` VALUES (404, 63, 32, 12, '2020-02-19 00:11:11', '2020-02-19 00:10:21', 0, 7800, '2020-02-17 00:00:00', 0);
INSERT INTO `del_warehouse_product_rel` VALUES (405, 101, 32, 5, '2020-02-19 00:11:11', '2020-02-19 00:10:36', 0, 7800, '2020-02-17 00:00:00', 0);
INSERT INTO `del_warehouse_product_rel` VALUES (406, 73, 32, 5, '2020-02-19 00:11:11', '2020-02-19 00:10:52', 0, 7800, '2020-02-17 00:00:00', 0);
INSERT INTO `del_warehouse_product_rel` VALUES (407, 134, 32, 1, '2020-02-19 00:11:11', '2020-02-19 00:11:06', 0, 8200, '2020-02-17 00:00:00', 0);
INSERT INTO `del_warehouse_product_rel` VALUES (408, 147, 32, 10, '2020-02-19 00:15:48', '2020-02-19 00:15:45', 0, 8500, '2020-02-17 00:00:00', 0);
INSERT INTO `del_warehouse_product_rel` VALUES (409, 131, 32, 127, '2020-02-19 00:18:06', '2020-02-19 00:17:56', 0, 2650, '2020-02-17 00:00:00', 0);
INSERT INTO `del_warehouse_product_rel` VALUES (410, 130, 32, 57, '2020-02-19 00:19:42', '2020-02-19 00:19:37', 0, 1300, '2020-02-17 00:00:00', 0);
INSERT INTO `del_warehouse_product_rel` VALUES (411, 21, 33, 10, '2020-02-19 12:54:35', '2020-02-19 12:54:31', 0, 7800, '2020-02-19 00:00:00', 0);
INSERT INTO `del_warehouse_product_rel` VALUES (412, 21, 33, 160, '2020-02-23 16:39:13', '2020-02-23 16:39:03', 0, 7800, '2020-02-23 00:00:00', 0);
INSERT INTO `del_warehouse_product_rel` VALUES (413, 151, 33, 100, '2020-02-25 09:49:24', '2020-02-25 09:49:22', 0, 8000, '2020-02-25 00:00:00', 0);
INSERT INTO `del_warehouse_product_rel` VALUES (414, 22, 34, 10, '2020-02-29 21:48:38', '2020-02-29 21:48:35', 0, 7800, '2020-02-17 00:00:00', 0);

-- ----------------------------
-- Table structure for fleet_address
-- ----------------------------
DROP TABLE IF EXISTS `fleet_address`;
CREATE TABLE `fleet_address`  (
  `id` bigint(20) UNSIGNED NOT NULL AUTO_INCREMENT,
  `district_id` bigint(20) UNSIGNED NOT NULL,
  `khoroo_id` bigint(20) UNSIGNED NOT NULL,
  `lat` double NOT NULL,
  `lng` double NOT NULL,
  `note` varchar(1000) CHARACTER SET utf8 COLLATE utf8_unicode_ci NOT NULL,
  `datecreated` timestamp(0) NOT NULL DEFAULT CURRENT_TIMESTAMP(0),
  `datemodified` timestamp(0) NOT NULL ON UPDATE CURRENT_TIMESTAMP(0),
  `createduser_id` bigint(20) NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `Index_2`(`district_id`) USING BTREE,
  INDEX `Index_3`(`khoroo_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Compact;

-- ----------------------------
-- Table structure for meta_contact_group
-- ----------------------------
DROP TABLE IF EXISTS `meta_contact_group`;
CREATE TABLE `meta_contact_group`  (
  `id` bigint(20) UNSIGNED NOT NULL AUTO_INCREMENT,
  `contact_group_name` varchar(45) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for meta_contact_type
-- ----------------------------
DROP TABLE IF EXISTS `meta_contact_type`;
CREATE TABLE `meta_contact_type`  (
  `id` bigint(20) UNSIGNED NOT NULL AUTO_INCREMENT,
  `contact_type_name` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `contact_group_id` bigint(20) UNSIGNED NULL DEFAULT NULL,
  `contact_type_engname` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci NOT NULL DEFAULT '',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for meta_customer_group
-- ----------------------------
DROP TABLE IF EXISTS `meta_customer_group`;
CREATE TABLE `meta_customer_group`  (
  `id` bigint(20) UNSIGNED NOT NULL AUTO_INCREMENT,
  `customer_group_name` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for meta_department
-- ----------------------------
DROP TABLE IF EXISTS `meta_department`;
CREATE TABLE `meta_department`  (
  `id` bigint(20) UNSIGNED NOT NULL AUTO_INCREMENT,
  `department_name` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for meta_org_action_type
-- ----------------------------
DROP TABLE IF EXISTS `meta_org_action_type`;
CREATE TABLE `meta_org_action_type`  (
  `id` bigint(20) UNSIGNED NOT NULL AUTO_INCREMENT,
  `org_action_type_name` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for meta_org_own_type
-- ----------------------------
DROP TABLE IF EXISTS `meta_org_own_type`;
CREATE TABLE `meta_org_own_type`  (
  `id` bigint(20) UNSIGNED NOT NULL AUTO_INCREMENT,
  `org_own_type_name` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for meta_org_type
-- ----------------------------
DROP TABLE IF EXISTS `meta_org_type`;
CREATE TABLE `meta_org_type`  (
  `id` bigint(20) UNSIGNED NOT NULL AUTO_INCREMENT,
  `org_type_name` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for meta_payment_type
-- ----------------------------
DROP TABLE IF EXISTS `meta_payment_type`;
CREATE TABLE `meta_payment_type`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `payment_type_name` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for meta_tag
-- ----------------------------
DROP TABLE IF EXISTS `meta_tag`;
CREATE TABLE `meta_tag`  (
  `id` bigint(20) UNSIGNED NOT NULL AUTO_INCREMENT,
  `tag_name` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci NOT NULL,
  `org_id` bigint(20) UNSIGNED NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for meta_transport_type
-- ----------------------------
DROP TABLE IF EXISTS `meta_transport_type`;
CREATE TABLE `meta_transport_type`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `transport_type_name` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for sumtest
-- ----------------------------
DROP TABLE IF EXISTS `sumtest`;
CREATE TABLE `sumtest`  (
  `t` int(11) NULL DEFAULT 0
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of sumtest
-- ----------------------------
INSERT INTO `sumtest` VALUES (1);
INSERT INTO `sumtest` VALUES (1);
INSERT INTO `sumtest` VALUES (7);

-- ----------------------------
-- Table structure for sys_cargo
-- ----------------------------
DROP TABLE IF EXISTS `sys_cargo`;
CREATE TABLE `sys_cargo`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `cargo_type_id` int(11) NULL DEFAULT 0,
  `cargo_count` int(11) NULL DEFAULT 0,
  `special_id` int(11) NULL DEFAULT 0,
  `work_request_id` bigint(20) NULL DEFAULT NULL,
  `cargo_size` double NULL DEFAULT 0,
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `work_request_id`(`work_request_id`) USING BTREE,
  CONSTRAINT `sys_cargo_ibfk_1` FOREIGN KEY (`work_request_id`) REFERENCES `sys_work_request` (`id`) ON DELETE CASCADE ON UPDATE RESTRICT,
  CONSTRAINT `sys_cargo_ibfk_2` FOREIGN KEY (`work_request_id`) REFERENCES `sys_work_request` (`id`) ON DELETE CASCADE ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for sys_cargo_detail
-- ----------------------------
DROP TABLE IF EXISTS `sys_cargo_detail`;
CREATE TABLE `sys_cargo_detail`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `cargo_weight` double NULL DEFAULT 0,
  `cargo_height` double NULL DEFAULT 0,
  `cargo_wide` double NULL DEFAULT 0,
  `cargo_width` double NULL DEFAULT 0,
  `cargo_id` bigint(20) NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `cargo_id`(`cargo_id`) USING BTREE,
  CONSTRAINT `sys_cargo_detail_ibfk_1` FOREIGN KEY (`cargo_id`) REFERENCES `sys_quotation_cargo` (`id`) ON DELETE CASCADE ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for sys_cargo_product_rel
-- ----------------------------
DROP TABLE IF EXISTS `sys_cargo_product_rel`;
CREATE TABLE `sys_cargo_product_rel`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `cargo_id` bigint(20) NULL DEFAULT NULL,
  `product_id` bigint(20) NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `cargo_id`(`cargo_id`) USING BTREE,
  INDEX `product_id`(`product_id`) USING BTREE,
  CONSTRAINT `sys_cargo_product_rel_ibfk_1` FOREIGN KEY (`cargo_id`) REFERENCES `sys_cargo` (`id`) ON DELETE CASCADE ON UPDATE RESTRICT,
  CONSTRAINT `sys_cargo_product_rel_ibfk_2` FOREIGN KEY (`product_id`) REFERENCES `sys_product` (`id`) ON DELETE CASCADE ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for sys_city
-- ----------------------------
DROP TABLE IF EXISTS `sys_city`;
CREATE TABLE `sys_city`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `country_code` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `city_name` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `lat` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `lng` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for sys_const_station
-- ----------------------------
DROP TABLE IF EXISTS `sys_const_station`;
CREATE TABLE `sys_const_station`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `const_station_name` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for sys_container
-- ----------------------------
DROP TABLE IF EXISTS `sys_container`;
CREATE TABLE `sys_container`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `container_type_id` bigint(20) NULL DEFAULT NULL,
  `owner_id` bigint(20) NULL DEFAULT NULL,
  `owner_code` varchar(50) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `quotation_id` bigint(20) NULL DEFAULT NULL,
  `free_day` int(11) NULL DEFAULT 0,
  `container_price` double NULL DEFAULT 0,
  `container_measure` varchar(50) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT '',
  `work_request_id` bigint(20) NULL DEFAULT NULL,
  `agent_id` bigint(20) NULL DEFAULT NULL,
  `currency_abbr` varchar(50) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT '',
  `container_number_date` timestamp(0) NULL DEFAULT NULL,
  `container_number` varchar(50) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT '',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `container_type_fk`(`container_type_id`) USING BTREE,
  INDEX `work_request_id`(`work_request_id`) USING BTREE,
  CONSTRAINT `container_type_fk` FOREIGN KEY (`container_type_id`) REFERENCES `sys_container_type` (`id`) ON DELETE SET NULL ON UPDATE RESTRICT,
  CONSTRAINT `sys_container_ibfk_1` FOREIGN KEY (`work_request_id`) REFERENCES `sys_work_request` (`id`) ON DELETE CASCADE ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for sys_container_type
-- ----------------------------
DROP TABLE IF EXISTS `sys_container_type`;
CREATE TABLE `sys_container_type`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `container_type_name` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for sys_containerowner_agent_rel
-- ----------------------------
DROP TABLE IF EXISTS `sys_containerowner_agent_rel`;
CREATE TABLE `sys_containerowner_agent_rel`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `agent_id` bigint(20) NULL DEFAULT NULL,
  `owner_id` bigint(20) NULL DEFAULT NULL,
  `free_day` int(11) NULL DEFAULT 0,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for sys_cost_area
-- ----------------------------
DROP TABLE IF EXISTS `sys_cost_area`;
CREATE TABLE `sys_cost_area`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `area_name` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for sys_cost_category
-- ----------------------------
DROP TABLE IF EXISTS `sys_cost_category`;
CREATE TABLE `sys_cost_category`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `cat_name` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for sys_cost_type
-- ----------------------------
DROP TABLE IF EXISTS `sys_cost_type`;
CREATE TABLE `sys_cost_type`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `cost_type_name` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `category_id` bigint(20) NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `category_id`(`category_id`) USING BTREE,
  CONSTRAINT `sys_cost_type_ibfk_1` FOREIGN KEY (`category_id`) REFERENCES `sys_cost_category` (`id`) ON DELETE SET NULL ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for sys_country
-- ----------------------------
DROP TABLE IF EXISTS `sys_country`;
CREATE TABLE `sys_country`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `country_code` varchar(50) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `country_name` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for sys_currency
-- ----------------------------
DROP TABLE IF EXISTS `sys_currency`;
CREATE TABLE `sys_currency`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `currency_name` varchar(50) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT '',
  `currency_map_mnt` double NULL DEFAULT 1,
  `currency_abbr` varchar(50) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT '',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for sys_customer
-- ----------------------------
DROP TABLE IF EXISTS `sys_customer`;
CREATE TABLE `sys_customer`  (
  `id` bigint(20) UNSIGNED NOT NULL AUTO_INCREMENT,
  `customer_name` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `customer_name_eng` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `customer_group_id` bigint(20) UNSIGNED NULL DEFAULT NULL,
  `org_id` bigint(20) UNSIGNED NULL DEFAULT NULL,
  `org_type_id` bigint(20) UNSIGNED NULL DEFAULT NULL,
  `org_own_type_id` bigint(20) UNSIGNED NULL DEFAULT NULL,
  `org_action_type_id` bigint(20) NULL DEFAULT NULL,
  `note` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `created_user_id` bigint(20) UNSIGNED NULL DEFAULT NULL,
  `date_created` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP(0),
  `customer_type` int(11) NULL DEFAULT 1,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_unicode_ci COMMENT = '1 bval - zahialagch /hariltsagch/\r\n2 bval - ilgeegch \r\n3 bval - teeverlegch /agent/\r\n4 bval - chingelegiin ezemshigch bn shde ' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for sys_customer_branch
-- ----------------------------
DROP TABLE IF EXISTS `sys_customer_branch`;
CREATE TABLE `sys_customer_branch`  (
  `id` int(10) UNSIGNED NOT NULL AUTO_INCREMENT,
  `customer_id` int(10) UNSIGNED NOT NULL,
  `branch_name` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for sys_customer_contact
-- ----------------------------
DROP TABLE IF EXISTS `sys_customer_contact`;
CREATE TABLE `sys_customer_contact`  (
  `id` bigint(20) UNSIGNED NOT NULL AUTO_INCREMENT,
  `customer_id` bigint(20) UNSIGNED NULL DEFAULT NULL,
  `contact_type_id` bigint(20) UNSIGNED NULL DEFAULT NULL,
  `contact_value` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `is_active` bigint(20) UNSIGNED NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for sys_customer_staff
-- ----------------------------
DROP TABLE IF EXISTS `sys_customer_staff`;
CREATE TABLE `sys_customer_staff`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `customer_id` bigint(20) NULL DEFAULT NULL,
  `first_name` varchar(50) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `last_name` varchar(50) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `image_path` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `department_id` bigint(20) NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for sys_customer_staff_contact
-- ----------------------------
DROP TABLE IF EXISTS `sys_customer_staff_contact`;
CREATE TABLE `sys_customer_staff_contact`  (
  `id` bigint(20) UNSIGNED NOT NULL AUTO_INCREMENT,
  `customer_staff_id` bigint(20) UNSIGNED NULL DEFAULT NULL,
  `contact_type_id` bigint(20) UNSIGNED NULL DEFAULT NULL,
  `contact_value` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `is_active` bigint(20) UNSIGNED NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for sys_customer_tag
-- ----------------------------
DROP TABLE IF EXISTS `sys_customer_tag`;
CREATE TABLE `sys_customer_tag`  (
  `id` bigint(20) UNSIGNED NOT NULL AUTO_INCREMENT,
  `customer_id` bigint(20) UNSIGNED NOT NULL,
  `tag_id` bigint(20) UNSIGNED NOT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for sys_dstation_route_rel
-- ----------------------------
DROP TABLE IF EXISTS `sys_dstation_route_rel`;
CREATE TABLE `sys_dstation_route_rel`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `route_id` bigint(20) NULL DEFAULT NULL,
  `station_id` bigint(20) NULL DEFAULT NULL,
  `inconterm_condition` varchar(50) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `is_start_point` int(11) NULL DEFAULT 1,
  `load_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP(0),
  `begin_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP(0),
  `duration_day` int(11) NULL DEFAULT 0,
  `end_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP(0),
  `begin_route_id` bigint(20) NULL DEFAULT NULL,
  `cost` double NULL DEFAULT 0,
  `lng` varchar(100) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT '',
  `lnt` varchar(100) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT '',
  `country_name` varchar(100) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT '',
  `city_name` varchar(100) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT '',
  `location_status` varchar(100) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT '',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `begin_route_id`(`begin_route_id`) USING BTREE,
  INDEX `route_kf`(`route_id`) USING BTREE,
  INDEX `station_kf`(`station_id`) USING BTREE,
  CONSTRAINT `route_kf` FOREIGN KEY (`route_id`) REFERENCES `sys_route` (`id`) ON DELETE CASCADE ON UPDATE RESTRICT,
  CONSTRAINT `station_kf` FOREIGN KEY (`station_id`) REFERENCES `sys_dyn_station` (`id`) ON DELETE SET NULL ON UPDATE RESTRICT,
  CONSTRAINT `sys_dstation_route_rel_ibfk_1` FOREIGN KEY (`begin_route_id`) REFERENCES `sys_dstation_route_rel` (`id`) ON DELETE SET NULL ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for sys_dyn_station
-- ----------------------------
DROP TABLE IF EXISTS `sys_dyn_station`;
CREATE TABLE `sys_dyn_station`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `dyn_station_name` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `country_code` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `lng` varchar(100) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `lnt` varchar(100) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `station_code` varchar(50) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT '',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for sys_internal_cost
-- ----------------------------
DROP TABLE IF EXISTS `sys_internal_cost`;
CREATE TABLE `sys_internal_cost`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `cost_type_id` bigint(20) NULL DEFAULT NULL,
  `quotation_id` bigint(20) NULL DEFAULT NULL,
  `cost` double NULL DEFAULT 0,
  `area_id` bigint(20) NULL DEFAULT NULL,
  `category_id` bigint(20) NULL DEFAULT NULL,
  `abbr` varchar(50) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT '',
  `cur_abbr_cost` double NULL DEFAULT 0,
  `cur_mnt_ratio` double NULL DEFAULT 0,
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `internal_cost_type_fk`(`cost_type_id`) USING BTREE,
  INDEX `quotation_id`(`quotation_id`) USING BTREE,
  INDEX `area_id`(`area_id`) USING BTREE,
  INDEX `category_id`(`category_id`) USING BTREE,
  CONSTRAINT `internal_cost_type_fk` FOREIGN KEY (`cost_type_id`) REFERENCES `sys_cost_type` (`id`) ON DELETE SET NULL ON UPDATE RESTRICT,
  CONSTRAINT `sys_internal_cost_ibfk_1` FOREIGN KEY (`quotation_id`) REFERENCES `sys_quotation` (`id`) ON DELETE CASCADE ON UPDATE RESTRICT,
  CONSTRAINT `sys_internal_cost_ibfk_2` FOREIGN KEY (`area_id`) REFERENCES `sys_cost_area` (`id`) ON DELETE SET NULL ON UPDATE RESTRICT,
  CONSTRAINT `sys_internal_cost_ibfk_3` FOREIGN KEY (`category_id`) REFERENCES `sys_cost_category` (`id`) ON DELETE SET NULL ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for sys_org
-- ----------------------------
DROP TABLE IF EXISTS `sys_org`;
CREATE TABLE `sys_org`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `org_name` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `org_name_eng` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `org_type_id` bigint(20) NULL DEFAULT NULL,
  `org_own_type_id` bigint(20) NULL DEFAULT NULL,
  `org_action_type_id` bigint(20) NULL DEFAULT NULL,
  `created_user_id` bigint(20) UNSIGNED NULL DEFAULT NULL,
  `date_created` timestamp(0) NULL DEFAULT NULL,
  `ddd` timestamp(0) NOT NULL DEFAULT CURRENT_TIMESTAMP(0),
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for sys_product
-- ----------------------------
DROP TABLE IF EXISTS `sys_product`;
CREATE TABLE `sys_product`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `product_name` varchar(250) CHARACTER SET utf8 COLLATE utf8_general_ci NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for sys_quotation
-- ----------------------------
DROP TABLE IF EXISTS `sys_quotation`;
CREATE TABLE `sys_quotation`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `customer_id` bigint(20) NULL DEFAULT NULL,
  `work_request_id` bigint(20) NULL DEFAULT NULL,
  `template_id` bigint(20) NULL DEFAULT NULL,
  `is_choosen` int(11) NULL DEFAULT 0,
  `quotation_number` varchar(50) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `created_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP(0),
  `modi_date` timestamp(0) NULL DEFAULT NULL ON UPDATE CURRENT_TIMESTAMP(0),
  `profit` double NULL DEFAULT 0,
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `template_id`(`template_id`) USING BTREE,
  INDEX `work_request_id`(`work_request_id`) USING BTREE,
  CONSTRAINT `sys_quotation_ibfk_1` FOREIGN KEY (`template_id`) REFERENCES `sys_task_template` (`id`) ON DELETE CASCADE ON UPDATE RESTRICT,
  CONSTRAINT `sys_quotation_ibfk_2` FOREIGN KEY (`work_request_id`) REFERENCES `sys_work_request` (`id`) ON DELETE CASCADE ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for sys_quotation_cargo
-- ----------------------------
DROP TABLE IF EXISTS `sys_quotation_cargo`;
CREATE TABLE `sys_quotation_cargo`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `cargo_type_id` int(11) NULL DEFAULT 1,
  `cargo_size` double NOT NULL DEFAULT 0,
  `container_id` bigint(20) NULL DEFAULT NULL,
  `quotation_id` bigint(20) NULL DEFAULT NULL,
  `count` bigint(20) NOT NULL DEFAULT 0,
  `cargo_weight` double NULL DEFAULT 0,
  `cargo_height` double NULL DEFAULT 0,
  `cargo_wide` double NULL DEFAULT 0,
  `cargo_width` double NULL DEFAULT 0,
  `cargo_waggon_type` int(11) NULL DEFAULT 0,
  `waggon_count` int(11) NULL DEFAULT 0,
  `is_truck` int(11) NULL DEFAULT 0,
  `truck_height` int(11) NULL DEFAULT 0,
  `container_measure` varchar(50) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT '',
  `truck_type` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT '',
  `work_request_id` bigint(20) NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `container_fk`(`container_id`) USING BTREE,
  INDEX `work_request_id`(`work_request_id`) USING BTREE,
  CONSTRAINT `container_fk` FOREIGN KEY (`container_id`) REFERENCES `sys_container` (`id`) ON DELETE SET NULL ON UPDATE RESTRICT,
  CONSTRAINT `sys_quotation_cargo_ibfk_1` FOREIGN KEY (`work_request_id`) REFERENCES `sys_work_request` (`id`) ON DELETE CASCADE ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for sys_quotation_static_detail
-- ----------------------------
DROP TABLE IF EXISTS `sys_quotation_static_detail`;
CREATE TABLE `sys_quotation_static_detail`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `customer_fax` varchar(50) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT '',
  `customer_email` varchar(50) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT '',
  `customer_org_address` varchar(50) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT '',
  `quotation_id` bigint(20) NULL DEFAULT NULL,
  `customer_org_id` bigint(20) UNSIGNED NULL DEFAULT NULL,
  `customer_phone` varchar(50) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT '',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `quotation_id`(`quotation_id`) USING BTREE,
  INDEX `sys_customer_fk`(`customer_org_id`) USING BTREE,
  CONSTRAINT `sys_customer_fk` FOREIGN KEY (`customer_org_id`) REFERENCES `sys_customer` (`id`) ON DELETE CASCADE ON UPDATE RESTRICT,
  CONSTRAINT `sys_quotation_static_detail_ibfk_1` FOREIGN KEY (`quotation_id`) REFERENCES `sys_quotation` (`id`) ON DELETE CASCADE ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for sys_quotation_static_price
-- ----------------------------
DROP TABLE IF EXISTS `sys_quotation_static_price`;
CREATE TABLE `sys_quotation_static_price`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `quotation_id` bigint(20) NULL DEFAULT NULL,
  `price_name` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT '',
  `price` double NULL DEFAULT 0,
  `cost_type_id` bigint(20) NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `quotation_id`(`quotation_id`) USING BTREE,
  CONSTRAINT `sys_quotation_static_price_ibfk_1` FOREIGN KEY (`quotation_id`) REFERENCES `sys_quotation` (`id`) ON DELETE CASCADE ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for sys_request_respondent
-- ----------------------------
DROP TABLE IF EXISTS `sys_request_respondent`;
CREATE TABLE `sys_request_respondent`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `customer_id` bigint(20) NULL DEFAULT NULL,
  `person_name` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `phone_number` varchar(50) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `country_id` bigint(20) NULL DEFAULT NULL,
  `description` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `city_id` bigint(20) NULL DEFAULT NULL,
  `address` varchar(500) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `zip_code` varchar(50) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `inconterm_condition` varchar(25) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `istake_from_addr` int(11) NULL DEFAULT 1,
  `work_request_id` bigint(20) NULL DEFAULT NULL,
  `is_sender` int(11) NULL DEFAULT 1,
  `user_id` bigint(20) NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `work_request_id`(`work_request_id`) USING BTREE,
  INDEX `user_id`(`user_id`) USING BTREE,
  CONSTRAINT `sys_request_respondent_ibfk_1` FOREIGN KEY (`work_request_id`) REFERENCES `sys_work_request` (`id`) ON DELETE CASCADE ON UPDATE RESTRICT,
  CONSTRAINT `sys_request_respondent_ibfk_2` FOREIGN KEY (`user_id`) REFERENCES `banqtechcore_user` (`id`) ON DELETE SET NULL ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for sys_route
-- ----------------------------
DROP TABLE IF EXISTS `sys_route`;
CREATE TABLE `sys_route`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `quotation_id` bigint(20) NULL DEFAULT NULL,
  `quotation_cargo_id` bigint(20) NULL DEFAULT NULL,
  `agent_id` bigint(20) NULL DEFAULT NULL,
  `cost` double(10, 2) NOT NULL DEFAULT 0.00,
  `route_type` int(11) NULL DEFAULT 1,
  `abbr` varchar(50) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT '',
  `cur_abbr_cost` double NULL DEFAULT 0,
  `cur_mnt_ratio` double NULL DEFAULT 0,
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `route_quotation_fk`(`quotation_id`) USING BTREE,
  INDEX `quotation_cargo_fk`(`quotation_cargo_id`) USING BTREE,
  CONSTRAINT `quotation_cargo_fk` FOREIGN KEY (`quotation_cargo_id`) REFERENCES `sys_quotation_cargo` (`id`) ON DELETE SET NULL ON UPDATE RESTRICT,
  CONSTRAINT `route_quotation_fk` FOREIGN KEY (`quotation_id`) REFERENCES `sys_quotation` (`id`) ON DELETE CASCADE ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for sys_route_shipmenttype_rel
-- ----------------------------
DROP TABLE IF EXISTS `sys_route_shipmenttype_rel`;
CREATE TABLE `sys_route_shipmenttype_rel`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `route_id` bigint(20) NULL DEFAULT NULL,
  `shipment_type_id` bigint(20) NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `route_fk`(`route_id`) USING BTREE,
  INDEX `shipment_type_fk`(`shipment_type_id`) USING BTREE,
  CONSTRAINT `route_fk` FOREIGN KEY (`route_id`) REFERENCES `sys_route` (`id`) ON DELETE CASCADE ON UPDATE RESTRICT,
  CONSTRAINT `shipment_type_fk` FOREIGN KEY (`shipment_type_id`) REFERENCES `sys_shipment_type` (`id`) ON DELETE CASCADE ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for sys_shipment_type
-- ----------------------------
DROP TABLE IF EXISTS `sys_shipment_type`;
CREATE TABLE `sys_shipment_type`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `shipment_name` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `shipment_icon` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for sys_task
-- ----------------------------
DROP TABLE IF EXISTS `sys_task`;
CREATE TABLE `sys_task`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `parent_id` bigint(20) NULL DEFAULT NULL,
  `name` varchar(1000) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `begin_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP(0),
  `end_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP(0),
  `description` text CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL,
  `customer_id` bigint(20) NULL DEFAULT NULL,
  `taskcontainer_id` bigint(20) NULL DEFAULT NULL,
  `task_template_id` bigint(20) NULL DEFAULT NULL,
  `task_template_header_id` bigint(20) NULL DEFAULT NULL,
  `created_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP(0),
  `modi_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP(0) ON UPDATE CURRENT_TIMESTAMP(0),
  `is_done` int(11) NULL DEFAULT 0,
  `task_id` bigint(20) NULL DEFAULT NULL,
  `order_id` int(11) NULL DEFAULT 0,
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `task_id`(`task_id`) USING BTREE,
  INDEX `task_template_header_id`(`task_template_header_id`) USING BTREE,
  CONSTRAINT `sys_task_ibfk_1` FOREIGN KEY (`task_template_header_id`) REFERENCES `sys_task_templateheader` (`id`) ON DELETE CASCADE ON UPDATE RESTRICT,
  CONSTRAINT `sys_task_ibfk_2` FOREIGN KEY (`task_id`) REFERENCES `sys_task` (`id`) ON DELETE SET NULL ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for sys_task_action
-- ----------------------------
DROP TABLE IF EXISTS `sys_task_action`;
CREATE TABLE `sys_task_action`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `action_name` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `action_description` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `created_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP(0),
  `modi_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP(0) ON UPDATE CURRENT_TIMESTAMP(0),
  `action_href` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `function_name` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for sys_task_action_rel
-- ----------------------------
DROP TABLE IF EXISTS `sys_task_action_rel`;
CREATE TABLE `sys_task_action_rel`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `action_id` bigint(20) NULL DEFAULT NULL,
  `task_id` bigint(20) NULL DEFAULT NULL,
  `create_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP(0),
  `modi_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP(0) ON UPDATE CURRENT_TIMESTAMP(0),
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for sys_task_comment
-- ----------------------------
DROP TABLE IF EXISTS `sys_task_comment`;
CREATE TABLE `sys_task_comment`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `comment_description` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `user_id` bigint(20) NULL DEFAULT NULL,
  `task_id` bigint(20) NULL DEFAULT NULL,
  `created_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP(0),
  `modi_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP(0) ON UPDATE CURRENT_TIMESTAMP(0),
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `task_id`(`task_id`) USING BTREE,
  INDEX `user_id`(`user_id`) USING BTREE,
  CONSTRAINT `sys_task_comment_ibfk_1` FOREIGN KEY (`task_id`) REFERENCES `sys_task` (`id`) ON DELETE CASCADE ON UPDATE RESTRICT,
  CONSTRAINT `sys_task_comment_ibfk_2` FOREIGN KEY (`user_id`) REFERENCES `banqtechcore_user` (`id`) ON DELETE CASCADE ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for sys_task_detail
-- ----------------------------
DROP TABLE IF EXISTS `sys_task_detail`;
CREATE TABLE `sys_task_detail`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `task_detail_name` varchar(1000) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `is_done` int(11) NULL DEFAULT 0,
  `task_id` bigint(20) NULL DEFAULT NULL,
  `created_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP(0),
  `modi_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP(0) ON UPDATE CURRENT_TIMESTAMP(0),
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for sys_task_template
-- ----------------------------
DROP TABLE IF EXISTS `sys_task_template`;
CREATE TABLE `sys_task_template`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `task_template_name` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `task_template_code` varchar(50) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `istemplate` int(11) NULL DEFAULT 0,
  `created_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP(0),
  `modi_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP(0) ON UPDATE CURRENT_TIMESTAMP(0),
  `copyed_code` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `is_active` int(11) NULL DEFAULT 1,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for sys_task_templateheader
-- ----------------------------
DROP TABLE IF EXISTS `sys_task_templateheader`;
CREATE TABLE `sys_task_templateheader`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `task_header_name` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `task_template_id` bigint(20) NULL DEFAULT NULL,
  `created_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP(0),
  `modi_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP(0) ON UPDATE CURRENT_TIMESTAMP(0),
  `order_id` int(11) NULL DEFAULT 0,
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `template_key`(`task_template_id`) USING BTREE,
  CONSTRAINT `template_key` FOREIGN KEY (`task_template_id`) REFERENCES `sys_task_template` (`id`) ON DELETE CASCADE ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for sys_taskgroup
-- ----------------------------
DROP TABLE IF EXISTS `sys_taskgroup`;
CREATE TABLE `sys_taskgroup`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `sys_org_id` bigint(20) NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for sys_tasktemplate_customer_rel
-- ----------------------------
DROP TABLE IF EXISTS `sys_tasktemplate_customer_rel`;
CREATE TABLE `sys_tasktemplate_customer_rel`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `task_template_id` bigint(20) NULL DEFAULT NULL,
  `customer_id` bigint(20) NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for sys_temp_user
-- ----------------------------
DROP TABLE IF EXISTS `sys_temp_user`;
CREATE TABLE `sys_temp_user`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `user_name` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT '',
  `user_password` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT '',
  `user_phone` varchar(50) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT '',
  `user_first_name` varchar(50) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT '',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for sys_user_task_rel
-- ----------------------------
DROP TABLE IF EXISTS `sys_user_task_rel`;
CREATE TABLE `sys_user_task_rel`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `user_id` bigint(20) NULL DEFAULT NULL,
  `task_id` bigint(20) NULL DEFAULT NULL,
  `is_mail_sent` int(11) NULL DEFAULT 0,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for sys_work_request
-- ----------------------------
DROP TABLE IF EXISTS `sys_work_request`;
CREATE TABLE `sys_work_request`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `org_id` bigint(20) NULL DEFAULT NULL,
  `customer_id` bigint(20) NULL DEFAULT NULL,
  `transport_type_id` bigint(20) NULL DEFAULT NULL,
  `cat_id` bigint(20) NULL DEFAULT NULL,
  `req_number` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `name` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `payment_type_id` bigint(20) NULL DEFAULT NULL,
  `is_clearance` int(11) NULL DEFAULT 0,
  `task_template_id` bigint(20) NULL DEFAULT NULL,
  `payment_type` int(11) NULL DEFAULT 1,
  `load_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP(0),
  `created_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP(0),
  `modi_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP(0) ON UPDATE CURRENT_TIMESTAMP(0),
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `template_key_req`(`task_template_id`) USING BTREE,
  CONSTRAINT `template_key_req` FOREIGN KEY (`task_template_id`) REFERENCES `sys_task_template` (`id`) ON DELETE CASCADE ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for taskcontainer_cstation_rel
-- ----------------------------
DROP TABLE IF EXISTS `taskcontainer_cstation_rel`;
CREATE TABLE `taskcontainer_cstation_rel`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `taskcontainer_id` bigint(20) NULL DEFAULT NULL,
  `dstation_id` bigint(20) NULL DEFAULT NULL,
  `planned_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP(0),
  `actual_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP(0),
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for testdto
-- ----------------------------
DROP TABLE IF EXISTS `testdto`;
CREATE TABLE `testdto`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `name` varchar(50) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for testt
-- ----------------------------
DROP TABLE IF EXISTS `testt`;
CREATE TABLE `testt`  (
  `name` varchar(5) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of testt
-- ----------------------------
INSERT INTO `testt` VALUES ('Peter');

-- ----------------------------
-- Table structure for workrequest_dstation_rel
-- ----------------------------
DROP TABLE IF EXISTS `workrequest_dstation_rel`;
CREATE TABLE `workrequest_dstation_rel`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `work_request_id` bigint(20) NULL DEFAULT NULL,
  `dstation_id` bigint(20) NULL DEFAULT NULL,
  `planned_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP(0),
  `actual_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP(0),
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for workrequest_shipment_type_rel
-- ----------------------------
DROP TABLE IF EXISTS `workrequest_shipment_type_rel`;
CREATE TABLE `workrequest_shipment_type_rel`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `shipment_type_id` bigint(20) NULL DEFAULT NULL,
  `work_request_id` bigint(20) NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `shipment_type_id`(`shipment_type_id`) USING BTREE,
  INDEX `work_request_id`(`work_request_id`) USING BTREE,
  CONSTRAINT `workrequest_shipment_type_rel_ibfk_1` FOREIGN KEY (`shipment_type_id`) REFERENCES `sys_shipment_type` (`id`) ON DELETE CASCADE ON UPDATE RESTRICT,
  CONSTRAINT `workrequest_shipment_type_rel_ibfk_2` FOREIGN KEY (`work_request_id`) REFERENCES `sys_work_request` (`id`) ON DELETE CASCADE ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

SET FOREIGN_KEY_CHECKS = 1;

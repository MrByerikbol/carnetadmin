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

 Date: 10/06/2020 02:26:11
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
) ENGINE = InnoDB AUTO_INCREMENT = 11 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Compact;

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
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Compact;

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
) ENGINE = InnoDB AUTO_INCREMENT = 77 CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Compact;

-- ----------------------------
-- Records of banqtechcore_user
-- ----------------------------
INSERT INTO `banqtechcore_user` VALUES (1, 'admin', '$2a$04$I9Q2sDc4QGGg5WNTLmsz0.fvGv3OjoZyj81PrSFyGOqMphqfS2qKu', NULL, '2019-08-27 14:41:29', '2019-08-27 14:41:31', 0, NULL, 'admin', 'admin', NULL, NULL, NULL, 'admin', NULL, NULL, 0, 0, NULL, NULL, 0);
INSERT INTO `banqtechcore_user` VALUES (23, 'nurjan@gmail.com', '$2a$10$vnZcJT2Ge3obKSk8T30pt.lMIUwGvVFas.7jQBjO03Y21jWeD6MH.', NULL, '2019-12-24 19:43:48', '2019-12-24 19:31:50', NULL, '88082640', 'Нуржан', 'Өнерхан', NULL, NULL, NULL, 'nurjan@gmail.com', NULL, NULL, 5000, 0, NULL, NULL, 1);
INSERT INTO `banqtechcore_user` VALUES (26, 'berik@gmail.com', '$2a$10$u3gupyGr9TqUQ2l4F67PV.7Sdkb6YJytRGPnXoCr85XDK03LCyDcW', NULL, '2020-05-01 16:31:46', '2020-02-05 01:04:12', NULL, '88082645', 'berik', 'berik', NULL, NULL, NULL, 'berik@gmail.com', NULL, NULL, 0, 0, NULL, NULL, 1);
INSERT INTO `banqtechcore_user` VALUES (28, 'kanat@kanat.com', '$2a$10$ad5ZYWbdDD6qUXaol/ghfeTlB1AZpkbjwaIdWKxDyg5LXGe83WcIa', NULL, '2020-05-15 19:00:32', '2020-03-06 13:15:15', NULL, '87775256365', 'kanat', 'Kanat', NULL, NULL, NULL, 'kanat@kanat.com', NULL, NULL, 0, 0, NULL, NULL, 0);
INSERT INTO `banqtechcore_user` VALUES (29, 'tolik@gmail.com', '$2a$10$yHazduqBVnk.g8uYmVwUMueCaq1EmNqnKIeF4EvfzdObSXcFQ28xu', NULL, '2020-06-05 11:30:58', '2020-03-06 13:17:10', NULL, '99428786', 'tolik', 'tolik', NULL, NULL, NULL, 'tolik@gmail.com', NULL, NULL, 0, 0, NULL, NULL, 0);
INSERT INTO `banqtechcore_user` VALUES (30, 'dauren@gmail.com', '$2a$10$Wqb5RStc5d1BeH0VSOStiebo8v8p/z9sMq51IwRm2bujq14fRmWny', NULL, '2020-06-05 11:30:24', '2020-03-06 20:28:16', NULL, '8888888888', 'Dauren zusegch', 'Dauren zusegch', NULL, NULL, NULL, 'dauren@gmail.com', NULL, NULL, 0, 0, NULL, NULL, 0);
INSERT INTO `banqtechcore_user` VALUES (58, 'sailau@gmail.com', '$2a$10$mzOgyi9gqHSxLFBhv4FQROSq23JFfPfg0MKRHp/SzVRb/tHfuGcwW', NULL, '2020-06-02 16:54:42', '2020-05-12 09:32:37', NULL, '8 708 618 3969', 'сайлау', 'сайлау', NULL, NULL, NULL, 'sailau@gmail.com', NULL, NULL, 0, 0, NULL, NULL, 0);
INSERT INTO `banqtechcore_user` VALUES (59, 'eldar052995@gmail.com', '$2a$10$en7nfYhTBLCsSvLpv14XAOSId8zGN6vLR9RkU8PMcYwa44astt6uq', NULL, '2020-06-05 11:30:39', '2020-05-12 09:42:05', NULL, '8 747 123 1995', 'Елдар', 'Мурат улы', NULL, NULL, NULL, 'eldar052995@gmail.com', NULL, NULL, 0, 0, NULL, NULL, 0);
INSERT INTO `banqtechcore_user` VALUES (76, 'daulet1@gmail.com', '$2a$10$SKJIdYsrCazVrouRBsEyMuKCWUyljrgmWvyJSeNbhsCBsAmsZFF6O', NULL, '2020-06-02 21:39:07', '2020-06-02 21:39:07', NULL, '9 888 555 6633', 'daulet1', 'daulet1', NULL, NULL, NULL, 'daulet1@gmail.com', NULL, NULL, 0, 0, NULL, NULL, 1);

-- ----------------------------
-- Table structure for banqtechcore_userrolerel
-- ----------------------------
DROP TABLE IF EXISTS `banqtechcore_userrolerel`;
CREATE TABLE `banqtechcore_userrolerel`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `role_id` bigint(20) NULL DEFAULT NULL,
  `user_id` bigint(20) NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 147 CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Compact;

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
INSERT INTO `banqtechcore_userrolerel` VALUES (72, 10, 27);
INSERT INTO `banqtechcore_userrolerel` VALUES (76, 6, 31);
INSERT INTO `banqtechcore_userrolerel` VALUES (83, 7, 32);
INSERT INTO `banqtechcore_userrolerel` VALUES (86, 10, 26);
INSERT INTO `banqtechcore_userrolerel` VALUES (88, 10, 33);
INSERT INTO `banqtechcore_userrolerel` VALUES (89, 10, 34);
INSERT INTO `banqtechcore_userrolerel` VALUES (90, 10, 35);
INSERT INTO `banqtechcore_userrolerel` VALUES (91, 10, 36);
INSERT INTO `banqtechcore_userrolerel` VALUES (92, 10, 37);
INSERT INTO `banqtechcore_userrolerel` VALUES (93, 10, 38);
INSERT INTO `banqtechcore_userrolerel` VALUES (94, 10, 39);
INSERT INTO `banqtechcore_userrolerel` VALUES (95, 10, 40);
INSERT INTO `banqtechcore_userrolerel` VALUES (96, 10, 41);
INSERT INTO `banqtechcore_userrolerel` VALUES (97, 10, 42);
INSERT INTO `banqtechcore_userrolerel` VALUES (99, 8, 43);
INSERT INTO `banqtechcore_userrolerel` VALUES (100, 8, 44);
INSERT INTO `banqtechcore_userrolerel` VALUES (101, 10, 45);
INSERT INTO `banqtechcore_userrolerel` VALUES (102, 10, 46);
INSERT INTO `banqtechcore_userrolerel` VALUES (103, 10, 47);
INSERT INTO `banqtechcore_userrolerel` VALUES (104, 10, 48);
INSERT INTO `banqtechcore_userrolerel` VALUES (105, 10, 49);
INSERT INTO `banqtechcore_userrolerel` VALUES (107, 10, 50);
INSERT INTO `banqtechcore_userrolerel` VALUES (108, 10, 51);
INSERT INTO `banqtechcore_userrolerel` VALUES (109, 10, 52);
INSERT INTO `banqtechcore_userrolerel` VALUES (110, 10, 53);
INSERT INTO `banqtechcore_userrolerel` VALUES (111, 10, 54);
INSERT INTO `banqtechcore_userrolerel` VALUES (112, 10, 55);
INSERT INTO `banqtechcore_userrolerel` VALUES (115, 10, 56);
INSERT INTO `banqtechcore_userrolerel` VALUES (117, 8, 57);
INSERT INTO `banqtechcore_userrolerel` VALUES (120, 10, 60);
INSERT INTO `banqtechcore_userrolerel` VALUES (121, 10, 61);
INSERT INTO `banqtechcore_userrolerel` VALUES (122, 10, 62);
INSERT INTO `banqtechcore_userrolerel` VALUES (124, 10, 63);
INSERT INTO `banqtechcore_userrolerel` VALUES (125, 10, 64);
INSERT INTO `banqtechcore_userrolerel` VALUES (126, 10, 65);
INSERT INTO `banqtechcore_userrolerel` VALUES (127, 10, 66);
INSERT INTO `banqtechcore_userrolerel` VALUES (128, 10, 67);
INSERT INTO `banqtechcore_userrolerel` VALUES (130, 10, 68);
INSERT INTO `banqtechcore_userrolerel` VALUES (131, 10, 69);
INSERT INTO `banqtechcore_userrolerel` VALUES (133, 10, 71);
INSERT INTO `banqtechcore_userrolerel` VALUES (134, 10, 72);
INSERT INTO `banqtechcore_userrolerel` VALUES (135, 10, 70);
INSERT INTO `banqtechcore_userrolerel` VALUES (137, 8, 28);
INSERT INTO `banqtechcore_userrolerel` VALUES (138, 7, 73);
INSERT INTO `banqtechcore_userrolerel` VALUES (139, 7, 74);
INSERT INTO `banqtechcore_userrolerel` VALUES (141, 7, 75);
INSERT INTO `banqtechcore_userrolerel` VALUES (142, 7, 58);
INSERT INTO `banqtechcore_userrolerel` VALUES (143, 10, 76);
INSERT INTO `banqtechcore_userrolerel` VALUES (144, 7, 30);
INSERT INTO `banqtechcore_userrolerel` VALUES (145, 7, 59);
INSERT INTO `banqtechcore_userrolerel` VALUES (146, 7, 29);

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
) ENGINE = InnoDB AUTO_INCREMENT = 548 CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of bay_anywork_confirm
-- ----------------------------
INSERT INTO `bay_anywork_confirm` VALUES (526, 1, NULL, NULL, 98, '2020-06-10 01:23:51', '2020-06-10 01:23:51', 0, 0, 0, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `bay_anywork_confirm` VALUES (527, 1, NULL, NULL, 99, '2020-06-10 01:23:51', '2020-06-10 01:23:51', 0, 0, 0, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `bay_anywork_confirm` VALUES (528, 1, NULL, NULL, 100, '2020-06-10 01:24:38', '2020-06-10 01:24:38', 0, 0, 0, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `bay_anywork_confirm` VALUES (529, 1, NULL, NULL, 99, '2020-06-10 01:24:38', '2020-06-10 01:24:38', 0, 0, 0, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `bay_anywork_confirm` VALUES (530, 1, NULL, NULL, 98, '2020-06-10 01:24:38', '2020-06-10 01:24:38', 0, 0, 0, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `bay_anywork_confirm` VALUES (531, 1, 672, NULL, NULL, '2020-06-10 01:26:49', '2020-06-10 01:26:49', 0, 0, 0, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `bay_anywork_confirm` VALUES (532, 1, 672, NULL, NULL, '2020-06-10 01:27:13', '2020-06-10 01:27:13', 0, 0, 0, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `bay_anywork_confirm` VALUES (533, 2, NULL, NULL, 102, '2020-06-10 01:27:40', '2020-06-10 01:27:40', 0, 0, 0, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `bay_anywork_confirm` VALUES (534, 2, NULL, NULL, 101, '2020-06-10 01:27:40', '2020-06-10 01:27:40', 0, 0, 0, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `bay_anywork_confirm` VALUES (535, 2, NULL, NULL, 103, '2020-06-10 01:28:20', '2020-06-10 01:28:20', 0, 0, 0, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `bay_anywork_confirm` VALUES (536, 2, NULL, NULL, 102, '2020-06-10 01:28:20', '2020-06-10 01:28:20', 0, 0, 0, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `bay_anywork_confirm` VALUES (537, 2, NULL, NULL, 101, '2020-06-10 01:28:20', '2020-06-10 01:28:20', 0, 0, 0, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `bay_anywork_confirm` VALUES (538, 1, NULL, NULL, 103, '2020-06-10 01:28:59', '2020-06-10 01:28:59', 0, 0, 0, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `bay_anywork_confirm` VALUES (539, 1, NULL, NULL, 102, '2020-06-10 01:28:59', '2020-06-10 01:28:59', 0, 0, 0, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `bay_anywork_confirm` VALUES (540, 1, NULL, NULL, 101, '2020-06-10 01:28:59', '2020-06-10 01:28:59', 0, 0, 0, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `bay_anywork_confirm` VALUES (541, 1, NULL, NULL, 102, '2020-06-10 01:29:22', '2020-06-10 01:29:22', 0, 0, 0, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `bay_anywork_confirm` VALUES (542, 1, NULL, NULL, 103, '2020-06-10 01:29:22', '2020-06-10 01:29:22', 0, 0, 0, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `bay_anywork_confirm` VALUES (543, 1, NULL, NULL, 101, '2020-06-10 01:29:22', '2020-06-10 01:29:22', 0, 0, 0, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `bay_anywork_confirm` VALUES (544, 1, NULL, NULL, 103, '2020-06-10 01:34:51', '2020-06-10 01:34:51', 0, 0, 0, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `bay_anywork_confirm` VALUES (545, 1, NULL, NULL, 102, '2020-06-10 01:34:51', '2020-06-10 01:34:51', 0, 0, 0, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `bay_anywork_confirm` VALUES (546, 3, NULL, NULL, 102, '2020-06-10 01:35:06', '2020-06-10 01:35:06', 0, 0, 0, NULL, NULL, NULL, NULL, NULL);
INSERT INTO `bay_anywork_confirm` VALUES (547, 3, NULL, NULL, 103, '2020-06-10 01:35:06', '2020-06-10 01:35:06', 0, 0, 0, NULL, NULL, NULL, NULL, NULL);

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
) ENGINE = InnoDB AUTO_INCREMENT = 502 CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of bay_anywork_period
-- ----------------------------
INSERT INTO `bay_anywork_period` VALUES (472, '2020-06-10 01:23:51', '2020-06-10 01:23:51', 526, 30);
INSERT INTO `bay_anywork_period` VALUES (473, '2020-06-10 01:23:51', '2020-06-10 01:23:51', 527, 59);
INSERT INTO `bay_anywork_period` VALUES (474, '2020-06-10 01:24:38', '2020-06-10 01:24:38', 528, 59);
INSERT INTO `bay_anywork_period` VALUES (475, '2020-06-10 01:24:38', '2020-06-10 01:24:38', 528, 30);
INSERT INTO `bay_anywork_period` VALUES (476, '2020-06-10 01:24:38', '2020-06-10 01:24:38', 529, 59);
INSERT INTO `bay_anywork_period` VALUES (477, '2020-06-10 01:24:38', '2020-06-10 01:24:38', 529, 29);
INSERT INTO `bay_anywork_period` VALUES (478, '2020-06-10 01:24:38', '2020-06-10 01:24:38', 530, 30);
INSERT INTO `bay_anywork_period` VALUES (479, '2020-06-10 01:27:40', '2020-06-10 01:27:40', 533, 59);
INSERT INTO `bay_anywork_period` VALUES (480, '2020-06-10 01:27:40', '2020-06-10 01:27:40', 534, 30);
INSERT INTO `bay_anywork_period` VALUES (481, '2020-06-10 01:28:20', '2020-06-10 01:28:20', 535, 59);
INSERT INTO `bay_anywork_period` VALUES (482, '2020-06-10 01:28:20', '2020-06-10 01:28:20', 535, 30);
INSERT INTO `bay_anywork_period` VALUES (483, '2020-06-10 01:28:20', '2020-06-10 01:28:20', 536, 59);
INSERT INTO `bay_anywork_period` VALUES (484, '2020-06-10 01:28:20', '2020-06-10 01:28:20', 536, 29);
INSERT INTO `bay_anywork_period` VALUES (485, '2020-06-10 01:28:20', '2020-06-10 01:28:20', 537, 30);
INSERT INTO `bay_anywork_period` VALUES (486, '2020-06-10 01:28:59', '2020-06-10 01:28:59', 538, 59);
INSERT INTO `bay_anywork_period` VALUES (487, '2020-06-10 01:28:59', '2020-06-10 01:28:59', 538, 30);
INSERT INTO `bay_anywork_period` VALUES (488, '2020-06-10 01:28:59', '2020-06-10 01:28:59', 539, 59);
INSERT INTO `bay_anywork_period` VALUES (489, '2020-06-10 01:28:59', '2020-06-10 01:28:59', 539, 29);
INSERT INTO `bay_anywork_period` VALUES (490, '2020-06-10 01:29:22', '2020-06-10 01:29:22', 541, 59);
INSERT INTO `bay_anywork_period` VALUES (491, '2020-06-10 01:29:22', '2020-06-10 01:29:22', 541, 29);
INSERT INTO `bay_anywork_period` VALUES (492, '2020-06-10 01:29:22', '2020-06-10 01:29:22', 542, 59);
INSERT INTO `bay_anywork_period` VALUES (493, '2020-06-10 01:29:22', '2020-06-10 01:29:22', 542, 30);
INSERT INTO `bay_anywork_period` VALUES (494, '2020-06-10 01:34:51', '2020-06-10 01:34:51', 544, 59);
INSERT INTO `bay_anywork_period` VALUES (495, '2020-06-10 01:34:51', '2020-06-10 01:34:51', 544, 30);
INSERT INTO `bay_anywork_period` VALUES (496, '2020-06-10 01:34:51', '2020-06-10 01:34:51', 545, 59);
INSERT INTO `bay_anywork_period` VALUES (497, '2020-06-10 01:34:51', '2020-06-10 01:34:51', 545, 29);
INSERT INTO `bay_anywork_period` VALUES (498, '2020-06-10 01:35:06', '2020-06-10 01:35:06', 546, 59);
INSERT INTO `bay_anywork_period` VALUES (499, '2020-06-10 01:35:06', '2020-06-10 01:35:06', 546, 29);
INSERT INTO `bay_anywork_period` VALUES (500, '2020-06-10 01:35:06', '2020-06-10 01:35:06', 547, 59);
INSERT INTO `bay_anywork_period` VALUES (501, '2020-06-10 01:35:06', '2020-06-10 01:35:06', 547, 30);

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
) ENGINE = InnoDB AUTO_INCREMENT = 5 CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of bay_const_salary
-- ----------------------------
INSERT INTO `bay_const_salary` VALUES (1, 400, 3);
INSERT INTO `bay_const_salary` VALUES (3, 0, 9);
INSERT INTO `bay_const_salary` VALUES (4, 100, 4);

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
) ENGINE = InnoDB AUTO_INCREMENT = 65 CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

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
) ENGINE = InnoDB AUTO_INCREMENT = 257 CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of bay_delproduct_rel_detail
-- ----------------------------
INSERT INTO `bay_delproduct_rel_detail` VALUES (177, NULL, 1800, 4, 0, 0, '2020-05-02 18:09:51', '2020-05-03 17:21:12', NULL, 0, 10, 38, 2, 1520, 1, 39, 0, 4);
INSERT INTO `bay_delproduct_rel_detail` VALUES (178, NULL, 1800, 50, 0, 0, '2020-05-02 18:09:51', '2020-05-03 17:21:09', NULL, 0, 7, 38, 2, 13000, 1, 39, 0, 50);
INSERT INTO `bay_delproduct_rel_detail` VALUES (192, NULL, 339, 100, 40, 4000, '2020-05-04 00:07:08', '2020-05-04 00:07:54', NULL, 1, 4, 39, 2, 8000, 1, 40, 0, 100);
INSERT INTO `bay_delproduct_rel_detail` VALUES (193, NULL, 274, 500, 40, 20000, '2020-05-04 00:09:08', '2020-05-04 00:09:52', NULL, 1, 4, 39, 2, 40000, 1, 41, 0, 500);
INSERT INTO `bay_delproduct_rel_detail` VALUES (205, NULL, 758, 1, 40, 40, '2020-05-11 15:18:33', '2020-05-11 15:19:46', NULL, 1, 4, 40, 2, 80, 1, 43, 0, 1);
INSERT INTO `bay_delproduct_rel_detail` VALUES (215, NULL, 1127, 1, 40, 40, '2020-05-12 10:04:40', '2020-05-12 10:33:38', NULL, 1, 4, 40, 2, 80, 1, 44, 0, 1);
INSERT INTO `bay_delproduct_rel_detail` VALUES (216, NULL, 196, 1, 120, 120, '2020-05-12 10:04:40', '2020-05-12 10:33:48', NULL, 1, 3, 40, 2, 180, 1, 44, 0, 1);
INSERT INTO `bay_delproduct_rel_detail` VALUES (217, NULL, 1816, 1, 40, 40, '2020-05-12 10:04:40', '2020-05-12 10:26:29', NULL, 0, 7, 40, 2, 260, 1, 44, 0, 1);
INSERT INTO `bay_delproduct_rel_detail` VALUES (218, NULL, 292, 1, 120, 120, '2020-05-12 10:04:40', '2020-05-12 10:26:52', NULL, 0, 9, 40, 2, 380, 1, 44, 0, 1);
INSERT INTO `bay_delproduct_rel_detail` VALUES (219, NULL, 258, 1, 40, 40, '2020-05-12 10:36:33', '2020-05-12 10:37:08', NULL, 1, 4, 40, 2, 80, 1, 45, 0, 1);
INSERT INTO `bay_delproduct_rel_detail` VALUES (220, NULL, 692, 1, 40, 40, '2020-05-12 10:37:33', '2020-05-12 10:38:08', NULL, 0, 7, 40, 2, 260, 1, 46, 0, 1);
INSERT INTO `bay_delproduct_rel_detail` VALUES (221, NULL, 274, 1, 40, 40, '2020-05-12 10:38:22', '2020-05-12 10:38:36', NULL, 1, 4, 40, 2, 80, 1, 47, 0, 1);
INSERT INTO `bay_delproduct_rel_detail` VALUES (250, NULL, 162, 4, 40, 160, '2020-05-14 14:53:25', '2020-05-15 19:01:38', NULL, 1, 4, 40, 2, 360, 1, 48, 0, 4);
INSERT INTO `bay_delproduct_rel_detail` VALUES (251, NULL, 660, 4, 40, 160, '2020-05-14 14:53:25', '2020-05-15 19:01:46', NULL, 1, 4, 40, 2, 360, 1, 48, 0, 4);
INSERT INTO `bay_delproduct_rel_detail` VALUES (252, NULL, 182, 1, 40, 40, '2020-05-16 07:58:47', '2020-05-16 07:59:35', NULL, 1, 5, 40, 2, 180, 1, 49, 0, 1);
INSERT INTO `bay_delproduct_rel_detail` VALUES (253, NULL, 279, 2, 40, 80, '2020-05-16 08:22:25', '2020-05-16 08:25:19', NULL, 1, 3, 40, 2, 360, 1, 50, 0, 2);
INSERT INTO `bay_delproduct_rel_detail` VALUES (254, NULL, 170, 5, 40, 200, '2020-05-16 09:15:11', '2020-05-16 09:15:59', NULL, 1, 4, 38, 2, 450, 1, 51, 0, 5);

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
) ENGINE = InnoDB AUTO_INCREMENT = 121 CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of bay_delproduct_rel_work
-- ----------------------------
INSERT INTO `bay_delproduct_rel_work` VALUES (119, 638, 1, 2, 200, 100, 2, 2);
INSERT INTO `bay_delproduct_rel_work` VALUES (120, 639, 3, 10, 4000, 400, 10, 2);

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
  CONSTRAINT `bay_list_user_rel_ibfk_2` FOREIGN KEY (`user_id`) REFERENCES `banqtechcore_user` (`id`) ON DELETE CASCADE ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 675 CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of bay_list_user_rel
-- ----------------------------
INSERT INTO `bay_list_user_rel` VALUES (672, '2020-06-10 01:26:44', '2020-06-10 01:27:13', 59, 638, 0, 1, 1, NULL, NULL, 2);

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
) ENGINE = InnoDB AUTO_INCREMENT = 789 CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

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
) ENGINE = InnoDB AUTO_INCREMENT = 9 CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of bay_list_work_price
-- ----------------------------
INSERT INTO `bay_list_work_price` VALUES (1, 'Угол Распил', 3, 100, 50);
INSERT INTO `bay_list_work_price` VALUES (2, 'фрезер 16мм ', 3, 500, 250);
INSERT INTO `bay_list_work_price` VALUES (3, 'Рамка Распил', 3, 400, 200);
INSERT INTO `bay_list_work_price` VALUES (4, 'Акрил Рамка ', 11, 100, 50);
INSERT INTO `bay_list_work_price` VALUES (7, 'Угол Распил', 11, 100, 50);
INSERT INTO `bay_list_work_price` VALUES (8, 'фрезер 16мм', 11, 500, 250);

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
) ENGINE = InnoDB AUTO_INCREMENT = 16 CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of bay_product_category
-- ----------------------------
INSERT INTO `bay_product_category` VALUES (3, '2019-12-09 18:05:39', '2019-12-09 18:07:21', 'Лдсп', NULL, NULL);
INSERT INTO `bay_product_category` VALUES (4, '2019-12-09 18:06:02', '2019-12-09 18:07:49', 'Хдф', NULL, NULL);
INSERT INTO `bay_product_category` VALUES (5, '2019-12-09 18:06:09', '2019-12-09 18:08:34', 'Столешинца', NULL, NULL);
INSERT INTO `bay_product_category` VALUES (6, '2019-12-09 18:06:19', '2019-12-09 18:08:02', 'Двп', NULL, NULL);
INSERT INTO `bay_product_category` VALUES (9, '2019-12-16 22:30:00', '2020-02-05 01:20:28', 'PVH', 1, 0);
INSERT INTO `bay_product_category` VALUES (11, '2020-01-27 20:48:14', '2020-05-02 21:04:02', 'Акрил', 1, 0);
INSERT INTO `bay_product_category` VALUES (13, '2020-02-25 11:16:24', '2020-02-25 11:16:24', 'КУСОК', 1, 0);
INSERT INTO `bay_product_category` VALUES (14, '2020-05-02 18:36:53', '2020-05-02 18:36:53', 'ДСП', 1, 0);
INSERT INTO `bay_product_category` VALUES (15, '2020-05-04 19:44:02', '2020-05-04 19:44:02', 'Сабой ЛДСП', 1, 0);

-- ----------------------------
-- Table structure for bay_product_color
-- ----------------------------
DROP TABLE IF EXISTS `bay_product_color`;
CREATE TABLE `bay_product_color`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `color_name` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 174 CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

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
INSERT INTO `bay_product_color` VALUES (36, 'Крем молет');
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
INSERT INTO `bay_product_color` VALUES (56, 'Белый Дуб (текстурный)');
INSERT INTO `bay_product_color` VALUES (57, 'Черный молет');
INSERT INTO `bay_product_color` VALUES (58, 'Дуб Каньон Монумент темный');
INSERT INTO `bay_product_color` VALUES (59, 'Дуб Каньон Монумент светлый');
INSERT INTO `bay_product_color` VALUES (60, 'Неон Черный глянец');
INSERT INTO `bay_product_color` VALUES (61, 'Пепель (Серий)');
INSERT INTO `bay_product_color` VALUES (62, 'Ясень Рибейра Темный');
INSERT INTO `bay_product_color` VALUES (63, 'Синий');
INSERT INTO `bay_product_color` VALUES (64, 'Катхульт');
INSERT INTO `bay_product_color` VALUES (65, 'Арабика');
INSERT INTO `bay_product_color` VALUES (66, 'Цемент светлый');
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
INSERT INTO `bay_product_color` VALUES (96, 'Кейптаун');
INSERT INTO `bay_product_color` VALUES (97, 'Манго');
INSERT INTO `bay_product_color` VALUES (98, 'Венге светлый');
INSERT INTO `bay_product_color` VALUES (139, 'Белый');
INSERT INTO `bay_product_color` VALUES (140, 'Черновой');
INSERT INTO `bay_product_color` VALUES (141, 'ДСП');
INSERT INTO `bay_product_color` VALUES (142, 'ДСП (Проклодка)');
INSERT INTO `bay_product_color` VALUES (143, 'Дуб Делано');
INSERT INTO `bay_product_color` VALUES (144, 'Бермуда');
INSERT INTO `bay_product_color` VALUES (145, 'Сосна Исландия');
INSERT INTO `bay_product_color` VALUES (146, 'Имбирь');
INSERT INTO `bay_product_color` VALUES (148, 'Неон Белый глянец');
INSERT INTO `bay_product_color` VALUES (149, 'Мрамор Оникс');
INSERT INTO `bay_product_color` VALUES (150, 'Мрамор Бьянко (Каррара)');
INSERT INTO `bay_product_color` VALUES (151, 'Радика Фигурата 106');
INSERT INTO `bay_product_color` VALUES (152, 'Радика Фигурата 108');
INSERT INTO `bay_product_color` VALUES (153, 'Дуб Атланта');
INSERT INTO `bay_product_color` VALUES (154, 'Дуб Марсала');
INSERT INTO `bay_product_color` VALUES (155, 'Береза Алтайская');
INSERT INTO `bay_product_color` VALUES (157, 'Сабой келген');
INSERT INTO `bay_product_color` VALUES (159, 'КУСОК');
INSERT INTO `bay_product_color` VALUES (160, 'А-ПВХ-ЖУМЫС');
INSERT INTO `bay_product_color` VALUES (161, 'А-ЛДСП-ЖУМЫС');
INSERT INTO `bay_product_color` VALUES (162, 'Акрил- Байбесик');
INSERT INTO `bay_product_color` VALUES (163, 'Акрил- Корейский');
INSERT INTO `bay_product_color` VALUES (164, 'А-Скрудка');
INSERT INTO `bay_product_color` VALUES (165, 'Красный глянец');
INSERT INTO `bay_product_color` VALUES (166, 'Ясень Бронхольм светлый');
INSERT INTO `bay_product_color` VALUES (167, ' hamag buduun darga');
INSERT INTO `bay_product_color` VALUES (168, 'Слэйт');
INSERT INTO `bay_product_color` VALUES (169, 'shine ongo');
INSERT INTO `bay_product_color` VALUES (170, 'Бук Светлый');
INSERT INTO `bay_product_color` VALUES (171, 'Рибера темный');
INSERT INTO `bay_product_color` VALUES (172, 'Вулканический серый');
INSERT INTO `bay_product_color` VALUES (173, 'Каньон ледяной');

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
) ENGINE = InnoDB AUTO_INCREMENT = 35 CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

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
INSERT INTO `bay_product_measure` VALUES (23, '2410x1210', 3);
INSERT INTO `bay_product_measure` VALUES (24, '2750 x 1700', 6);
INSERT INTO `bay_product_measure` VALUES (25, '2500 x 2070', 4);
INSERT INTO `bay_product_measure` VALUES (28, '2500x1830', 3);
INSERT INTO `bay_product_measure` VALUES (29, 'X', 13);
INSERT INTO `bay_product_measure` VALUES (30, '2750x1850', 14);
INSERT INTO `bay_product_measure` VALUES (31, '2410x1210', 11);
INSERT INTO `bay_product_measure` VALUES (32, 'Х', 9);
INSERT INTO `bay_product_measure` VALUES (34, '2750x1850', 15);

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
  CONSTRAINT `bay_pvh_kusok_ibfk_1` FOREIGN KEY (`user_id`) REFERENCES `banqtechcore_user` (`id`) ON DELETE SET NULL ON UPDATE RESTRICT,
  CONSTRAINT `bay_pvh_kusok_ibfk_2` FOREIGN KEY (`user_id`) REFERENCES `banqtechcore_user` (`id`) ON DELETE CASCADE ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 52 CHARACTER SET = utf8 COLLATE = utf8_unicode_ci COMMENT = '0 - shine \r\n1- hiigdej baigaa \r\n2 - hiigdej duussan ' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of bay_pvh_kusok
-- ----------------------------
INSERT INTO `bay_pvh_kusok` VALUES (27, '2020-03-25 13:29:12', '2020-03-25 13:29:59', 23, 640, '2020000027', 2);
INSERT INTO `bay_pvh_kusok` VALUES (39, '2020-05-02 18:09:51', '2020-05-03 17:21:12', NULL, 14520, '2020000039', 2);
INSERT INTO `bay_pvh_kusok` VALUES (40, '2020-05-04 00:07:08', '2020-05-04 00:07:54', NULL, 12000, '2020000040', 2);
INSERT INTO `bay_pvh_kusok` VALUES (41, '2020-05-04 00:09:08', '2020-05-04 00:09:52', NULL, 60000, '2020000041', 2);
INSERT INTO `bay_pvh_kusok` VALUES (43, '2020-05-11 15:18:33', '2020-05-11 15:19:46', NULL, 120, '2020000043', 2);
INSERT INTO `bay_pvh_kusok` VALUES (44, '2020-05-12 10:04:40', '2020-05-12 10:33:48', 23, 1220, '2020000044', 2);
INSERT INTO `bay_pvh_kusok` VALUES (45, '2020-05-12 10:36:33', '2020-05-12 10:37:08', 26, 120, '2020000045', 2);
INSERT INTO `bay_pvh_kusok` VALUES (46, '2020-05-12 10:37:33', '2020-05-12 10:38:08', NULL, 300, '2020000046', 2);
INSERT INTO `bay_pvh_kusok` VALUES (47, '2020-05-12 10:38:22', '2020-05-12 10:38:36', NULL, 120, '2020000047', 2);
INSERT INTO `bay_pvh_kusok` VALUES (48, '2020-05-14 14:53:25', '2020-05-15 19:01:46', NULL, 1040, '2020000048', 2);
INSERT INTO `bay_pvh_kusok` VALUES (49, '2020-05-16 07:58:47', '2020-05-16 07:59:35', NULL, 220, '2020000049', 2);
INSERT INTO `bay_pvh_kusok` VALUES (50, '2020-05-16 08:22:25', '2020-05-16 08:25:19', NULL, 440, '2020000050', 2);
INSERT INTO `bay_pvh_kusok` VALUES (51, '2020-05-16 09:15:11', '2020-05-16 09:15:59', NULL, 650, '2020000051', 2);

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
) ENGINE = InnoDB AUTO_INCREMENT = 145 CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of bay_pvh_user_rel
-- ----------------------------
INSERT INTO `bay_pvh_user_rel` VALUES (85, '2020-05-03 17:20:01', '2020-05-03 17:21:12', 177, 28, 1, 0, 4, 1, NULL, NULL);
INSERT INTO `bay_pvh_user_rel` VALUES (86, '2020-05-03 17:20:04', '2020-05-03 17:21:09', 178, 28, 1, 0, 50, 1, NULL, NULL);
INSERT INTO `bay_pvh_user_rel` VALUES (136, '2020-05-15 19:01:33', '2020-05-15 19:01:38', 250, 28, 1, 0, 4, 1, NULL, NULL);
INSERT INTO `bay_pvh_user_rel` VALUES (137, '2020-05-15 19:01:34', '2020-05-15 19:01:46', 251, 28, 1, 0, 4, 1, NULL, NULL);
INSERT INTO `bay_pvh_user_rel` VALUES (140, '2020-05-16 07:59:29', '2020-05-16 07:59:35', 252, 28, 1, 0, 1, 1, NULL, NULL);
INSERT INTO `bay_pvh_user_rel` VALUES (141, '2020-05-16 08:24:53', '2020-05-16 08:25:19', 253, 28, 1, 0, 2, 1, NULL, NULL);
INSERT INTO `bay_pvh_user_rel` VALUES (144, '2020-05-16 09:15:55', '2020-05-16 09:15:59', 254, 28, 1, 0, 5, 1, NULL, NULL);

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
) ENGINE = InnoDB AUTO_INCREMENT = 47 CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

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
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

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
) ENGINE = InnoDB AUTO_INCREMENT = 105 CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of bay_user_salary_calculation
-- ----------------------------
INSERT INTO `bay_user_salary_calculation` VALUES (102, 28, '2020-05-16 08:00:29', '2020-05-16 08:00:29', NULL, 0, 200, 200, 0, 0, 200, '2020-05-15 00:00:00', '2020-05-15 00:00:00', 0, 0, NULL, NULL, NULL, NULL, 200);
INSERT INTO `bay_user_salary_calculation` VALUES (103, 28, '2020-05-16 08:20:53', '2020-05-16 08:20:53', NULL, 0, 0, 1, 0, 0, 1, '2020-05-16 00:00:00', '2020-05-16 00:00:00', 0, 0, NULL, NULL, NULL, NULL, 0);
INSERT INTO `bay_user_salary_calculation` VALUES (104, 28, '2020-05-16 08:25:54', '2020-05-16 08:25:54', NULL, 0, 100, 100, 0, 0, 100, '2020-05-16 00:00:00', '2020-05-16 00:00:00', 0, 0, NULL, NULL, NULL, NULL, 100);
INSERT INTO `bay_user_salary_calculation` VALUES (105, 28, '2020-05-16 09:17:06', '2020-05-16 09:17:23', NULL, 0, 2575, 2575, 0, 0, 2575, '2020-05-16 00:00:00', '2020-05-16 00:00:00', 0, 0, NULL, NULL, NULL, NULL, 2575);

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
) ENGINE = InnoDB AUTO_INCREMENT = 661 CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of bay_warehouse_product_out_rel
-- ----------------------------
INSERT INTO `bay_warehouse_product_out_rel` VALUES (614, '2020-06-02 21:40:32', '2020-06-02 21:40:32', NULL, NULL, 44, 96, 1, 9700, 'ordering', '0', '2020-06-02 21:40:32');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (615, '2020-06-02 21:44:46', '2020-06-02 21:44:46', NULL, NULL, 44, 96, 5, 9700, 'ordering', '0', '2020-06-02 21:44:46');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (616, '2020-06-02 21:46:05', '2020-06-02 21:46:05', NULL, NULL, 44, 96, 4, 9700, 'ordering', '0', '2020-06-02 21:46:05');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (617, '2020-06-02 21:51:53', '2020-06-02 21:51:53', NULL, NULL, 44, 96, 1, 9700, 'ordering', '0', '2020-06-02 21:51:53');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (618, '2020-06-02 21:53:58', '2020-06-02 21:53:58', NULL, NULL, 44, 45, 1, 11500, 'ordering', '0', '2020-06-02 21:53:58');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (619, '2020-06-02 21:54:55', '2020-06-02 21:54:55', NULL, NULL, 44, 45, 5, 11500, 'ordering', '0', '2020-06-02 21:54:55');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (620, '2020-06-02 21:58:01', '2020-06-02 21:58:01', NULL, NULL, 44, 45, 4, 11500, 'ordering', '0', '2020-06-02 21:58:01');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (621, '2020-06-05 11:36:54', '2020-06-05 11:36:54', NULL, NULL, 44, 85, 1, 10200, 'ordering', '0', '2020-06-05 11:36:54');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (622, '2020-06-05 11:53:58', '2020-06-05 11:53:58', NULL, NULL, 44, 85, 2, 10200, 'ordering', '0', '2020-06-05 11:53:58');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (623, '2020-06-05 11:59:26', '2020-06-05 11:59:26', NULL, NULL, 44, 85, 2, 10200, 'ordering', '0', '2020-06-05 11:59:26');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (624, '2020-06-05 12:00:52', '2020-06-05 12:00:52', NULL, NULL, 44, 85, 3, 10200, 'ordering', '0', '2020-06-05 12:00:52');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (625, '2020-06-05 12:02:15', '2020-06-05 12:02:15', NULL, NULL, 44, 85, 2, 10200, 'ordering', '0', '2020-06-05 12:02:15');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (626, '2020-06-05 13:06:22', '2020-06-05 13:06:22', NULL, NULL, 44, 1861, 1, 12000, 'ordering', '0', '2020-06-05 13:06:22');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (627, '2020-06-05 13:12:09', '2020-06-05 13:12:09', NULL, NULL, 44, 1861, 4, 12000, 'ordering', '0', '2020-06-05 13:12:09');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (628, '2020-06-05 13:16:14', '2020-06-05 13:16:14', NULL, NULL, 44, 96, 3, 9700, 'ordering', '0', '2020-06-05 13:16:14');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (629, '2020-06-05 13:19:15', '2020-06-05 13:19:15', NULL, NULL, 44, 96, 5, 9700, 'ordering', '0', '2020-06-05 13:19:15');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (630, '2020-06-05 13:21:01', '2020-06-05 13:21:01', NULL, NULL, 44, 96, 2, 9700, 'ordering', '0', '2020-06-05 13:21:01');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (631, '2020-06-06 14:37:09', '2020-06-06 14:37:09', NULL, NULL, 44, 91, 1, 10500, 'ordering', '0', '2020-06-06 14:37:09');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (632, '2020-06-06 15:47:18', '2020-06-06 15:47:18', NULL, NULL, 44, 70, 2, 10200, 'ordering', '0', '2020-06-06 15:47:18');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (633, '2020-06-06 15:47:27', '2020-06-06 15:47:27', NULL, NULL, 44, 70, 1, 10200, 'ordering', '0', '2020-06-06 15:47:27');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (634, '2020-06-08 13:10:20', '2020-06-08 13:10:20', NULL, NULL, 44, 70, 1, 10200, 'ordering', '0', '2020-06-08 13:10:20');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (635, '2020-06-08 16:01:39', '2020-06-08 16:01:39', NULL, NULL, 44, 103, 1, 10500, 'ordering', '0', '2020-06-08 16:01:39');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (636, '2020-06-08 16:03:50', '2020-06-08 16:03:50', NULL, NULL, 44, 72, 1, 9900, 'ordering', '0', '2020-06-08 16:03:50');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (637, '2020-06-08 16:12:33', '2020-06-08 16:12:33', NULL, NULL, 44, 21, 2, 9700, 'ordering', '0', '2020-06-08 16:12:33');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (638, '2020-06-08 16:15:53', '2020-06-08 16:15:53', NULL, NULL, 44, 21, 1, 9700, 'ordering', '0', '2020-06-08 16:15:53');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (639, '2020-06-08 16:16:30', '2020-06-08 16:16:30', NULL, NULL, 44, 21, 1, 9700, 'ordering', '0', '2020-06-08 16:16:30');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (640, '2020-06-08 16:35:18', '2020-06-08 16:35:18', NULL, NULL, 44, 21, 1, 9700, 'ordering', '0', '2020-06-08 16:35:18');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (641, '2020-06-08 17:05:57', '2020-06-08 17:05:57', NULL, NULL, 44, 21, 1, 9700, 'ordering', '0', '2020-06-08 17:05:57');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (642, '2020-06-08 17:09:59', '2020-06-08 17:09:59', NULL, NULL, 44, 95, 2, 10000, 'ordering', '0', '2020-06-08 17:09:59');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (643, '2020-06-08 17:10:11', '2020-06-08 17:10:11', NULL, NULL, 44, 21, 1, 9700, 'ordering', '0', '2020-06-08 17:10:11');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (644, '2020-06-09 00:44:58', '2020-06-09 00:44:58', NULL, NULL, 44, 21, 3, 9700, 'ordering', '0', '2020-06-09 00:44:58');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (645, '2020-06-09 03:21:58', '2020-06-09 03:21:58', NULL, NULL, 44, 106, 1, 10500, 'ordering', '0', '2020-06-09 03:21:58');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (646, '2020-06-09 12:17:02', '2020-06-09 12:17:02', NULL, NULL, 44, 34, 1, 10500, 'ordering', '0', '2020-06-09 12:17:02');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (647, '2020-06-09 12:39:04', '2020-06-09 12:39:04', NULL, NULL, 44, 95, 1, 10000, 'ordering', '0', '2020-06-09 12:39:04');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (648, '2020-06-09 12:39:41', '2020-06-09 12:39:41', NULL, NULL, 44, 95, 2, 10000, 'ordering', '0', '2020-06-09 12:39:41');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (649, '2020-06-09 12:40:00', '2020-06-09 12:40:00', NULL, NULL, 44, 95, 3, 10000, 'ordering', '0', '2020-06-09 12:40:00');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (650, '2020-06-09 12:40:32', '2020-06-09 12:40:32', NULL, NULL, 44, 95, 3, 10000, 'ordering', '0', '2020-06-09 12:40:32');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (651, '2020-06-09 12:41:15', '2020-06-09 12:41:15', NULL, NULL, 44, 95, 1, 10000, 'ordering', '0', '2020-06-09 12:41:15');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (652, '2020-06-09 12:54:08', '2020-06-09 12:54:08', NULL, NULL, 44, 45, 3, 11500, 'ordering', '0', '2020-06-09 12:54:08');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (653, '2020-06-09 12:55:41', '2020-06-09 12:55:41', NULL, NULL, 44, 45, 7, 11500, 'ordering', '0', '2020-06-09 12:55:41');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (654, '2020-06-09 13:01:33', '2020-06-09 13:01:33', NULL, NULL, 44, 105, 1, 9700, 'ordering', '0', '2020-06-09 13:01:33');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (655, '2020-06-09 13:03:27', '2020-06-09 13:03:27', NULL, NULL, 44, 105, 1, 9700, 'ordering', '0', '2020-06-09 13:03:27');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (656, '2020-06-09 13:04:54', '2020-06-09 13:04:54', NULL, NULL, 44, 105, 1, 9700, 'ordering', '0', '2020-06-09 13:04:54');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (657, '2020-06-09 13:06:13', '2020-06-09 13:06:13', NULL, NULL, 44, 105, 2, 9700, 'ordering', '0', '2020-06-09 13:06:13');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (658, '2020-06-09 18:28:01', '2020-06-09 18:28:01', NULL, NULL, 44, 105, 5, 9700, 'ordering', '0', '2020-06-09 18:28:01');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (659, '2020-06-10 01:26:49', '2020-06-10 01:26:49', NULL, NULL, 44, 54, 1, 10200, 'ordering', '0', '2020-06-10 01:26:49');
INSERT INTO `bay_warehouse_product_out_rel` VALUES (660, '2020-06-10 01:27:13', '2020-06-10 01:27:13', NULL, NULL, 44, 54, 1, 10200, 'ordering', '0', '2020-06-10 01:27:13');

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
) ENGINE = InnoDB AUTO_INCREMENT = 648 CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of bay_warehouse_product_static_rel
-- ----------------------------
INSERT INTO `bay_warehouse_product_static_rel` VALUES (634, '2020-06-02 16:45:18', '2020-06-05 13:21:01', 1, 29, 44, 96, 79, '2020-06-05 13:21:01', 81, 521300, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (635, '2020-06-02 21:53:58', '2020-06-09 12:55:41', 29, 30, 44, 45, -20, '2020-06-09 12:55:41', -13, -230000, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (636, '2020-06-05 11:36:54', '2020-06-05 12:02:14', 59, 59, 44, 85, -10, '2020-06-05 12:02:15', -8, -102000, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (637, '2020-06-05 13:06:23', '2020-06-05 13:12:08', 59, 29, 44, 1861, -5, '2020-06-05 13:12:09', -1, -60000, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (638, '2020-06-06 14:37:09', '2020-06-06 14:37:09', 29, NULL, 44, 91, -1, '2020-06-06 14:37:09', -1, -10500, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (639, '2020-06-06 15:47:18', '2020-06-08 13:10:19', 59, 30, 44, 70, -4, '2020-06-08 13:10:20', -3, -40800, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (640, '2020-06-08 16:01:39', '2020-06-08 16:01:39', 30, NULL, 44, 103, -1, '2020-06-08 16:01:39', -1, -10500, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (641, '2020-06-08 16:03:50', '2020-06-08 16:03:50', 30, NULL, 44, 72, -1, '2020-06-08 16:03:50', -1, -9900, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (642, '2020-06-08 16:12:33', '2020-06-09 00:44:58', 59, 59, 44, 21, -10, '2020-06-09 00:44:58', -7, -97000, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (643, '2020-06-08 17:09:59', '2020-06-09 12:41:15', 30, 29, 44, 95, -12, '2020-06-09 12:41:15', -11, -120000, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (644, '2020-06-09 03:21:58', '2020-06-09 03:21:58', 59, NULL, 44, 106, -1, '2020-06-09 03:21:58', -1, -10500, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (645, '2020-06-09 12:17:02', '2020-06-09 12:17:02', 59, NULL, 44, 34, -1, '2020-06-09 12:17:02', -1, -10500, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (646, '2020-06-09 13:01:33', '2020-06-09 18:28:00', 59, 30, 44, 105, -10, '2020-06-09 18:28:01', -5, -97000, NULL);
INSERT INTO `bay_warehouse_product_static_rel` VALUES (647, '2020-06-10 01:26:49', '2020-06-10 01:27:13', 59, 59, 44, 54, -2, '2020-06-10 01:27:13', -1, -20400, NULL);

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
) ENGINE = InnoDB AUTO_INCREMENT = 20 CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of bay_work_price
-- ----------------------------
INSERT INTO `bay_work_price` VALUES (3, 180, 1, '1 x 36', 50);
INSERT INTO `bay_work_price` VALUES (4, 90, 1, '1 x 19', 25);
INSERT INTO `bay_work_price` VALUES (5, 180, 1, '1 x 42', 50);
INSERT INTO `bay_work_price` VALUES (6, 90, 1, '1 x 22', 50);
INSERT INTO `bay_work_price` VALUES (7, 260, 0, '1 x 19', 50);
INSERT INTO `bay_work_price` VALUES (8, 260, 0, '1 x 22', 50);
INSERT INTO `bay_work_price` VALUES (9, 380, 0, '1 x 36', 50);
INSERT INTO `bay_work_price` VALUES (10, 380, 0, '1 x 42', 50);
INSERT INTO `bay_work_price` VALUES (11, 500, 0, 'фрезер 16мм ', 50);
INSERT INTO `bay_work_price` VALUES (12, 1000, 0, 'фрезер 32мм ', 50);
INSERT INTO `bay_work_price` VALUES (13, 500, 0, 'Столешница Овальная', 50);
INSERT INTO `bay_work_price` VALUES (14, 300, 1, 'Столешница', 50);
INSERT INTO `bay_work_price` VALUES (16, 80, 0, 'Сабой келген', 50);
INSERT INTO `bay_work_price` VALUES (17, 200, 0, 'сабой фрезер- 1 x 19', 50);
INSERT INTO `bay_work_price` VALUES (18, 500, 0, 'сабой фрезер- 1 x 36', 50);
INSERT INTO `bay_work_price` VALUES (19, 0, 1, 'Сабой Алды', 50);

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
) ENGINE = InnoDB AUTO_INCREMENT = 95 CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of bay_work_user_rel
-- ----------------------------
INSERT INTO `bay_work_user_rel` VALUES (98, '2020-06-10 01:23:20', '2020-06-10 01:24:42', 119, 59, 1, 0, 2, 0, NULL, NULL);
INSERT INTO `bay_work_user_rel` VALUES (99, '2020-06-10 01:23:28', '2020-06-10 01:24:38', 119, 30, 0, 0, 2, 1, NULL, NULL);
INSERT INTO `bay_work_user_rel` VALUES (100, '2020-06-10 01:24:07', '2020-06-10 01:24:38', 119, 29, 1, 0, 1, 1, NULL, NULL);
INSERT INTO `bay_work_user_rel` VALUES (101, '2020-06-10 01:27:19', '2020-06-10 01:29:22', 120, 59, 0, 0, 6, 0, NULL, NULL);
INSERT INTO `bay_work_user_rel` VALUES (102, '2020-06-10 01:27:28', '2020-06-10 01:35:06', 120, 30, 1, 0, 10, 1, NULL, NULL);
INSERT INTO `bay_work_user_rel` VALUES (103, '2020-06-10 01:27:54', '2020-06-10 01:55:40', 120, 29, 1, 0, 8, 1, NULL, NULL);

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
) ENGINE = InnoDB AUTO_INCREMENT = 42 CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of bay_work_user_rel_confirm
-- ----------------------------
INSERT INTO `bay_work_user_rel_confirm` VALUES (30, 0, 99, '2020-06-10 01:23:28', NULL, 59);
INSERT INTO `bay_work_user_rel_confirm` VALUES (31, 0, 98, '2020-06-10 01:23:28', '2020-06-10 01:28:46', 30);
INSERT INTO `bay_work_user_rel_confirm` VALUES (32, 0, 100, '2020-06-10 01:24:07', '2020-06-10 01:28:46', 59);
INSERT INTO `bay_work_user_rel_confirm` VALUES (33, 0, 100, '2020-06-10 01:24:07', '2020-06-10 01:28:46', 30);
INSERT INTO `bay_work_user_rel_confirm` VALUES (34, 0, 99, '2020-06-10 01:24:07', NULL, 29);
INSERT INTO `bay_work_user_rel_confirm` VALUES (35, 0, 98, '2020-06-10 01:24:07', NULL, 29);
INSERT INTO `bay_work_user_rel_confirm` VALUES (36, 0, 102, '2020-06-10 01:27:28', '2020-06-10 01:28:46', 59);
INSERT INTO `bay_work_user_rel_confirm` VALUES (37, 0, 101, '2020-06-10 01:27:28', NULL, 30);
INSERT INTO `bay_work_user_rel_confirm` VALUES (38, 0, 103, '2020-06-10 01:27:54', '2020-06-10 01:28:46', 59);
INSERT INTO `bay_work_user_rel_confirm` VALUES (39, 1, 103, '2020-06-10 01:27:54', '2020-06-10 01:34:50', 30);
INSERT INTO `bay_work_user_rel_confirm` VALUES (40, 1, 102, '2020-06-10 01:27:54', '2020-06-10 01:35:06', 29);
INSERT INTO `bay_work_user_rel_confirm` VALUES (41, 0, 101, '2020-06-10 01:27:54', NULL, 29);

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
  CONSTRAINT `del_delivery_ibfk_2` FOREIGN KEY (`reg_user_id`) REFERENCES `banqtechcore_user` (`id`) ON DELETE SET NULL ON UPDATE RESTRICT,
  CONSTRAINT `del_delivery_ibfk_3` FOREIGN KEY (`user_id`) REFERENCES `banqtechcore_user` (`id`) ON DELETE CASCADE ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 540 CHARACTER SET = utf8 COLLATE = utf8_unicode_ci COMMENT = '0 -  shine  zahialaga \r\n1- hiigdej baigaa zahialaga \r\n2-duussan zahialaga ' ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of del_delivery
-- ----------------------------
INSERT INTO `del_delivery` VALUES (538, '2020-06-10 01:22:55', '2020-06-10 01:27:13', NULL, NULL, NULL, 26, NULL, 2, NULL, NULL, NULL, NULL, 0, 0, 20600, 0, 0, '2020000538', 0, 2, 2);
INSERT INTO `del_delivery` VALUES (539, '2020-06-10 01:26:26', '2020-06-10 01:27:40', NULL, NULL, NULL, 23, NULL, 1, NULL, NULL, NULL, NULL, 0, 0, 24400, 0, 0, '2020000539', 0, 0, 0);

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
) ENGINE = InnoDB AUTO_INCREMENT = 1895 CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of del_delivery_product
-- ----------------------------
INSERT INTO `del_delivery_product` VALUES (20, 'Ирис', 8200, 3, 10200, 4, 3);
INSERT INTO `del_delivery_product` VALUES (21, 'Ольха', 7800, 3, 9700, 5, 3);
INSERT INTO `del_delivery_product` VALUES (22, 'Вишня оксфорд', 7800, 3, 9700, 6, 3);
INSERT INTO `del_delivery_product` VALUES (23, 'Дуб Вотан', 8200, 3, 10500, 7, 3);
INSERT INTO `del_delivery_product` VALUES (24, 'Дуб честерфилд темный', 8500, 3, 10500, 8, 3);
INSERT INTO `del_delivery_product` VALUES (25, 'Винтерберг', 8200, 3, 10000, 9, 3);
INSERT INTO `del_delivery_product` VALUES (26, 'Пальмира', 8500, 3, 10500, 10, 3);
INSERT INTO `del_delivery_product` VALUES (27, 'Бодега Белый глянец', 7800, 3, 9900, 11, 3);
INSERT INTO `del_delivery_product` VALUES (28, 'Сосна Средиземноморская ', 9500, 3, 11500, 12, 3);
INSERT INTO `del_delivery_product` VALUES (29, 'Дуб Бунратти', 8500, 3, 10500, 13, 3);
INSERT INTO `del_delivery_product` VALUES (30, 'Шинон', 9000, 3, 11500, 14, 3);
INSERT INTO `del_delivery_product` VALUES (31, 'Трансильвания светлая', 8500, 3, 10500, 15, 3);
INSERT INTO `del_delivery_product` VALUES (32, 'Трансильвания темная', 8500, 3, 10500, 16, 3);
INSERT INTO `del_delivery_product` VALUES (33, 'Индиан Эбони светлый', 8500, 3, 10500, 17, 3);
INSERT INTO `del_delivery_product` VALUES (34, 'Дуб честерфилд светлый', 8500, 3, 10500, 18, 3);
INSERT INTO `del_delivery_product` VALUES (35, 'Орех Итальянский', 7800, 3, 9700, 19, 3);
INSERT INTO `del_delivery_product` VALUES (36, 'Дуб сонома темный', 8000, 3, 10000, 20, 3);
INSERT INTO `del_delivery_product` VALUES (37, 'Дуб сонома светлый', 7800, 3, 9700, 21, 3);
INSERT INTO `del_delivery_product` VALUES (38, 'Орех ноче экко', 7800, 3, 9700, 22, 3);
INSERT INTO `del_delivery_product` VALUES (39, 'Дуб млечный ', 7800, 3, 9700, 23, 3);
INSERT INTO `del_delivery_product` VALUES (40, 'Бодега темный', 8000, 3, 9900, 24, 3);
INSERT INTO `del_delivery_product` VALUES (41, 'Индиан Эбони темный', 8200, 3, 10500, 25, 3);
INSERT INTO `del_delivery_product` VALUES (42, 'Бодега светлый', 8000, 3, 9900, 26, 3);
INSERT INTO `del_delivery_product` VALUES (43, 'Бодега белый', 8000, 3, 9900, 27, 3);
INSERT INTO `del_delivery_product` VALUES (44, 'Желтый', 8200, 3, 10200, 28, 3);
INSERT INTO `del_delivery_product` VALUES (45, 'Антрацит', 8800, 3, 11500, 29, 3);
INSERT INTO `del_delivery_product` VALUES (46, 'Бетон Пайн светлый', 8200, 3, 10500, 30, 3);
INSERT INTO `del_delivery_product` VALUES (47, 'Бетон Пайн темный', 8200, 3, 10500, 31, 3);
INSERT INTO `del_delivery_product` VALUES (48, 'Ясень Анкор темный', 7800, 3, 9900, 32, 3);
INSERT INTO `del_delivery_product` VALUES (49, 'Зеленый', 8800, 3, 11500, 33, 3);
INSERT INTO `del_delivery_product` VALUES (50, 'Ясень Анкор светлый', 7800, 3, 9900, 34, 3);
INSERT INTO `del_delivery_product` VALUES (51, 'Ясень Анкор белый', 7800, 3, 9900, 35, 3);
INSERT INTO `del_delivery_product` VALUES (52, 'Крем ', 7800, 3, 9700, 36, 3);
INSERT INTO `del_delivery_product` VALUES (53, 'Алюминий ', 8600, 3, 10200, 37, 3);
INSERT INTO `del_delivery_product` VALUES (54, 'Лайм ', 8200, 3, 10200, 38, 3);
INSERT INTO `del_delivery_product` VALUES (55, 'Белый глянец', 7250, 3, 9900, 39, 3);
INSERT INTO `del_delivery_product` VALUES (56, 'Венге Цаво', 7800, 3, 9700, 40, 3);
INSERT INTO `del_delivery_product` VALUES (57, 'Ясень Шимо светлый', 7800, 3, 9700, 41, 3);
INSERT INTO `del_delivery_product` VALUES (58, 'Ясень Шимо темный', 7800, 3, 9700, 42, 3);
INSERT INTO `del_delivery_product` VALUES (59, 'Дуб дымчатый', 8400, 3, 10500, 43, 3);
INSERT INTO `del_delivery_product` VALUES (60, 'Сосна Выбеленная ', 8200, 3, 10000, 44, 3);
INSERT INTO `del_delivery_product` VALUES (61, 'Дезира белый', 8000, 3, 10000, 45, 3);
INSERT INTO `del_delivery_product` VALUES (62, 'Ройал светлый', 8700, 3, 10500, 46, 3);
INSERT INTO `del_delivery_product` VALUES (63, 'Черный цветочный', 7800, 3, 9900, 47, 3);
INSERT INTO `del_delivery_product` VALUES (64, 'Белый цветочный', 7800, 3, 9900, 48, 3);
INSERT INTO `del_delivery_product` VALUES (65, 'Дуб Белый (Шпон)', 8500, 3, 10500, 49, 3);
INSERT INTO `del_delivery_product` VALUES (66, 'Ройал темный', 8700, 3, 10500, 50, 3);
INSERT INTO `del_delivery_product` VALUES (67, 'Дезира светлый', 8200, 3, 10000, 51, 3);
INSERT INTO `del_delivery_product` VALUES (68, 'Дезира темный', 8200, 3, 10000, 52, 3);
INSERT INTO `del_delivery_product` VALUES (69, 'Кедр светлый', 8200, 3, 10200, 53, 3);
INSERT INTO `del_delivery_product` VALUES (70, 'Кедр темный', 8200, 3, 10200, 54, 3);
INSERT INTO `del_delivery_product` VALUES (71, 'Кедр Шоколадный', 8200, 3, 10200, 55, 3);
INSERT INTO `del_delivery_product` VALUES (72, 'Дуб белый (текстурный)', 7800, 3, 9900, 56, 3);
INSERT INTO `del_delivery_product` VALUES (73, 'Черный молет', 7800, 3, 9900, 57, 3);
INSERT INTO `del_delivery_product` VALUES (74, 'Дуб Каньон Монумент темный', 8200, 3, 10200, 58, 3);
INSERT INTO `del_delivery_product` VALUES (75, 'Дуб Каньон Монумент светлый', 8200, 3, 10200, 59, 3);
INSERT INTO `del_delivery_product` VALUES (76, 'Неон Черный глянец', 8200, 3, 10500, 60, 3);
INSERT INTO `del_delivery_product` VALUES (77, 'Пепель (Серий)', 7800, 3, 9700, 61, 3);
INSERT INTO `del_delivery_product` VALUES (78, 'Ясень Рибейра Темный', 8000, 3, 10200, 62, 3);
INSERT INTO `del_delivery_product` VALUES (79, 'Синий', 8200, 3, 10200, 63, 3);
INSERT INTO `del_delivery_product` VALUES (80, 'Катхульт', 8000, 3, 10200, 64, 3);
INSERT INTO `del_delivery_product` VALUES (81, 'Арабика', 8400, 3, 10500, 65, 3);
INSERT INTO `del_delivery_product` VALUES (82, 'Неон Белый', 8500, 3, 10500, 66, 3);
INSERT INTO `del_delivery_product` VALUES (83, 'Королевский Синий', 8200, 3, 10500, 67, 3);
INSERT INTO `del_delivery_product` VALUES (84, 'Крем Цветочный', 8000, 3, 9900, 68, 3);
INSERT INTO `del_delivery_product` VALUES (85, 'Титан', 8200, 3, 10200, 69, 3);
INSERT INTO `del_delivery_product` VALUES (86, 'Бирюзовый', 8800, 3, 11500, 70, 3);
INSERT INTO `del_delivery_product` VALUES (87, 'Красный', 8200, 3, 10200, 71, 3);
INSERT INTO `del_delivery_product` VALUES (88, 'Розовый', 8800, 3, 11500, 72, 3);
INSERT INTO `del_delivery_product` VALUES (89, 'Салатовый', 8200, 3, 10200, 73, 3);
INSERT INTO `del_delivery_product` VALUES (90, 'Ледяное дерево', 8400, 3, 10500, 74, 3);
INSERT INTO `del_delivery_product` VALUES (91, 'Дуб Юкон', 8400, 3, 10500, 75, 3);
INSERT INTO `del_delivery_product` VALUES (92, 'Капучино (Азия мебель)', 8800, 3, 11500, 76, 3);
INSERT INTO `del_delivery_product` VALUES (93, 'Выбелленое дерево', 8200, 3, 10500, 77, 3);
INSERT INTO `del_delivery_product` VALUES (94, 'Крем глянец', 8000, 3, 9900, 78, 3);
INSERT INTO `del_delivery_product` VALUES (95, 'Ясмунд', 8000, 3, 10000, 79, 3);
INSERT INTO `del_delivery_product` VALUES (96, 'Белый молет', 7250, 3, 9700, 80, 3);
INSERT INTO `del_delivery_product` VALUES (97, 'Каньон песчаный', 9000, 3, 11500, 81, 3);
INSERT INTO `del_delivery_product` VALUES (98, 'Дуб Солсбери', 9000, 3, 11500, 82, 3);
INSERT INTO `del_delivery_product` VALUES (99, 'ДСП', 4800, NULL, 7000, NULL, NULL);
INSERT INTO `del_delivery_product` VALUES (101, 'Махагон', 7800, 3, 9700, 85, 3);
INSERT INTO `del_delivery_product` VALUES (102, 'Белый гладки', 7800, 3, 9700, 86, 3);
INSERT INTO `del_delivery_product` VALUES (103, 'Орех Балтимор', 8500, 3, 10500, 87, 3);
INSERT INTO `del_delivery_product` VALUES (104, 'Фиолетовый', 8200, 3, 10200, 88, 3);
INSERT INTO `del_delivery_product` VALUES (105, 'Клен Танзай', 7800, 3, 9700, 89, 3);
INSERT INTO `del_delivery_product` VALUES (106, 'Неополис', 8400, 3, 10500, 90, 3);
INSERT INTO `del_delivery_product` VALUES (107, 'Платина', 8200, 3, 10200, 91, 3);
INSERT INTO `del_delivery_product` VALUES (108, 'Розовый Жемчуг', 8700, 3, 11500, 92, 3);
INSERT INTO `del_delivery_product` VALUES (112, 'Кейптаун', 9075, 3, 11500, 96, 3);
INSERT INTO `del_delivery_product` VALUES (113, 'Манго', 8200, 3, 10200, 97, 3);
INSERT INTO `del_delivery_product` VALUES (114, 'Венге светлый', 8150, 3, 10000, 98, 3);
INSERT INTO `del_delivery_product` VALUES (120, '', 100, NULL, 700, NULL, NULL);
INSERT INTO `del_delivery_product` VALUES (121, '', 12500, 11, 14000, 162, 31);
INSERT INTO `del_delivery_product` VALUES (130, '', 1300, 6, 1700, 140, 24);
INSERT INTO `del_delivery_product` VALUES (131, '', 2650, 4, 3500, 139, 25);
INSERT INTO `del_delivery_product` VALUES (132, '', 5400, 3, 7000, 141, 3);
INSERT INTO `del_delivery_product` VALUES (133, '', 4000, 3, 6000, 142, 3);
INSERT INTO `del_delivery_product` VALUES (134, '', 8200, 3, 10500, 143, 3);
INSERT INTO `del_delivery_product` VALUES (135, '', 8500, 3, 10500, 144, 3);
INSERT INTO `del_delivery_product` VALUES (136, '', 9000, 3, 11500, 145, 3);
INSERT INTO `del_delivery_product` VALUES (137, '', 8200, 3, 10200, 146, 3);
INSERT INTO `del_delivery_product` VALUES (138, '', 8500, 3, 10500, NULL, 3);
INSERT INTO `del_delivery_product` VALUES (139, '', 8500, 3, 10500, 148, 3);
INSERT INTO `del_delivery_product` VALUES (140, '', 8500, 3, 10500, 149, 3);
INSERT INTO `del_delivery_product` VALUES (141, '', 8500, 3, 10500, 150, 3);
INSERT INTO `del_delivery_product` VALUES (142, '', 8500, 3, 10500, 151, 3);
INSERT INTO `del_delivery_product` VALUES (143, '', 8500, 3, 10500, 152, 3);
INSERT INTO `del_delivery_product` VALUES (144, '', 7800, 3, 10000, 153, 3);
INSERT INTO `del_delivery_product` VALUES (145, '', 9000, 3, 11500, 154, 3);
INSERT INTO `del_delivery_product` VALUES (146, '', 8500, 3, 10500, 155, 3);
INSERT INTO `del_delivery_product` VALUES (148, '', 0, 3, 1700, 157, 3);
INSERT INTO `del_delivery_product` VALUES (151, '', 8000, 3, 9700, 139, 3);
INSERT INTO `del_delivery_product` VALUES (157, '', 0, 13, 600, 159, 29);
INSERT INTO `del_delivery_product` VALUES (158, '', 25, 9, 40, 37, 15);
INSERT INTO `del_delivery_product` VALUES (159, '', 25, 9, 40, 37, 16);
INSERT INTO `del_delivery_product` VALUES (160, '', 80, 9, 120, 37, 17);
INSERT INTO `del_delivery_product` VALUES (161, '', 80, 9, 120, 37, 18);
INSERT INTO `del_delivery_product` VALUES (162, '', 25, 9, 40, 37, 1);
INSERT INTO `del_delivery_product` VALUES (163, '', 25, 9, 40, 37, 2);
INSERT INTO `del_delivery_product` VALUES (164, '', 80, 9, 120, 37, 5);
INSERT INTO `del_delivery_product` VALUES (165, '', 80, 9, 120, 37, 6);
INSERT INTO `del_delivery_product` VALUES (166, '', 25, 9, 40, 37, 7);
INSERT INTO `del_delivery_product` VALUES (167, '', 25, 9, 40, 37, 8);
INSERT INTO `del_delivery_product` VALUES (168, '', 80, 9, 120, 37, 9);
INSERT INTO `del_delivery_product` VALUES (169, '', 80, 9, 120, 37, 10);
INSERT INTO `del_delivery_product` VALUES (170, '', 25, 9, 40, 37, 11);
INSERT INTO `del_delivery_product` VALUES (171, '', 25, 9, 40, 37, 12);
INSERT INTO `del_delivery_product` VALUES (172, '', 80, 9, 120, 37, 13);
INSERT INTO `del_delivery_product` VALUES (173, '', 80, 9, 120, 37, 14);
INSERT INTO `del_delivery_product` VALUES (174, '', 25, 9, 40, 29, 15);
INSERT INTO `del_delivery_product` VALUES (175, '', 25, 9, 40, 29, 16);
INSERT INTO `del_delivery_product` VALUES (176, '', 80, 9, 120, 29, 17);
INSERT INTO `del_delivery_product` VALUES (177, '', 80, 9, 120, 29, 18);
INSERT INTO `del_delivery_product` VALUES (178, '', 25, 9, 40, 29, 1);
INSERT INTO `del_delivery_product` VALUES (179, '', 25, 9, 40, 29, 2);
INSERT INTO `del_delivery_product` VALUES (180, '', 80, 9, 120, 29, 5);
INSERT INTO `del_delivery_product` VALUES (181, '', 80, 9, 120, 29, 6);
INSERT INTO `del_delivery_product` VALUES (182, '', 25, 9, 40, 29, 7);
INSERT INTO `del_delivery_product` VALUES (183, '', 25, 9, 40, 29, 8);
INSERT INTO `del_delivery_product` VALUES (184, '', 80, 9, 120, 29, 9);
INSERT INTO `del_delivery_product` VALUES (185, '', 80, 9, 120, 29, 10);
INSERT INTO `del_delivery_product` VALUES (186, '', 25, 9, 40, 29, 11);
INSERT INTO `del_delivery_product` VALUES (187, '', 25, 9, 40, 29, 12);
INSERT INTO `del_delivery_product` VALUES (188, '', 80, 9, 120, 29, 13);
INSERT INTO `del_delivery_product` VALUES (189, '', 80, 9, 120, 29, 14);
INSERT INTO `del_delivery_product` VALUES (190, '', 25, 9, 40, 65, 15);
INSERT INTO `del_delivery_product` VALUES (191, '', 25, 9, 40, 65, 16);
INSERT INTO `del_delivery_product` VALUES (192, '', 80, 9, 120, 65, 17);
INSERT INTO `del_delivery_product` VALUES (193, '', 80, 9, 120, 65, 18);
INSERT INTO `del_delivery_product` VALUES (194, '', 25, 9, 40, 65, 1);
INSERT INTO `del_delivery_product` VALUES (195, '', 25, 9, 40, 65, 2);
INSERT INTO `del_delivery_product` VALUES (196, '', 80, 9, 120, 65, 5);
INSERT INTO `del_delivery_product` VALUES (197, '', 80, 9, 120, 65, 6);
INSERT INTO `del_delivery_product` VALUES (198, '', 25, 9, 40, 65, 7);
INSERT INTO `del_delivery_product` VALUES (199, '', 25, 9, 40, 65, 8);
INSERT INTO `del_delivery_product` VALUES (200, '', 80, 9, 120, 65, 9);
INSERT INTO `del_delivery_product` VALUES (201, '', 80, 9, 120, 65, 10);
INSERT INTO `del_delivery_product` VALUES (202, '', 25, 9, 40, 65, 11);
INSERT INTO `del_delivery_product` VALUES (203, '', 25, 9, 40, 65, 12);
INSERT INTO `del_delivery_product` VALUES (204, '', 80, 9, 120, 65, 13);
INSERT INTO `del_delivery_product` VALUES (205, '', 80, 9, 120, 65, 14);
INSERT INTO `del_delivery_product` VALUES (206, '', 25, 9, 40, 139, 15);
INSERT INTO `del_delivery_product` VALUES (207, '', 25, 9, 40, 139, 16);
INSERT INTO `del_delivery_product` VALUES (208, '', 80, 9, 120, 139, 17);
INSERT INTO `del_delivery_product` VALUES (209, '', 80, 9, 120, 139, 18);
INSERT INTO `del_delivery_product` VALUES (210, '', 25, 9, 40, 139, 1);
INSERT INTO `del_delivery_product` VALUES (211, '', 25, 9, 40, 139, 2);
INSERT INTO `del_delivery_product` VALUES (212, '', 80, 9, 120, 139, 5);
INSERT INTO `del_delivery_product` VALUES (213, '', 80, 9, 120, 139, 6);
INSERT INTO `del_delivery_product` VALUES (214, '', 25, 9, 40, 139, 7);
INSERT INTO `del_delivery_product` VALUES (215, '', 25, 9, 40, 139, 8);
INSERT INTO `del_delivery_product` VALUES (216, '', 80, 9, 120, 139, 9);
INSERT INTO `del_delivery_product` VALUES (217, '', 80, 9, 120, 139, 10);
INSERT INTO `del_delivery_product` VALUES (218, '', 25, 9, 40, 139, 11);
INSERT INTO `del_delivery_product` VALUES (219, '', 25, 9, 40, 139, 12);
INSERT INTO `del_delivery_product` VALUES (220, '', 80, 9, 120, 139, 13);
INSERT INTO `del_delivery_product` VALUES (221, '', 80, 9, 120, 139, 14);
INSERT INTO `del_delivery_product` VALUES (222, '', 25, 9, 40, 86, 15);
INSERT INTO `del_delivery_product` VALUES (223, '', 25, 9, 40, 86, 16);
INSERT INTO `del_delivery_product` VALUES (224, '', 80, 9, 120, 86, 17);
INSERT INTO `del_delivery_product` VALUES (225, '', 80, 9, 120, 86, 18);
INSERT INTO `del_delivery_product` VALUES (226, '', 25, 9, 40, 86, 1);
INSERT INTO `del_delivery_product` VALUES (227, '', 25, 9, 40, 86, 2);
INSERT INTO `del_delivery_product` VALUES (228, '', 80, 9, 120, 86, 5);
INSERT INTO `del_delivery_product` VALUES (229, '', 80, 9, 120, 86, 6);
INSERT INTO `del_delivery_product` VALUES (230, '', 25, 9, 40, 86, 7);
INSERT INTO `del_delivery_product` VALUES (231, '', 25, 9, 40, 86, 8);
INSERT INTO `del_delivery_product` VALUES (232, '', 80, 9, 120, 86, 9);
INSERT INTO `del_delivery_product` VALUES (233, '', 80, 9, 120, 86, 10);
INSERT INTO `del_delivery_product` VALUES (234, '', 25, 9, 40, 86, 11);
INSERT INTO `del_delivery_product` VALUES (235, '', 25, 9, 40, 86, 12);
INSERT INTO `del_delivery_product` VALUES (236, '', 80, 9, 120, 86, 13);
INSERT INTO `del_delivery_product` VALUES (237, '', 80, 9, 120, 86, 14);
INSERT INTO `del_delivery_product` VALUES (238, '', 25, 9, 40, 39, 15);
INSERT INTO `del_delivery_product` VALUES (239, '', 25, 9, 40, 39, 16);
INSERT INTO `del_delivery_product` VALUES (240, '', 80, 9, 120, 39, 17);
INSERT INTO `del_delivery_product` VALUES (241, '', 80, 9, 120, 39, 18);
INSERT INTO `del_delivery_product` VALUES (242, '', 25, 9, 40, 39, 1);
INSERT INTO `del_delivery_product` VALUES (243, '', 25, 9, 40, 39, 2);
INSERT INTO `del_delivery_product` VALUES (244, '', 80, 9, 120, 39, 5);
INSERT INTO `del_delivery_product` VALUES (245, '', 80, 9, 120, 39, 6);
INSERT INTO `del_delivery_product` VALUES (246, '', 25, 9, 40, 39, 7);
INSERT INTO `del_delivery_product` VALUES (247, '', 25, 9, 40, 39, 8);
INSERT INTO `del_delivery_product` VALUES (248, '', 80, 9, 120, 39, 9);
INSERT INTO `del_delivery_product` VALUES (249, '', 80, 9, 120, 39, 10);
INSERT INTO `del_delivery_product` VALUES (250, '', 25, 9, 40, 39, 11);
INSERT INTO `del_delivery_product` VALUES (251, '', 25, 9, 40, 39, 12);
INSERT INTO `del_delivery_product` VALUES (252, '', 80, 9, 120, 39, 13);
INSERT INTO `del_delivery_product` VALUES (253, '', 80, 9, 120, 39, 14);
INSERT INTO `del_delivery_product` VALUES (254, '', 25, 9, 40, 48, 15);
INSERT INTO `del_delivery_product` VALUES (255, '', 25, 9, 40, 48, 16);
INSERT INTO `del_delivery_product` VALUES (256, '', 80, 9, 120, 48, 17);
INSERT INTO `del_delivery_product` VALUES (257, '', 80, 9, 120, 48, 18);
INSERT INTO `del_delivery_product` VALUES (258, '', 25, 9, 40, 48, 1);
INSERT INTO `del_delivery_product` VALUES (259, '', 25, 9, 40, 48, 2);
INSERT INTO `del_delivery_product` VALUES (260, '', 80, 9, 120, 48, 5);
INSERT INTO `del_delivery_product` VALUES (261, '', 80, 9, 120, 48, 6);
INSERT INTO `del_delivery_product` VALUES (262, '', 25, 9, 40, 48, 7);
INSERT INTO `del_delivery_product` VALUES (263, '', 25, 9, 40, 48, 8);
INSERT INTO `del_delivery_product` VALUES (264, '', 80, 9, 120, 48, 9);
INSERT INTO `del_delivery_product` VALUES (265, '', 80, 9, 120, 48, 10);
INSERT INTO `del_delivery_product` VALUES (266, '', 25, 9, 40, 48, 11);
INSERT INTO `del_delivery_product` VALUES (267, '', 25, 9, 40, 48, 12);
INSERT INTO `del_delivery_product` VALUES (268, '', 80, 9, 120, 48, 13);
INSERT INTO `del_delivery_product` VALUES (269, '', 80, 9, 120, 48, 14);
INSERT INTO `del_delivery_product` VALUES (270, '', 25, 9, 40, 155, 15);
INSERT INTO `del_delivery_product` VALUES (271, '', 25, 9, 40, 155, 16);
INSERT INTO `del_delivery_product` VALUES (272, '', 80, 9, 120, 155, 17);
INSERT INTO `del_delivery_product` VALUES (273, '', 80, 9, 120, 155, 18);
INSERT INTO `del_delivery_product` VALUES (274, '', 25, 9, 40, 155, 1);
INSERT INTO `del_delivery_product` VALUES (275, '', 25, 9, 40, 155, 2);
INSERT INTO `del_delivery_product` VALUES (276, '', 80, 9, 120, 155, 5);
INSERT INTO `del_delivery_product` VALUES (277, '', 80, 9, 120, 155, 6);
INSERT INTO `del_delivery_product` VALUES (278, '', 25, 9, 40, 155, 7);
INSERT INTO `del_delivery_product` VALUES (279, '', 25, 9, 40, 155, 8);
INSERT INTO `del_delivery_product` VALUES (280, '', 80, 9, 120, 155, 9);
INSERT INTO `del_delivery_product` VALUES (281, '', 80, 9, 120, 155, 10);
INSERT INTO `del_delivery_product` VALUES (282, '', 25, 9, 40, 155, 11);
INSERT INTO `del_delivery_product` VALUES (283, '', 25, 9, 40, 155, 12);
INSERT INTO `del_delivery_product` VALUES (284, '', 80, 9, 120, 155, 13);
INSERT INTO `del_delivery_product` VALUES (285, '', 80, 9, 120, 155, 14);
INSERT INTO `del_delivery_product` VALUES (286, '', 25, 9, 40, 144, 15);
INSERT INTO `del_delivery_product` VALUES (287, '', 25, 9, 40, 144, 16);
INSERT INTO `del_delivery_product` VALUES (288, '', 80, 9, 120, 144, 17);
INSERT INTO `del_delivery_product` VALUES (289, '', 80, 9, 120, 144, 18);
INSERT INTO `del_delivery_product` VALUES (290, '', 25, 9, 40, 144, 1);
INSERT INTO `del_delivery_product` VALUES (291, '', 25, 9, 40, 144, 2);
INSERT INTO `del_delivery_product` VALUES (292, '', 80, 9, 120, 144, 5);
INSERT INTO `del_delivery_product` VALUES (293, '', 80, 9, 120, 144, 6);
INSERT INTO `del_delivery_product` VALUES (294, '', 25, 9, 40, 144, 7);
INSERT INTO `del_delivery_product` VALUES (295, '', 25, 9, 40, 144, 8);
INSERT INTO `del_delivery_product` VALUES (296, '', 80, 9, 120, 144, 9);
INSERT INTO `del_delivery_product` VALUES (297, '', 80, 9, 120, 144, 10);
INSERT INTO `del_delivery_product` VALUES (298, '', 25, 9, 40, 144, 11);
INSERT INTO `del_delivery_product` VALUES (299, '', 25, 9, 40, 144, 12);
INSERT INTO `del_delivery_product` VALUES (300, '', 80, 9, 120, 144, 13);
INSERT INTO `del_delivery_product` VALUES (301, '', 80, 9, 120, 144, 14);
INSERT INTO `del_delivery_product` VALUES (302, '', 25, 9, 40, 30, 15);
INSERT INTO `del_delivery_product` VALUES (303, '', 25, 9, 40, 30, 16);
INSERT INTO `del_delivery_product` VALUES (305, '', 80, 9, 120, 30, 17);
INSERT INTO `del_delivery_product` VALUES (306, '', 80, 9, 120, 30, 18);
INSERT INTO `del_delivery_product` VALUES (307, '', 25, 9, 40, 30, 1);
INSERT INTO `del_delivery_product` VALUES (308, '', 25, 9, 40, 30, 2);
INSERT INTO `del_delivery_product` VALUES (309, '', 80, 9, 120, 30, 5);
INSERT INTO `del_delivery_product` VALUES (310, '', 80, 9, 120, 30, 6);
INSERT INTO `del_delivery_product` VALUES (311, '', 25, 9, 40, 30, 7);
INSERT INTO `del_delivery_product` VALUES (312, '', 25, 9, 40, 30, 8);
INSERT INTO `del_delivery_product` VALUES (313, '', 80, 9, 120, 30, 9);
INSERT INTO `del_delivery_product` VALUES (314, '', 80, 9, 120, 30, 10);
INSERT INTO `del_delivery_product` VALUES (315, '', 25, 9, 40, 30, 11);
INSERT INTO `del_delivery_product` VALUES (316, '', 25, 9, 40, 30, 12);
INSERT INTO `del_delivery_product` VALUES (317, '', 80, 9, 120, 30, 13);
INSERT INTO `del_delivery_product` VALUES (318, '', 80, 9, 120, 30, 14);
INSERT INTO `del_delivery_product` VALUES (319, '', 25, 9, 40, 31, 15);
INSERT INTO `del_delivery_product` VALUES (320, '', 25, 9, 40, 31, 16);
INSERT INTO `del_delivery_product` VALUES (321, '', 80, 9, 120, 31, 17);
INSERT INTO `del_delivery_product` VALUES (322, '', 80, 9, 120, 31, 18);
INSERT INTO `del_delivery_product` VALUES (323, '', 25, 9, 40, 31, 1);
INSERT INTO `del_delivery_product` VALUES (324, '', 25, 9, 40, 31, 2);
INSERT INTO `del_delivery_product` VALUES (325, '', 80, 9, 120, 31, 5);
INSERT INTO `del_delivery_product` VALUES (326, '', 80, 9, 120, 31, 6);
INSERT INTO `del_delivery_product` VALUES (327, '', 25, 9, 40, 31, 7);
INSERT INTO `del_delivery_product` VALUES (328, '', 25, 9, 40, 31, 8);
INSERT INTO `del_delivery_product` VALUES (329, '', 80, 9, 120, 31, 9);
INSERT INTO `del_delivery_product` VALUES (330, '', 80, 9, 120, 31, 10);
INSERT INTO `del_delivery_product` VALUES (331, '', 25, 9, 40, 31, 11);
INSERT INTO `del_delivery_product` VALUES (332, '', 25, 9, 40, 31, 12);
INSERT INTO `del_delivery_product` VALUES (333, '', 80, 9, 120, 31, 13);
INSERT INTO `del_delivery_product` VALUES (334, '', 80, 9, 120, 31, 14);
INSERT INTO `del_delivery_product` VALUES (335, '', 25, 9, 40, 70, 15);
INSERT INTO `del_delivery_product` VALUES (336, '', 25, 9, 40, 70, 16);
INSERT INTO `del_delivery_product` VALUES (337, '', 80, 9, 120, 70, 17);
INSERT INTO `del_delivery_product` VALUES (338, '', 80, 9, 120, 70, 18);
INSERT INTO `del_delivery_product` VALUES (339, '', 25, 9, 40, 70, 1);
INSERT INTO `del_delivery_product` VALUES (340, '', 25, 9, 40, 70, 2);
INSERT INTO `del_delivery_product` VALUES (341, '', 80, 9, 120, 70, 5);
INSERT INTO `del_delivery_product` VALUES (342, '', 80, 9, 120, 70, 6);
INSERT INTO `del_delivery_product` VALUES (343, '', 25, 9, 40, 70, 7);
INSERT INTO `del_delivery_product` VALUES (344, '', 25, 9, 40, 70, 8);
INSERT INTO `del_delivery_product` VALUES (345, '', 80, 9, 120, 70, 9);
INSERT INTO `del_delivery_product` VALUES (346, '', 80, 9, 120, 70, 10);
INSERT INTO `del_delivery_product` VALUES (347, '', 25, 9, 40, 70, 11);
INSERT INTO `del_delivery_product` VALUES (348, '', 25, 9, 40, 70, 12);
INSERT INTO `del_delivery_product` VALUES (349, '', 80, 9, 120, 70, 13);
INSERT INTO `del_delivery_product` VALUES (350, '', 80, 9, 120, 70, 14);
INSERT INTO `del_delivery_product` VALUES (351, '', 25, 9, 40, 27, 15);
INSERT INTO `del_delivery_product` VALUES (352, '', 25, 9, 40, 27, 16);
INSERT INTO `del_delivery_product` VALUES (353, '', 80, 9, 120, 27, 17);
INSERT INTO `del_delivery_product` VALUES (354, '', 80, 9, 120, 27, 18);
INSERT INTO `del_delivery_product` VALUES (355, '', 25, 9, 40, 27, 1);
INSERT INTO `del_delivery_product` VALUES (356, '', 25, 9, 40, 27, 2);
INSERT INTO `del_delivery_product` VALUES (357, '', 80, 9, 120, 27, 5);
INSERT INTO `del_delivery_product` VALUES (358, '', 80, 9, 120, 27, 6);
INSERT INTO `del_delivery_product` VALUES (359, '', 25, 9, 40, 27, 7);
INSERT INTO `del_delivery_product` VALUES (360, '', 25, 9, 40, 27, 8);
INSERT INTO `del_delivery_product` VALUES (361, '', 80, 9, 120, 27, 9);
INSERT INTO `del_delivery_product` VALUES (362, '', 80, 9, 120, 27, 10);
INSERT INTO `del_delivery_product` VALUES (363, '', 25, 9, 40, 27, 11);
INSERT INTO `del_delivery_product` VALUES (364, '', 25, 9, 40, 27, 12);
INSERT INTO `del_delivery_product` VALUES (365, '', 80, 9, 120, 27, 13);
INSERT INTO `del_delivery_product` VALUES (366, '', 80, 9, 120, 27, 14);
INSERT INTO `del_delivery_product` VALUES (367, '', 25, 9, 40, 11, 15);
INSERT INTO `del_delivery_product` VALUES (368, '', 25, 9, 40, 11, 16);
INSERT INTO `del_delivery_product` VALUES (369, '', 80, 9, 120, 11, 17);
INSERT INTO `del_delivery_product` VALUES (370, '', 80, 9, 120, 11, 18);
INSERT INTO `del_delivery_product` VALUES (371, '', 25, 9, 40, 11, 1);
INSERT INTO `del_delivery_product` VALUES (372, '', 25, 9, 40, 11, 2);
INSERT INTO `del_delivery_product` VALUES (373, '', 80, 9, 120, 11, 5);
INSERT INTO `del_delivery_product` VALUES (374, '', 80, 9, 120, 11, 6);
INSERT INTO `del_delivery_product` VALUES (375, '', 25, 9, 40, 11, 7);
INSERT INTO `del_delivery_product` VALUES (376, '', 25, 9, 40, 11, 8);
INSERT INTO `del_delivery_product` VALUES (377, '', 80, 9, 120, 11, 9);
INSERT INTO `del_delivery_product` VALUES (378, '', 80, 9, 120, 11, 10);
INSERT INTO `del_delivery_product` VALUES (379, '', 25, 9, 40, 11, 11);
INSERT INTO `del_delivery_product` VALUES (380, '', 25, 9, 40, 11, 12);
INSERT INTO `del_delivery_product` VALUES (381, '', 80, 9, 120, 11, 13);
INSERT INTO `del_delivery_product` VALUES (382, '', 80, 9, 120, 11, 14);
INSERT INTO `del_delivery_product` VALUES (383, '', 25, 9, 40, 26, 15);
INSERT INTO `del_delivery_product` VALUES (384, '', 25, 9, 40, 26, 16);
INSERT INTO `del_delivery_product` VALUES (385, '', 80, 9, 120, 26, 17);
INSERT INTO `del_delivery_product` VALUES (386, '', 80, 9, 120, 26, 18);
INSERT INTO `del_delivery_product` VALUES (387, '', 25, 9, 40, 26, 1);
INSERT INTO `del_delivery_product` VALUES (388, '', 25, 9, 40, 26, 2);
INSERT INTO `del_delivery_product` VALUES (389, '', 80, 9, 120, 26, 5);
INSERT INTO `del_delivery_product` VALUES (390, '', 80, 9, 120, 26, 6);
INSERT INTO `del_delivery_product` VALUES (391, '', 25, 9, 40, 26, 7);
INSERT INTO `del_delivery_product` VALUES (392, '', 25, 9, 40, 26, 8);
INSERT INTO `del_delivery_product` VALUES (393, '', 80, 9, 120, 26, 9);
INSERT INTO `del_delivery_product` VALUES (394, '', 80, 9, 120, 26, 10);
INSERT INTO `del_delivery_product` VALUES (395, '', 25, 9, 40, 26, 11);
INSERT INTO `del_delivery_product` VALUES (396, '', 25, 9, 40, 26, 12);
INSERT INTO `del_delivery_product` VALUES (397, '', 80, 9, 120, 26, 13);
INSERT INTO `del_delivery_product` VALUES (398, '', 80, 9, 120, 26, 14);
INSERT INTO `del_delivery_product` VALUES (399, '', 25, 9, 40, 24, 15);
INSERT INTO `del_delivery_product` VALUES (400, '', 25, 9, 40, 24, 16);
INSERT INTO `del_delivery_product` VALUES (401, '', 80, 9, 120, 24, 17);
INSERT INTO `del_delivery_product` VALUES (402, '', 80, 9, 120, 24, 18);
INSERT INTO `del_delivery_product` VALUES (403, '', 25, 9, 40, 24, 1);
INSERT INTO `del_delivery_product` VALUES (404, '', 25, 9, 40, 24, 2);
INSERT INTO `del_delivery_product` VALUES (405, '', 80, 9, 120, 24, 5);
INSERT INTO `del_delivery_product` VALUES (406, '', 80, 9, 120, 24, 6);
INSERT INTO `del_delivery_product` VALUES (407, '', 25, 9, 40, 24, 7);
INSERT INTO `del_delivery_product` VALUES (408, '', 25, 9, 40, 24, 8);
INSERT INTO `del_delivery_product` VALUES (409, '', 80, 9, 120, 24, 9);
INSERT INTO `del_delivery_product` VALUES (410, '', 80, 9, 120, 24, 10);
INSERT INTO `del_delivery_product` VALUES (411, '', 25, 9, 40, 24, 11);
INSERT INTO `del_delivery_product` VALUES (412, '', 25, 9, 40, 24, 12);
INSERT INTO `del_delivery_product` VALUES (413, '', 80, 9, 120, 24, 13);
INSERT INTO `del_delivery_product` VALUES (414, '', 80, 9, 120, 24, 14);
INSERT INTO `del_delivery_product` VALUES (415, '', 25, 9, 40, 98, 15);
INSERT INTO `del_delivery_product` VALUES (416, '', 25, 9, 40, 98, 16);
INSERT INTO `del_delivery_product` VALUES (417, '', 80, 9, 120, 98, 17);
INSERT INTO `del_delivery_product` VALUES (418, '', 80, 9, 120, 98, 18);
INSERT INTO `del_delivery_product` VALUES (419, '', 25, 9, 40, 98, 1);
INSERT INTO `del_delivery_product` VALUES (420, '', 25, 9, 40, 98, 2);
INSERT INTO `del_delivery_product` VALUES (421, '', 80, 9, 120, 98, 5);
INSERT INTO `del_delivery_product` VALUES (422, '', 80, 9, 120, 98, 6);
INSERT INTO `del_delivery_product` VALUES (423, '', 25, 9, 40, 98, 7);
INSERT INTO `del_delivery_product` VALUES (424, '', 25, 9, 40, 98, 8);
INSERT INTO `del_delivery_product` VALUES (425, '', 80, 9, 120, 98, 9);
INSERT INTO `del_delivery_product` VALUES (426, '', 80, 9, 120, 98, 10);
INSERT INTO `del_delivery_product` VALUES (427, '', 25, 9, 40, 98, 11);
INSERT INTO `del_delivery_product` VALUES (428, '', 25, 9, 40, 98, 12);
INSERT INTO `del_delivery_product` VALUES (429, '', 80, 9, 120, 98, 13);
INSERT INTO `del_delivery_product` VALUES (430, '', 80, 9, 120, 98, 14);
INSERT INTO `del_delivery_product` VALUES (431, '', 25, 9, 40, 40, 15);
INSERT INTO `del_delivery_product` VALUES (432, '', 25, 9, 40, 40, 16);
INSERT INTO `del_delivery_product` VALUES (433, '', 80, 9, 120, 40, 17);
INSERT INTO `del_delivery_product` VALUES (434, '', 80, 9, 120, 40, 18);
INSERT INTO `del_delivery_product` VALUES (435, '', 25, 9, 40, 40, 1);
INSERT INTO `del_delivery_product` VALUES (436, '', 25, 9, 40, 40, 2);
INSERT INTO `del_delivery_product` VALUES (437, '', 80, 9, 120, 40, 5);
INSERT INTO `del_delivery_product` VALUES (438, '', 80, 9, 120, 40, 6);
INSERT INTO `del_delivery_product` VALUES (439, '', 25, 9, 40, 40, 7);
INSERT INTO `del_delivery_product` VALUES (440, '', 25, 9, 40, 40, 8);
INSERT INTO `del_delivery_product` VALUES (441, '', 80, 9, 120, 40, 9);
INSERT INTO `del_delivery_product` VALUES (442, '', 80, 9, 120, 40, 10);
INSERT INTO `del_delivery_product` VALUES (443, '', 25, 9, 40, 40, 11);
INSERT INTO `del_delivery_product` VALUES (444, '', 25, 9, 40, 40, 12);
INSERT INTO `del_delivery_product` VALUES (445, '', 80, 9, 120, 40, 13);
INSERT INTO `del_delivery_product` VALUES (446, '', 80, 9, 120, 40, 14);
INSERT INTO `del_delivery_product` VALUES (447, '', 25, 9, 40, 9, 15);
INSERT INTO `del_delivery_product` VALUES (448, '', 25, 9, 40, 9, 16);
INSERT INTO `del_delivery_product` VALUES (449, '', 80, 9, 120, 9, 17);
INSERT INTO `del_delivery_product` VALUES (450, '', 80, 9, 120, 9, 18);
INSERT INTO `del_delivery_product` VALUES (451, '', 25, 9, 40, 9, 1);
INSERT INTO `del_delivery_product` VALUES (452, '', 25, 9, 40, 9, 2);
INSERT INTO `del_delivery_product` VALUES (453, '', 80, 9, 120, 9, 5);
INSERT INTO `del_delivery_product` VALUES (454, '', 80, 9, 120, 9, 6);
INSERT INTO `del_delivery_product` VALUES (455, '', 25, 9, 40, 9, 7);
INSERT INTO `del_delivery_product` VALUES (456, '', 25, 9, 40, 9, 8);
INSERT INTO `del_delivery_product` VALUES (457, '', 80, 9, 120, 9, 9);
INSERT INTO `del_delivery_product` VALUES (458, '', 80, 9, 120, 9, 10);
INSERT INTO `del_delivery_product` VALUES (459, '', 25, 9, 40, 9, 11);
INSERT INTO `del_delivery_product` VALUES (460, '', 25, 9, 40, 9, 12);
INSERT INTO `del_delivery_product` VALUES (461, '', 80, 9, 120, 9, 13);
INSERT INTO `del_delivery_product` VALUES (462, '', 80, 9, 120, 9, 14);
INSERT INTO `del_delivery_product` VALUES (463, '', 25, 9, 40, 6, 15);
INSERT INTO `del_delivery_product` VALUES (464, '', 25, 9, 40, 6, 16);
INSERT INTO `del_delivery_product` VALUES (465, '', 80, 9, 120, 6, 17);
INSERT INTO `del_delivery_product` VALUES (466, '', 80, 9, 120, 6, 18);
INSERT INTO `del_delivery_product` VALUES (467, '', 25, 9, 40, 6, 1);
INSERT INTO `del_delivery_product` VALUES (468, '', 25, 9, 40, 6, 2);
INSERT INTO `del_delivery_product` VALUES (469, '', 80, 9, 120, 6, 5);
INSERT INTO `del_delivery_product` VALUES (470, '', 80, 9, 120, 6, 6);
INSERT INTO `del_delivery_product` VALUES (471, '', 25, 9, 40, 6, 7);
INSERT INTO `del_delivery_product` VALUES (472, '', 25, 9, 40, 6, 8);
INSERT INTO `del_delivery_product` VALUES (473, '', 80, 9, 120, 6, 9);
INSERT INTO `del_delivery_product` VALUES (474, '', 80, 9, 120, 6, 10);
INSERT INTO `del_delivery_product` VALUES (475, '', 25, 9, 40, 6, 11);
INSERT INTO `del_delivery_product` VALUES (476, '', 25, 9, 40, 6, 12);
INSERT INTO `del_delivery_product` VALUES (477, '', 80, 9, 120, 6, 13);
INSERT INTO `del_delivery_product` VALUES (478, '', 80, 9, 120, 6, 14);
INSERT INTO `del_delivery_product` VALUES (479, '', 25, 9, 40, 77, 15);
INSERT INTO `del_delivery_product` VALUES (480, '', 25, 9, 40, 77, 16);
INSERT INTO `del_delivery_product` VALUES (481, '', 80, 9, 120, 77, 17);
INSERT INTO `del_delivery_product` VALUES (482, '', 80, 9, 120, 77, 18);
INSERT INTO `del_delivery_product` VALUES (483, '', 25, 9, 40, 77, 1);
INSERT INTO `del_delivery_product` VALUES (484, '', 25, 9, 40, 77, 2);
INSERT INTO `del_delivery_product` VALUES (485, '', 80, 9, 120, 77, 5);
INSERT INTO `del_delivery_product` VALUES (486, '', 80, 9, 120, 77, 6);
INSERT INTO `del_delivery_product` VALUES (487, '', 25, 9, 40, 77, 7);
INSERT INTO `del_delivery_product` VALUES (488, '', 25, 9, 40, 77, 8);
INSERT INTO `del_delivery_product` VALUES (489, '', 80, 9, 120, 77, 9);
INSERT INTO `del_delivery_product` VALUES (490, '', 80, 9, 120, 77, 10);
INSERT INTO `del_delivery_product` VALUES (491, '', 25, 9, 40, 77, 11);
INSERT INTO `del_delivery_product` VALUES (492, '', 25, 9, 40, 77, 12);
INSERT INTO `del_delivery_product` VALUES (493, '', 80, 9, 120, 77, 13);
INSERT INTO `del_delivery_product` VALUES (494, '', 80, 9, 120, 77, 14);
INSERT INTO `del_delivery_product` VALUES (495, '', 25, 9, 40, 45, 15);
INSERT INTO `del_delivery_product` VALUES (496, '', 25, 9, 40, 45, 16);
INSERT INTO `del_delivery_product` VALUES (497, '', 80, 9, 120, 45, 17);
INSERT INTO `del_delivery_product` VALUES (498, '', 80, 9, 120, 45, 18);
INSERT INTO `del_delivery_product` VALUES (499, '', 25, 9, 40, 45, 1);
INSERT INTO `del_delivery_product` VALUES (500, '', 25, 9, 40, 45, 2);
INSERT INTO `del_delivery_product` VALUES (501, '', 80, 9, 120, 45, 5);
INSERT INTO `del_delivery_product` VALUES (502, '', 80, 9, 120, 45, 6);
INSERT INTO `del_delivery_product` VALUES (503, '', 25, 9, 40, 45, 7);
INSERT INTO `del_delivery_product` VALUES (504, '', 25, 9, 40, 45, 8);
INSERT INTO `del_delivery_product` VALUES (505, '', 80, 9, 120, 45, 9);
INSERT INTO `del_delivery_product` VALUES (506, '', 80, 9, 120, 45, 10);
INSERT INTO `del_delivery_product` VALUES (507, '', 25, 9, 40, 45, 11);
INSERT INTO `del_delivery_product` VALUES (508, '', 25, 9, 40, 45, 12);
INSERT INTO `del_delivery_product` VALUES (509, '', 80, 9, 120, 45, 13);
INSERT INTO `del_delivery_product` VALUES (510, '', 80, 9, 120, 45, 14);
INSERT INTO `del_delivery_product` VALUES (511, '', 25, 9, 40, 51, 15);
INSERT INTO `del_delivery_product` VALUES (512, '', 25, 9, 40, 51, 16);
INSERT INTO `del_delivery_product` VALUES (513, '', 80, 9, 120, 51, 17);
INSERT INTO `del_delivery_product` VALUES (514, '', 80, 9, 120, 51, 18);
INSERT INTO `del_delivery_product` VALUES (515, '', 25, 9, 40, 51, 1);
INSERT INTO `del_delivery_product` VALUES (516, '', 25, 9, 40, 51, 2);
INSERT INTO `del_delivery_product` VALUES (517, '', 80, 9, 120, 51, 5);
INSERT INTO `del_delivery_product` VALUES (518, '', 80, 9, 120, 51, 6);
INSERT INTO `del_delivery_product` VALUES (519, '', 25, 9, 40, 51, 7);
INSERT INTO `del_delivery_product` VALUES (520, '', 25, 9, 40, 51, 8);
INSERT INTO `del_delivery_product` VALUES (521, '', 80, 9, 120, 51, 9);
INSERT INTO `del_delivery_product` VALUES (522, '', 80, 9, 120, 51, 10);
INSERT INTO `del_delivery_product` VALUES (523, '', 25, 9, 40, 51, 11);
INSERT INTO `del_delivery_product` VALUES (524, '', 25, 9, 40, 51, 12);
INSERT INTO `del_delivery_product` VALUES (525, '', 80, 9, 120, 51, 13);
INSERT INTO `del_delivery_product` VALUES (526, '', 80, 9, 120, 51, 14);
INSERT INTO `del_delivery_product` VALUES (527, '', 25, 9, 40, 52, 15);
INSERT INTO `del_delivery_product` VALUES (528, '', 25, 9, 40, 52, 16);
INSERT INTO `del_delivery_product` VALUES (529, '', 80, 9, 120, 52, 17);
INSERT INTO `del_delivery_product` VALUES (530, '', 80, 9, 120, 52, 18);
INSERT INTO `del_delivery_product` VALUES (531, '', 25, 9, 40, 52, 1);
INSERT INTO `del_delivery_product` VALUES (532, '', 25, 9, 40, 52, 2);
INSERT INTO `del_delivery_product` VALUES (533, '', 80, 9, 120, 52, 5);
INSERT INTO `del_delivery_product` VALUES (534, '', 80, 9, 120, 52, 6);
INSERT INTO `del_delivery_product` VALUES (535, '', 25, 9, 40, 52, 7);
INSERT INTO `del_delivery_product` VALUES (536, '', 25, 9, 40, 52, 8);
INSERT INTO `del_delivery_product` VALUES (537, '', 80, 9, 120, 52, 9);
INSERT INTO `del_delivery_product` VALUES (538, '', 80, 9, 120, 52, 10);
INSERT INTO `del_delivery_product` VALUES (539, '', 25, 9, 40, 52, 11);
INSERT INTO `del_delivery_product` VALUES (540, '', 25, 9, 40, 52, 12);
INSERT INTO `del_delivery_product` VALUES (541, '', 80, 9, 120, 52, 13);
INSERT INTO `del_delivery_product` VALUES (542, '', 80, 9, 120, 52, 14);
INSERT INTO `del_delivery_product` VALUES (543, '', 25, 9, 40, 153, 15);
INSERT INTO `del_delivery_product` VALUES (544, '', 25, 9, 40, 153, 16);
INSERT INTO `del_delivery_product` VALUES (545, '', 80, 9, 120, 153, 17);
INSERT INTO `del_delivery_product` VALUES (546, '', 80, 9, 120, 153, 18);
INSERT INTO `del_delivery_product` VALUES (547, '', 25, 9, 40, 153, 1);
INSERT INTO `del_delivery_product` VALUES (548, '', 25, 9, 40, 153, 2);
INSERT INTO `del_delivery_product` VALUES (549, '', 80, 9, 120, 153, 5);
INSERT INTO `del_delivery_product` VALUES (550, '', 80, 9, 120, 153, 6);
INSERT INTO `del_delivery_product` VALUES (551, '', 25, 9, 40, 153, 7);
INSERT INTO `del_delivery_product` VALUES (552, '', 25, 9, 40, 153, 8);
INSERT INTO `del_delivery_product` VALUES (553, '', 80, 9, 120, 153, 9);
INSERT INTO `del_delivery_product` VALUES (555, '', 80, 9, 120, 153, 10);
INSERT INTO `del_delivery_product` VALUES (556, '', 25, 9, 40, 153, 11);
INSERT INTO `del_delivery_product` VALUES (557, '', 25, 9, 40, 153, 12);
INSERT INTO `del_delivery_product` VALUES (558, '', 80, 9, 120, 153, 13);
INSERT INTO `del_delivery_product` VALUES (559, '', 80, 9, 120, 153, 14);
INSERT INTO `del_delivery_product` VALUES (560, '', 25, 9, 40, 56, 15);
INSERT INTO `del_delivery_product` VALUES (561, '', 25, 9, 40, 56, 16);
INSERT INTO `del_delivery_product` VALUES (562, '', 80, 9, 120, 56, 17);
INSERT INTO `del_delivery_product` VALUES (563, '', 80, 9, 120, 56, 18);
INSERT INTO `del_delivery_product` VALUES (564, '', 25, 9, 40, 56, 1);
INSERT INTO `del_delivery_product` VALUES (565, '', 25, 9, 40, 56, 2);
INSERT INTO `del_delivery_product` VALUES (566, '', 80, 9, 120, 56, 5);
INSERT INTO `del_delivery_product` VALUES (567, '', 80, 9, 120, 56, 6);
INSERT INTO `del_delivery_product` VALUES (568, '', 25, 9, 40, 56, 7);
INSERT INTO `del_delivery_product` VALUES (569, '', 25, 9, 40, 56, 8);
INSERT INTO `del_delivery_product` VALUES (570, '', 80, 9, 120, 56, 9);
INSERT INTO `del_delivery_product` VALUES (571, '', 80, 9, 120, 56, 10);
INSERT INTO `del_delivery_product` VALUES (572, '', 25, 9, 40, 56, 11);
INSERT INTO `del_delivery_product` VALUES (573, '', 25, 9, 40, 56, 12);
INSERT INTO `del_delivery_product` VALUES (574, '', 80, 9, 120, 56, 13);
INSERT INTO `del_delivery_product` VALUES (575, '', 80, 9, 120, 56, 14);
INSERT INTO `del_delivery_product` VALUES (576, '', 25, 9, 40, 49, 15);
INSERT INTO `del_delivery_product` VALUES (577, '', 25, 9, 40, 49, 16);
INSERT INTO `del_delivery_product` VALUES (578, '', 80, 9, 120, 49, 17);
INSERT INTO `del_delivery_product` VALUES (579, '', 80, 9, 120, 49, 18);
INSERT INTO `del_delivery_product` VALUES (580, '', 25, 9, 40, 49, 1);
INSERT INTO `del_delivery_product` VALUES (581, '', 25, 9, 40, 49, 2);
INSERT INTO `del_delivery_product` VALUES (582, '', 80, 9, 120, 49, 5);
INSERT INTO `del_delivery_product` VALUES (583, '', 80, 9, 120, 49, 6);
INSERT INTO `del_delivery_product` VALUES (584, '', 25, 9, 40, 49, 7);
INSERT INTO `del_delivery_product` VALUES (585, '', 25, 9, 40, 49, 8);
INSERT INTO `del_delivery_product` VALUES (586, '', 80, 9, 120, 49, 9);
INSERT INTO `del_delivery_product` VALUES (587, '', 80, 9, 120, 49, 10);
INSERT INTO `del_delivery_product` VALUES (588, '', 25, 9, 40, 49, 11);
INSERT INTO `del_delivery_product` VALUES (589, '', 25, 9, 40, 49, 12);
INSERT INTO `del_delivery_product` VALUES (590, '', 25, 9, 40, 49, 13);
INSERT INTO `del_delivery_product` VALUES (591, '', 80, 9, 120, 49, 14);
INSERT INTO `del_delivery_product` VALUES (592, '', 25, 9, 40, 13, 15);
INSERT INTO `del_delivery_product` VALUES (593, '', 25, 9, 40, 13, 16);
INSERT INTO `del_delivery_product` VALUES (594, '', 80, 9, 120, 13, 17);
INSERT INTO `del_delivery_product` VALUES (595, '', 80, 9, 120, 13, 18);
INSERT INTO `del_delivery_product` VALUES (596, '', 25, 9, 40, 13, 1);
INSERT INTO `del_delivery_product` VALUES (597, '', 25, 9, 40, 13, 2);
INSERT INTO `del_delivery_product` VALUES (598, '', 80, 9, 120, 13, 5);
INSERT INTO `del_delivery_product` VALUES (599, '', 80, 9, 120, 13, 6);
INSERT INTO `del_delivery_product` VALUES (600, '', 25, 9, 40, 13, 7);
INSERT INTO `del_delivery_product` VALUES (601, '', 25, 9, 40, 13, 8);
INSERT INTO `del_delivery_product` VALUES (602, '', 80, 9, 120, 13, 9);
INSERT INTO `del_delivery_product` VALUES (603, '', 80, 9, 120, 13, 10);
INSERT INTO `del_delivery_product` VALUES (604, '', 25, 9, 40, 13, 11);
INSERT INTO `del_delivery_product` VALUES (605, '', 25, 9, 40, 13, 12);
INSERT INTO `del_delivery_product` VALUES (606, '', 80, 9, 120, 13, 13);
INSERT INTO `del_delivery_product` VALUES (607, '', 80, 9, 120, 13, 14);
INSERT INTO `del_delivery_product` VALUES (608, '', 25, 9, 40, 7, 15);
INSERT INTO `del_delivery_product` VALUES (609, '', 25, 9, 40, 7, 16);
INSERT INTO `del_delivery_product` VALUES (610, '', 80, 9, 120, 7, 17);
INSERT INTO `del_delivery_product` VALUES (611, '', 80, 9, 120, 7, 18);
INSERT INTO `del_delivery_product` VALUES (612, '', 25, 9, 40, 7, 1);
INSERT INTO `del_delivery_product` VALUES (613, '', 25, 9, 40, 7, 2);
INSERT INTO `del_delivery_product` VALUES (614, '', 80, 9, 120, 7, 5);
INSERT INTO `del_delivery_product` VALUES (615, '', 80, 9, 120, 7, 6);
INSERT INTO `del_delivery_product` VALUES (616, '', 25, 9, 40, 7, 7);
INSERT INTO `del_delivery_product` VALUES (617, '', 25, 9, 40, 7, 8);
INSERT INTO `del_delivery_product` VALUES (618, '', 80, 9, 120, 7, 9);
INSERT INTO `del_delivery_product` VALUES (619, '', 80, 9, 120, 7, 10);
INSERT INTO `del_delivery_product` VALUES (620, '', 25, 9, 40, 7, 11);
INSERT INTO `del_delivery_product` VALUES (621, '', 25, 9, 40, 7, 12);
INSERT INTO `del_delivery_product` VALUES (622, '', 80, 9, 120, 7, 13);
INSERT INTO `del_delivery_product` VALUES (623, '', 80, 9, 120, 7, 14);
INSERT INTO `del_delivery_product` VALUES (624, '', 25, 9, 40, 143, 15);
INSERT INTO `del_delivery_product` VALUES (625, '', 25, 9, 40, 143, 16);
INSERT INTO `del_delivery_product` VALUES (626, '', 80, 9, 120, 143, 17);
INSERT INTO `del_delivery_product` VALUES (627, '', 80, 9, 120, 143, 18);
INSERT INTO `del_delivery_product` VALUES (628, '', 25, 9, 40, 143, 1);
INSERT INTO `del_delivery_product` VALUES (629, '', 25, 9, 40, 143, 2);
INSERT INTO `del_delivery_product` VALUES (630, '', 80, 9, 120, 143, 5);
INSERT INTO `del_delivery_product` VALUES (631, '', 80, 9, 120, 143, 6);
INSERT INTO `del_delivery_product` VALUES (632, '', 25, 9, 40, 143, 7);
INSERT INTO `del_delivery_product` VALUES (633, '', 25, 9, 40, 143, 8);
INSERT INTO `del_delivery_product` VALUES (634, '', 80, 9, 120, 143, 9);
INSERT INTO `del_delivery_product` VALUES (635, '', 80, 9, 120, 143, 10);
INSERT INTO `del_delivery_product` VALUES (636, '', 25, 9, 40, 143, 11);
INSERT INTO `del_delivery_product` VALUES (637, '', 25, 9, 40, 143, 12);
INSERT INTO `del_delivery_product` VALUES (638, '', 80, 9, 120, 143, 13);
INSERT INTO `del_delivery_product` VALUES (639, '', 80, 9, 120, 143, 14);
INSERT INTO `del_delivery_product` VALUES (640, '', 25, 9, 40, 43, 15);
INSERT INTO `del_delivery_product` VALUES (641, '', 25, 9, 40, 43, 16);
INSERT INTO `del_delivery_product` VALUES (642, '', 80, 9, 120, 43, 17);
INSERT INTO `del_delivery_product` VALUES (643, '', 80, 9, 120, 43, 18);
INSERT INTO `del_delivery_product` VALUES (644, '', 25, 9, 40, 43, 1);
INSERT INTO `del_delivery_product` VALUES (645, '', 25, 9, 40, 43, 2);
INSERT INTO `del_delivery_product` VALUES (646, '', 80, 9, 120, 43, 5);
INSERT INTO `del_delivery_product` VALUES (647, '', 80, 9, 120, 43, 6);
INSERT INTO `del_delivery_product` VALUES (648, '', 25, 9, 40, 43, 7);
INSERT INTO `del_delivery_product` VALUES (649, '', 25, 9, 40, 43, 8);
INSERT INTO `del_delivery_product` VALUES (650, '', 80, 9, 120, 43, 9);
INSERT INTO `del_delivery_product` VALUES (651, '', 80, 9, 120, 43, 10);
INSERT INTO `del_delivery_product` VALUES (652, '', 25, 9, 40, 43, 11);
INSERT INTO `del_delivery_product` VALUES (653, '', 25, 9, 40, 43, 12);
INSERT INTO `del_delivery_product` VALUES (654, '', 80, 9, 120, 43, 13);
INSERT INTO `del_delivery_product` VALUES (655, '', 80, 9, 120, 43, 14);
INSERT INTO `del_delivery_product` VALUES (656, '', 25, 9, 40, 59, 15);
INSERT INTO `del_delivery_product` VALUES (657, '', 25, 9, 40, 59, 16);
INSERT INTO `del_delivery_product` VALUES (658, '', 80, 9, 120, 59, 17);
INSERT INTO `del_delivery_product` VALUES (659, '', 80, 9, 120, 59, 18);
INSERT INTO `del_delivery_product` VALUES (660, '', 25, 9, 40, 59, 1);
INSERT INTO `del_delivery_product` VALUES (661, '', 25, 9, 40, 59, 2);
INSERT INTO `del_delivery_product` VALUES (662, '', 80, 9, 120, 59, 5);
INSERT INTO `del_delivery_product` VALUES (663, '', 80, 9, 120, 59, 6);
INSERT INTO `del_delivery_product` VALUES (664, '', 25, 9, 40, 59, 7);
INSERT INTO `del_delivery_product` VALUES (665, '', 25, 9, 40, 59, 8);
INSERT INTO `del_delivery_product` VALUES (666, '', 80, 9, 120, 59, 9);
INSERT INTO `del_delivery_product` VALUES (667, '', 80, 9, 120, 59, 10);
INSERT INTO `del_delivery_product` VALUES (668, '', 25, 9, 40, 59, 11);
INSERT INTO `del_delivery_product` VALUES (669, '', 25, 9, 40, 59, 12);
INSERT INTO `del_delivery_product` VALUES (670, '', 80, 9, 120, 59, 13);
INSERT INTO `del_delivery_product` VALUES (671, '', 80, 9, 120, 59, 14);
INSERT INTO `del_delivery_product` VALUES (672, '', 25, 9, 40, 58, 15);
INSERT INTO `del_delivery_product` VALUES (673, '', 25, 9, 40, 58, 16);
INSERT INTO `del_delivery_product` VALUES (674, '', 80, 9, 120, 58, 17);
INSERT INTO `del_delivery_product` VALUES (675, '', 80, 9, 120, 58, 18);
INSERT INTO `del_delivery_product` VALUES (676, '', 25, 9, 40, 58, 1);
INSERT INTO `del_delivery_product` VALUES (677, '', 25, 9, 40, 58, 2);
INSERT INTO `del_delivery_product` VALUES (678, '', 80, 9, 120, 58, 5);
INSERT INTO `del_delivery_product` VALUES (679, '', 80, 9, 120, 58, 6);
INSERT INTO `del_delivery_product` VALUES (680, '', 25, 9, 40, 58, 7);
INSERT INTO `del_delivery_product` VALUES (681, '', 25, 9, 40, 58, 8);
INSERT INTO `del_delivery_product` VALUES (682, '', 80, 9, 120, 58, 9);
INSERT INTO `del_delivery_product` VALUES (683, '', 80, 9, 120, 58, 10);
INSERT INTO `del_delivery_product` VALUES (684, '', 25, 9, 40, 58, 11);
INSERT INTO `del_delivery_product` VALUES (685, '', 25, 9, 40, 58, 12);
INSERT INTO `del_delivery_product` VALUES (686, '', 80, 9, 120, 58, 13);
INSERT INTO `del_delivery_product` VALUES (687, '', 80, 9, 120, 58, 14);
INSERT INTO `del_delivery_product` VALUES (688, '', 25, 9, 40, 154, 15);
INSERT INTO `del_delivery_product` VALUES (689, '', 25, 9, 40, 154, 16);
INSERT INTO `del_delivery_product` VALUES (690, '', 80, 9, 120, 154, 17);
INSERT INTO `del_delivery_product` VALUES (691, '', 80, 9, 120, 154, 18);
INSERT INTO `del_delivery_product` VALUES (692, '', 25, 9, 40, 154, 1);
INSERT INTO `del_delivery_product` VALUES (694, '', 25, 9, 40, 154, 2);
INSERT INTO `del_delivery_product` VALUES (695, '', 80, 9, 120, 154, 5);
INSERT INTO `del_delivery_product` VALUES (696, '', 80, 9, 120, 154, 6);
INSERT INTO `del_delivery_product` VALUES (697, '', 25, 9, 40, 154, 7);
INSERT INTO `del_delivery_product` VALUES (698, '', 25, 9, 40, 154, 8);
INSERT INTO `del_delivery_product` VALUES (699, '', 80, 9, 120, 154, 9);
INSERT INTO `del_delivery_product` VALUES (700, '', 80, 9, 120, 154, 10);
INSERT INTO `del_delivery_product` VALUES (701, '', 25, 9, 40, 154, 11);
INSERT INTO `del_delivery_product` VALUES (702, '', 25, 9, 40, 154, 12);
INSERT INTO `del_delivery_product` VALUES (703, '', 80, 9, 120, 154, 13);
INSERT INTO `del_delivery_product` VALUES (704, '', 80, 9, 120, 154, 14);
INSERT INTO `del_delivery_product` VALUES (705, '', 25, 9, 40, 23, 15);
INSERT INTO `del_delivery_product` VALUES (706, '', 25, 9, 40, 23, 16);
INSERT INTO `del_delivery_product` VALUES (707, '', 80, 9, 120, 23, 17);
INSERT INTO `del_delivery_product` VALUES (708, '', 80, 9, 120, 23, 18);
INSERT INTO `del_delivery_product` VALUES (709, '', 25, 9, 40, 23, 1);
INSERT INTO `del_delivery_product` VALUES (710, '', 25, 9, 40, 23, 2);
INSERT INTO `del_delivery_product` VALUES (711, '', 80, 9, 120, 23, 5);
INSERT INTO `del_delivery_product` VALUES (712, '', 80, 9, 120, 23, 6);
INSERT INTO `del_delivery_product` VALUES (713, '', 25, 9, 40, 23, 7);
INSERT INTO `del_delivery_product` VALUES (714, '', 25, 9, 40, 23, 8);
INSERT INTO `del_delivery_product` VALUES (715, '', 80, 9, 120, 23, 9);
INSERT INTO `del_delivery_product` VALUES (716, '', 80, 9, 120, 23, 10);
INSERT INTO `del_delivery_product` VALUES (717, '', 25, 9, 40, 23, 11);
INSERT INTO `del_delivery_product` VALUES (718, '', 25, 9, 40, 23, 12);
INSERT INTO `del_delivery_product` VALUES (719, '', 80, 9, 120, 23, 13);
INSERT INTO `del_delivery_product` VALUES (720, '', 80, 9, 120, 23, 14);
INSERT INTO `del_delivery_product` VALUES (721, '', 25, 9, 40, 82, 15);
INSERT INTO `del_delivery_product` VALUES (722, '', 25, 9, 40, 82, 16);
INSERT INTO `del_delivery_product` VALUES (723, '', 80, 9, 120, 82, 17);
INSERT INTO `del_delivery_product` VALUES (724, '', 80, 9, 120, 82, 18);
INSERT INTO `del_delivery_product` VALUES (725, '', 25, 9, 40, 82, 1);
INSERT INTO `del_delivery_product` VALUES (726, '', 25, 9, 40, 82, 2);
INSERT INTO `del_delivery_product` VALUES (727, '', 80, 9, 120, 82, 5);
INSERT INTO `del_delivery_product` VALUES (728, '', 80, 9, 120, 82, 6);
INSERT INTO `del_delivery_product` VALUES (729, '', 25, 9, 40, 82, 7);
INSERT INTO `del_delivery_product` VALUES (730, '', 25, 9, 40, 82, 8);
INSERT INTO `del_delivery_product` VALUES (731, '', 80, 9, 120, 82, 9);
INSERT INTO `del_delivery_product` VALUES (732, '', 80, 9, 120, 82, 10);
INSERT INTO `del_delivery_product` VALUES (733, '', 25, 9, 40, 82, 11);
INSERT INTO `del_delivery_product` VALUES (734, '', 25, 9, 40, 82, 12);
INSERT INTO `del_delivery_product` VALUES (735, '', 80, 9, 120, 82, 13);
INSERT INTO `del_delivery_product` VALUES (736, '', 80, 9, 120, 82, 14);
INSERT INTO `del_delivery_product` VALUES (737, '', 25, 9, 40, 21, 15);
INSERT INTO `del_delivery_product` VALUES (738, '', 25, 9, 40, 21, 16);
INSERT INTO `del_delivery_product` VALUES (739, '', 80, 9, 120, 21, 17);
INSERT INTO `del_delivery_product` VALUES (740, '', 80, 9, 120, 21, 18);
INSERT INTO `del_delivery_product` VALUES (741, '', 25, 9, 40, 21, 1);
INSERT INTO `del_delivery_product` VALUES (742, '', 25, 9, 40, 21, 2);
INSERT INTO `del_delivery_product` VALUES (743, '', 80, 9, 120, 21, 5);
INSERT INTO `del_delivery_product` VALUES (744, '', 80, 9, 120, 21, 6);
INSERT INTO `del_delivery_product` VALUES (745, '', 25, 9, 40, 21, 7);
INSERT INTO `del_delivery_product` VALUES (746, '', 25, 9, 40, 21, 8);
INSERT INTO `del_delivery_product` VALUES (747, '', 80, 9, 120, 21, 9);
INSERT INTO `del_delivery_product` VALUES (748, '', 80, 9, 120, 21, 10);
INSERT INTO `del_delivery_product` VALUES (749, '', 25, 9, 40, 21, 11);
INSERT INTO `del_delivery_product` VALUES (751, '', 25, 9, 40, 21, 12);
INSERT INTO `del_delivery_product` VALUES (752, '', 80, 9, 120, 21, 13);
INSERT INTO `del_delivery_product` VALUES (753, '', 80, 9, 120, 21, 14);
INSERT INTO `del_delivery_product` VALUES (754, '', 25, 9, 40, 20, 15);
INSERT INTO `del_delivery_product` VALUES (755, '', 25, 9, 40, 20, 16);
INSERT INTO `del_delivery_product` VALUES (756, '', 80, 9, 120, 20, 17);
INSERT INTO `del_delivery_product` VALUES (757, '', 80, 9, 120, 20, 18);
INSERT INTO `del_delivery_product` VALUES (758, '', 25, 9, 40, 20, 1);
INSERT INTO `del_delivery_product` VALUES (759, '', 25, 9, 40, 20, 2);
INSERT INTO `del_delivery_product` VALUES (760, '', 80, 9, 120, 20, 5);
INSERT INTO `del_delivery_product` VALUES (761, '', 80, 9, 120, 20, 6);
INSERT INTO `del_delivery_product` VALUES (762, '', 25, 9, 40, 20, 7);
INSERT INTO `del_delivery_product` VALUES (763, '', 25, 9, 40, 20, 8);
INSERT INTO `del_delivery_product` VALUES (764, '', 80, 9, 120, 20, 9);
INSERT INTO `del_delivery_product` VALUES (765, '', 80, 9, 120, 20, 10);
INSERT INTO `del_delivery_product` VALUES (766, '', 25, 9, 40, 20, 11);
INSERT INTO `del_delivery_product` VALUES (767, '', 25, 9, 40, 20, 12);
INSERT INTO `del_delivery_product` VALUES (768, '', 80, 9, 120, 20, 13);
INSERT INTO `del_delivery_product` VALUES (769, '', 80, 9, 120, 20, 14);
INSERT INTO `del_delivery_product` VALUES (770, '', 25, 9, 40, 18, 15);
INSERT INTO `del_delivery_product` VALUES (771, '', 25, 9, 40, 18, 16);
INSERT INTO `del_delivery_product` VALUES (772, '', 80, 9, 120, 18, 17);
INSERT INTO `del_delivery_product` VALUES (773, '', 80, 9, 120, 18, 18);
INSERT INTO `del_delivery_product` VALUES (774, '', 25, 9, 40, 18, 1);
INSERT INTO `del_delivery_product` VALUES (775, '', 25, 9, 40, 18, 2);
INSERT INTO `del_delivery_product` VALUES (776, '', 80, 9, 120, 18, 5);
INSERT INTO `del_delivery_product` VALUES (777, '', 80, 9, 120, 18, 6);
INSERT INTO `del_delivery_product` VALUES (778, '', 25, 9, 40, 18, 7);
INSERT INTO `del_delivery_product` VALUES (779, '', 25, 9, 40, 18, 8);
INSERT INTO `del_delivery_product` VALUES (780, '', 80, 9, 120, 18, 9);
INSERT INTO `del_delivery_product` VALUES (781, '', 80, 9, 120, 18, 10);
INSERT INTO `del_delivery_product` VALUES (782, '', 25, 9, 40, 18, 11);
INSERT INTO `del_delivery_product` VALUES (783, '', 25, 9, 40, 18, 12);
INSERT INTO `del_delivery_product` VALUES (784, '', 80, 9, 120, 18, 13);
INSERT INTO `del_delivery_product` VALUES (785, '', 80, 9, 120, 18, 14);
INSERT INTO `del_delivery_product` VALUES (786, '', 25, 9, 40, 8, 15);
INSERT INTO `del_delivery_product` VALUES (787, '', 25, 9, 40, 8, 16);
INSERT INTO `del_delivery_product` VALUES (788, '', 80, 9, 120, 8, 17);
INSERT INTO `del_delivery_product` VALUES (789, '', 80, 9, 120, 8, 18);
INSERT INTO `del_delivery_product` VALUES (790, '', 25, 9, 40, 8, 1);
INSERT INTO `del_delivery_product` VALUES (791, '', 25, 9, 40, 8, 2);
INSERT INTO `del_delivery_product` VALUES (792, '', 80, 9, 120, 8, 5);
INSERT INTO `del_delivery_product` VALUES (793, '', 80, 9, 120, 8, 6);
INSERT INTO `del_delivery_product` VALUES (794, '', 25, 9, 40, 8, 7);
INSERT INTO `del_delivery_product` VALUES (795, '', 25, 9, 40, 8, 8);
INSERT INTO `del_delivery_product` VALUES (796, '', 80, 9, 120, 8, 9);
INSERT INTO `del_delivery_product` VALUES (797, '', 80, 9, 120, 8, 10);
INSERT INTO `del_delivery_product` VALUES (798, '', 25, 9, 40, 8, 11);
INSERT INTO `del_delivery_product` VALUES (799, '', 25, 9, 40, 8, 12);
INSERT INTO `del_delivery_product` VALUES (800, '', 80, 9, 120, 8, 13);
INSERT INTO `del_delivery_product` VALUES (801, '', 80, 9, 120, 8, 14);
INSERT INTO `del_delivery_product` VALUES (802, '', 25, 9, 40, 75, 15);
INSERT INTO `del_delivery_product` VALUES (803, '', 25, 9, 40, 75, 16);
INSERT INTO `del_delivery_product` VALUES (804, '', 80, 9, 120, 75, 17);
INSERT INTO `del_delivery_product` VALUES (805, '', 80, 9, 120, 75, 18);
INSERT INTO `del_delivery_product` VALUES (806, '', 25, 9, 40, 75, 1);
INSERT INTO `del_delivery_product` VALUES (807, '', 25, 9, 40, 75, 2);
INSERT INTO `del_delivery_product` VALUES (808, '', 80, 9, 120, 75, 5);
INSERT INTO `del_delivery_product` VALUES (809, '', 80, 9, 120, 75, 6);
INSERT INTO `del_delivery_product` VALUES (810, '', 25, 9, 40, 75, 7);
INSERT INTO `del_delivery_product` VALUES (811, '', 25, 9, 40, 75, 8);
INSERT INTO `del_delivery_product` VALUES (812, '', 80, 9, 120, 75, 9);
INSERT INTO `del_delivery_product` VALUES (813, '', 80, 9, 120, 75, 10);
INSERT INTO `del_delivery_product` VALUES (814, '', 25, 9, 40, 75, 11);
INSERT INTO `del_delivery_product` VALUES (815, '', 25, 9, 40, 75, 12);
INSERT INTO `del_delivery_product` VALUES (816, '', 80, 9, 120, 75, 13);
INSERT INTO `del_delivery_product` VALUES (817, '', 80, 9, 120, 75, 14);
INSERT INTO `del_delivery_product` VALUES (818, '', 25, 9, 40, 28, 15);
INSERT INTO `del_delivery_product` VALUES (819, '', 25, 9, 40, 28, 16);
INSERT INTO `del_delivery_product` VALUES (820, '', 80, 9, 120, 28, 17);
INSERT INTO `del_delivery_product` VALUES (821, '', 80, 9, 120, 28, 18);
INSERT INTO `del_delivery_product` VALUES (822, '', 25, 9, 40, 28, 1);
INSERT INTO `del_delivery_product` VALUES (823, '', 25, 9, 40, 28, 2);
INSERT INTO `del_delivery_product` VALUES (824, '', 80, 9, 120, 28, 5);
INSERT INTO `del_delivery_product` VALUES (825, '', 80, 9, 120, 28, 6);
INSERT INTO `del_delivery_product` VALUES (826, '', 25, 9, 40, 28, 7);
INSERT INTO `del_delivery_product` VALUES (827, '', 25, 9, 40, 28, 8);
INSERT INTO `del_delivery_product` VALUES (828, '', 80, 9, 120, 28, 9);
INSERT INTO `del_delivery_product` VALUES (829, '', 80, 9, 120, 28, 10);
INSERT INTO `del_delivery_product` VALUES (830, '', 25, 9, 40, 28, 11);
INSERT INTO `del_delivery_product` VALUES (831, '', 25, 9, 40, 28, 12);
INSERT INTO `del_delivery_product` VALUES (832, '', 80, 9, 120, 28, 13);
INSERT INTO `del_delivery_product` VALUES (833, '', 80, 9, 120, 28, 14);
INSERT INTO `del_delivery_product` VALUES (834, '', 25, 9, 40, 33, 15);
INSERT INTO `del_delivery_product` VALUES (835, '', 25, 9, 40, 33, 16);
INSERT INTO `del_delivery_product` VALUES (836, '', 80, 9, 120, 33, 17);
INSERT INTO `del_delivery_product` VALUES (837, '', 80, 9, 120, 33, 18);
INSERT INTO `del_delivery_product` VALUES (838, '', 25, 9, 40, 33, 1);
INSERT INTO `del_delivery_product` VALUES (839, '', 25, 9, 40, 33, 2);
INSERT INTO `del_delivery_product` VALUES (840, '', 80, 9, 120, 33, 5);
INSERT INTO `del_delivery_product` VALUES (841, '', 80, 9, 120, 33, 6);
INSERT INTO `del_delivery_product` VALUES (842, '', 25, 9, 40, 33, 7);
INSERT INTO `del_delivery_product` VALUES (843, '', 25, 9, 40, 33, 8);
INSERT INTO `del_delivery_product` VALUES (844, '', 80, 9, 120, 33, 9);
INSERT INTO `del_delivery_product` VALUES (845, '', 80, 9, 120, 33, 10);
INSERT INTO `del_delivery_product` VALUES (846, '', 25, 9, 40, 33, 11);
INSERT INTO `del_delivery_product` VALUES (847, '', 25, 9, 40, 33, 12);
INSERT INTO `del_delivery_product` VALUES (848, '', 80, 9, 120, 33, 13);
INSERT INTO `del_delivery_product` VALUES (849, '', 80, 9, 120, 33, 14);
INSERT INTO `del_delivery_product` VALUES (850, '', 25, 9, 40, 146, 15);
INSERT INTO `del_delivery_product` VALUES (851, '', 25, 9, 40, 146, 16);
INSERT INTO `del_delivery_product` VALUES (852, '', 80, 9, 120, 146, 17);
INSERT INTO `del_delivery_product` VALUES (853, '', 80, 9, 120, 146, 18);
INSERT INTO `del_delivery_product` VALUES (854, '', 25, 9, 40, 146, 1);
INSERT INTO `del_delivery_product` VALUES (855, '', 25, 9, 40, 146, 2);
INSERT INTO `del_delivery_product` VALUES (856, '', 80, 9, 120, 146, 5);
INSERT INTO `del_delivery_product` VALUES (857, '', 80, 9, 120, 146, 6);
INSERT INTO `del_delivery_product` VALUES (858, '', 25, 9, 40, 146, 7);
INSERT INTO `del_delivery_product` VALUES (859, '', 25, 9, 40, 146, 8);
INSERT INTO `del_delivery_product` VALUES (860, '', 80, 9, 120, 146, 9);
INSERT INTO `del_delivery_product` VALUES (861, '', 80, 9, 120, 146, 10);
INSERT INTO `del_delivery_product` VALUES (862, '', 25, 9, 40, 146, 11);
INSERT INTO `del_delivery_product` VALUES (863, '', 25, 9, 40, 146, 12);
INSERT INTO `del_delivery_product` VALUES (864, '', 80, 9, 120, 146, 13);
INSERT INTO `del_delivery_product` VALUES (865, '', 80, 9, 120, 146, 14);
INSERT INTO `del_delivery_product` VALUES (866, '', 25, 9, 40, 17, 15);
INSERT INTO `del_delivery_product` VALUES (867, '', 25, 9, 40, 17, 16);
INSERT INTO `del_delivery_product` VALUES (868, '', 80, 9, 120, 17, 17);
INSERT INTO `del_delivery_product` VALUES (869, '', 80, 9, 120, 17, 18);
INSERT INTO `del_delivery_product` VALUES (870, '', 25, 9, 40, 17, 1);
INSERT INTO `del_delivery_product` VALUES (871, '', 25, 9, 40, 17, 2);
INSERT INTO `del_delivery_product` VALUES (872, '', 80, 9, 120, 17, 5);
INSERT INTO `del_delivery_product` VALUES (873, '', 80, 9, 120, 17, 6);
INSERT INTO `del_delivery_product` VALUES (874, '', 25, 9, 40, 17, 7);
INSERT INTO `del_delivery_product` VALUES (875, '', 25, 9, 40, 17, 8);
INSERT INTO `del_delivery_product` VALUES (876, '', 80, 9, 120, 17, 9);
INSERT INTO `del_delivery_product` VALUES (877, '', 80, 9, 120, 17, 10);
INSERT INTO `del_delivery_product` VALUES (878, '', 25, 9, 40, 17, 11);
INSERT INTO `del_delivery_product` VALUES (879, '', 25, 9, 40, 17, 12);
INSERT INTO `del_delivery_product` VALUES (880, '', 80, 9, 120, 17, 13);
INSERT INTO `del_delivery_product` VALUES (881, '', 80, 9, 120, 17, 14);
INSERT INTO `del_delivery_product` VALUES (882, '', 25, 9, 40, 25, 15);
INSERT INTO `del_delivery_product` VALUES (883, '', 25, 9, 40, 25, 16);
INSERT INTO `del_delivery_product` VALUES (884, '', 80, 9, 120, 25, 17);
INSERT INTO `del_delivery_product` VALUES (885, '', 80, 9, 120, 25, 18);
INSERT INTO `del_delivery_product` VALUES (886, '', 25, 9, 40, 25, 1);
INSERT INTO `del_delivery_product` VALUES (887, '', 25, 9, 40, 25, 2);
INSERT INTO `del_delivery_product` VALUES (888, '', 80, 9, 120, 25, 5);
INSERT INTO `del_delivery_product` VALUES (889, '', 80, 9, 120, 25, 6);
INSERT INTO `del_delivery_product` VALUES (890, '', 25, 9, 40, 25, 7);
INSERT INTO `del_delivery_product` VALUES (891, '', 25, 9, 40, 25, 8);
INSERT INTO `del_delivery_product` VALUES (892, '', 80, 9, 120, 25, 9);
INSERT INTO `del_delivery_product` VALUES (893, '', 80, 9, 120, 25, 10);
INSERT INTO `del_delivery_product` VALUES (894, '', 25, 9, 40, 25, 11);
INSERT INTO `del_delivery_product` VALUES (895, '', 25, 9, 40, 25, 12);
INSERT INTO `del_delivery_product` VALUES (896, '', 80, 9, 120, 25, 13);
INSERT INTO `del_delivery_product` VALUES (897, '', 80, 9, 120, 25, 14);
INSERT INTO `del_delivery_product` VALUES (898, '', 25, 9, 40, 4, 15);
INSERT INTO `del_delivery_product` VALUES (899, '', 25, 9, 40, 4, 16);
INSERT INTO `del_delivery_product` VALUES (900, '', 80, 9, 120, 4, 17);
INSERT INTO `del_delivery_product` VALUES (901, '', 80, 9, 120, 4, 18);
INSERT INTO `del_delivery_product` VALUES (902, '', 25, 9, 40, 4, 1);
INSERT INTO `del_delivery_product` VALUES (903, '', 25, 9, 40, 4, 2);
INSERT INTO `del_delivery_product` VALUES (904, '', 80, 9, 120, 4, 5);
INSERT INTO `del_delivery_product` VALUES (905, '', 80, 9, 120, 4, 6);
INSERT INTO `del_delivery_product` VALUES (906, '', 25, 9, 40, 4, 7);
INSERT INTO `del_delivery_product` VALUES (907, '', 25, 9, 40, 4, 8);
INSERT INTO `del_delivery_product` VALUES (908, '', 80, 9, 120, 4, 9);
INSERT INTO `del_delivery_product` VALUES (909, '', 80, 9, 120, 4, 10);
INSERT INTO `del_delivery_product` VALUES (910, '', 25, 9, 40, 4, 11);
INSERT INTO `del_delivery_product` VALUES (911, '', 25, 9, 40, 4, 12);
INSERT INTO `del_delivery_product` VALUES (912, '', 80, 9, 120, 4, 13);
INSERT INTO `del_delivery_product` VALUES (913, '', 80, 9, 120, 4, 14);
INSERT INTO `del_delivery_product` VALUES (914, '', 25, 9, 40, 81, 15);
INSERT INTO `del_delivery_product` VALUES (915, '', 25, 9, 40, 81, 16);
INSERT INTO `del_delivery_product` VALUES (916, '', 80, 9, 120, 81, 17);
INSERT INTO `del_delivery_product` VALUES (917, '', 80, 9, 120, 81, 18);
INSERT INTO `del_delivery_product` VALUES (918, '', 25, 9, 40, 81, 1);
INSERT INTO `del_delivery_product` VALUES (919, '', 25, 9, 40, 81, 2);
INSERT INTO `del_delivery_product` VALUES (920, '', 80, 9, 120, 81, 5);
INSERT INTO `del_delivery_product` VALUES (921, '', 80, 9, 120, 81, 6);
INSERT INTO `del_delivery_product` VALUES (922, '', 25, 9, 40, 81, 7);
INSERT INTO `del_delivery_product` VALUES (923, '', 25, 9, 40, 81, 8);
INSERT INTO `del_delivery_product` VALUES (924, '', 80, 9, 120, 81, 9);
INSERT INTO `del_delivery_product` VALUES (925, '', 80, 9, 120, 81, 10);
INSERT INTO `del_delivery_product` VALUES (926, '', 25, 9, 40, 81, 11);
INSERT INTO `del_delivery_product` VALUES (927, '', 25, 9, 40, 81, 12);
INSERT INTO `del_delivery_product` VALUES (928, '', 80, 9, 120, 81, 13);
INSERT INTO `del_delivery_product` VALUES (929, '', 80, 9, 120, 81, 14);
INSERT INTO `del_delivery_product` VALUES (930, '', 25, 9, 40, 76, 15);
INSERT INTO `del_delivery_product` VALUES (931, '', 25, 9, 40, 76, 16);
INSERT INTO `del_delivery_product` VALUES (932, '', 80, 9, 120, 76, 17);
INSERT INTO `del_delivery_product` VALUES (933, '', 80, 9, 120, 76, 18);
INSERT INTO `del_delivery_product` VALUES (934, '', 25, 9, 40, 76, 1);
INSERT INTO `del_delivery_product` VALUES (935, '', 25, 9, 40, 76, 2);
INSERT INTO `del_delivery_product` VALUES (936, '', 80, 9, 120, 76, 5);
INSERT INTO `del_delivery_product` VALUES (937, '', 80, 9, 120, 76, 6);
INSERT INTO `del_delivery_product` VALUES (938, '', 25, 9, 40, 76, 7);
INSERT INTO `del_delivery_product` VALUES (939, '', 25, 9, 40, 76, 8);
INSERT INTO `del_delivery_product` VALUES (940, '', 80, 9, 120, 76, 9);
INSERT INTO `del_delivery_product` VALUES (941, '', 80, 9, 120, 76, 10);
INSERT INTO `del_delivery_product` VALUES (942, '', 25, 9, 40, 76, 11);
INSERT INTO `del_delivery_product` VALUES (943, '', 25, 9, 40, 76, 12);
INSERT INTO `del_delivery_product` VALUES (944, '', 80, 9, 120, 76, 13);
INSERT INTO `del_delivery_product` VALUES (945, '', 80, 9, 120, 76, 14);
INSERT INTO `del_delivery_product` VALUES (946, '', 25, 9, 40, 64, 15);
INSERT INTO `del_delivery_product` VALUES (947, '', 25, 9, 40, 64, 16);
INSERT INTO `del_delivery_product` VALUES (948, '', 80, 9, 120, 64, 17);
INSERT INTO `del_delivery_product` VALUES (949, '', 80, 9, 120, 64, 18);
INSERT INTO `del_delivery_product` VALUES (950, '', 25, 9, 40, 64, 1);
INSERT INTO `del_delivery_product` VALUES (951, '', 25, 9, 40, 64, 2);
INSERT INTO `del_delivery_product` VALUES (952, '', 80, 9, 120, 64, 5);
INSERT INTO `del_delivery_product` VALUES (953, '', 80, 9, 120, 64, 6);
INSERT INTO `del_delivery_product` VALUES (954, '', 25, 9, 40, 64, 7);
INSERT INTO `del_delivery_product` VALUES (955, '', 25, 9, 40, 64, 8);
INSERT INTO `del_delivery_product` VALUES (956, '', 80, 9, 120, 64, 9);
INSERT INTO `del_delivery_product` VALUES (957, '', 80, 9, 120, 64, 10);
INSERT INTO `del_delivery_product` VALUES (958, '', 25, 9, 40, 64, 11);
INSERT INTO `del_delivery_product` VALUES (959, '', 25, 9, 40, 64, 12);
INSERT INTO `del_delivery_product` VALUES (960, '', 80, 9, 120, 64, 13);
INSERT INTO `del_delivery_product` VALUES (961, '', 80, 9, 120, 64, 14);
INSERT INTO `del_delivery_product` VALUES (962, '', 25, 9, 40, 53, 15);
INSERT INTO `del_delivery_product` VALUES (963, '', 25, 9, 40, 53, 16);
INSERT INTO `del_delivery_product` VALUES (964, '', 80, 9, 120, 53, 17);
INSERT INTO `del_delivery_product` VALUES (965, '', 80, 9, 120, 53, 18);
INSERT INTO `del_delivery_product` VALUES (966, '', 25, 9, 40, 53, 1);
INSERT INTO `del_delivery_product` VALUES (967, '', 25, 9, 40, 53, 2);
INSERT INTO `del_delivery_product` VALUES (968, '', 80, 9, 120, 53, 5);
INSERT INTO `del_delivery_product` VALUES (969, '', 80, 9, 120, 53, 6);
INSERT INTO `del_delivery_product` VALUES (970, '', 25, 9, 40, 53, 7);
INSERT INTO `del_delivery_product` VALUES (971, '', 25, 9, 40, 53, 8);
INSERT INTO `del_delivery_product` VALUES (972, '', 80, 9, 120, 53, 9);
INSERT INTO `del_delivery_product` VALUES (973, '', 80, 9, 120, 53, 10);
INSERT INTO `del_delivery_product` VALUES (974, '', 25, 9, 40, 53, 11);
INSERT INTO `del_delivery_product` VALUES (975, '', 25, 9, 40, 53, 12);
INSERT INTO `del_delivery_product` VALUES (976, '', 80, 9, 120, 53, 13);
INSERT INTO `del_delivery_product` VALUES (977, '', 80, 9, 120, 53, 14);
INSERT INTO `del_delivery_product` VALUES (978, '', 25, 9, 40, 54, 15);
INSERT INTO `del_delivery_product` VALUES (979, '', 25, 9, 40, 54, 16);
INSERT INTO `del_delivery_product` VALUES (980, '', 80, 9, 120, 54, 17);
INSERT INTO `del_delivery_product` VALUES (981, '', 80, 9, 120, 54, 18);
INSERT INTO `del_delivery_product` VALUES (982, '', 25, 9, 40, 54, 1);
INSERT INTO `del_delivery_product` VALUES (983, '', 25, 9, 40, 54, 2);
INSERT INTO `del_delivery_product` VALUES (984, '', 80, 9, 120, 54, 5);
INSERT INTO `del_delivery_product` VALUES (985, '', 80, 9, 120, 54, 6);
INSERT INTO `del_delivery_product` VALUES (986, '', 25, 9, 40, 54, 7);
INSERT INTO `del_delivery_product` VALUES (987, '', 25, 9, 40, 54, 8);
INSERT INTO `del_delivery_product` VALUES (988, '', 80, 9, 120, 54, 9);
INSERT INTO `del_delivery_product` VALUES (989, '', 80, 9, 120, 54, 10);
INSERT INTO `del_delivery_product` VALUES (990, '', 25, 9, 40, 54, 11);
INSERT INTO `del_delivery_product` VALUES (991, '', 80, 9, 120, 54, 12);
INSERT INTO `del_delivery_product` VALUES (992, '', 80, 9, 120, 54, 13);
INSERT INTO `del_delivery_product` VALUES (993, '', 80, 9, 120, 54, 14);
INSERT INTO `del_delivery_product` VALUES (994, '', 25, 9, 40, 55, 15);
INSERT INTO `del_delivery_product` VALUES (995, '', 25, 9, 40, 55, 16);
INSERT INTO `del_delivery_product` VALUES (996, '', 80, 9, 120, 55, 17);
INSERT INTO `del_delivery_product` VALUES (997, '', 80, 9, 120, 55, 18);
INSERT INTO `del_delivery_product` VALUES (998, '', 25, 9, 40, 55, 1);
INSERT INTO `del_delivery_product` VALUES (999, '', 25, 9, 40, 55, 2);
INSERT INTO `del_delivery_product` VALUES (1000, '', 80, 9, 120, 55, 5);
INSERT INTO `del_delivery_product` VALUES (1001, '', 80, 9, 120, 55, 6);
INSERT INTO `del_delivery_product` VALUES (1002, '', 25, 9, 40, 55, 7);
INSERT INTO `del_delivery_product` VALUES (1003, '', 25, 9, 40, 55, 8);
INSERT INTO `del_delivery_product` VALUES (1004, '', 80, 9, 120, 55, 9);
INSERT INTO `del_delivery_product` VALUES (1005, '', 80, 9, 120, 55, 10);
INSERT INTO `del_delivery_product` VALUES (1006, '', 25, 9, 40, 55, 11);
INSERT INTO `del_delivery_product` VALUES (1007, '', 25, 9, 40, 55, 12);
INSERT INTO `del_delivery_product` VALUES (1008, '', 80, 9, 120, 55, 13);
INSERT INTO `del_delivery_product` VALUES (1009, '', 80, 9, 120, 55, 14);
INSERT INTO `del_delivery_product` VALUES (1010, '', 25, 9, 40, 96, 15);
INSERT INTO `del_delivery_product` VALUES (1011, '', 25, 9, 40, 96, 16);
INSERT INTO `del_delivery_product` VALUES (1013, '', 80, 9, 120, 96, 17);
INSERT INTO `del_delivery_product` VALUES (1014, '', 80, 9, 120, 96, 18);
INSERT INTO `del_delivery_product` VALUES (1015, '', 25, 9, 40, 96, 1);
INSERT INTO `del_delivery_product` VALUES (1016, '', 25, 9, 40, 96, 2);
INSERT INTO `del_delivery_product` VALUES (1017, '', 80, 9, 120, 96, 5);
INSERT INTO `del_delivery_product` VALUES (1018, '', 80, 9, 120, 96, 6);
INSERT INTO `del_delivery_product` VALUES (1019, '', 25, 9, 40, 96, 7);
INSERT INTO `del_delivery_product` VALUES (1020, '', 25, 9, 40, 96, 8);
INSERT INTO `del_delivery_product` VALUES (1021, '', 80, 9, 120, 96, 9);
INSERT INTO `del_delivery_product` VALUES (1022, '', 80, 9, 120, 96, 10);
INSERT INTO `del_delivery_product` VALUES (1023, '', 25, 9, 40, 96, 11);
INSERT INTO `del_delivery_product` VALUES (1024, '', 25, 9, 40, 96, 12);
INSERT INTO `del_delivery_product` VALUES (1025, '', 80, 9, 120, 96, 13);
INSERT INTO `del_delivery_product` VALUES (1026, '', 80, 9, 120, 96, 14);
INSERT INTO `del_delivery_product` VALUES (1027, '', 25, 9, 40, 89, 15);
INSERT INTO `del_delivery_product` VALUES (1028, '', 25, 9, 40, 89, 16);
INSERT INTO `del_delivery_product` VALUES (1029, '', 80, 9, 120, 89, 17);
INSERT INTO `del_delivery_product` VALUES (1030, '', 80, 9, 120, 89, 18);
INSERT INTO `del_delivery_product` VALUES (1031, '', 25, 9, 40, 89, 1);
INSERT INTO `del_delivery_product` VALUES (1032, '', 25, 9, 40, 89, 2);
INSERT INTO `del_delivery_product` VALUES (1033, '', 80, 9, 120, 89, 5);
INSERT INTO `del_delivery_product` VALUES (1034, '', 80, 9, 120, 89, 6);
INSERT INTO `del_delivery_product` VALUES (1035, '', 25, 9, 40, 89, 7);
INSERT INTO `del_delivery_product` VALUES (1036, '', 25, 9, 40, 89, 8);
INSERT INTO `del_delivery_product` VALUES (1037, '', 80, 9, 120, 89, 9);
INSERT INTO `del_delivery_product` VALUES (1038, '', 80, 9, 120, 89, 10);
INSERT INTO `del_delivery_product` VALUES (1039, '', 25, 9, 40, 89, 11);
INSERT INTO `del_delivery_product` VALUES (1040, '', 25, 9, 40, 89, 12);
INSERT INTO `del_delivery_product` VALUES (1041, '', 80, 9, 120, 89, 13);
INSERT INTO `del_delivery_product` VALUES (1042, '', 80, 9, 120, 89, 14);
INSERT INTO `del_delivery_product` VALUES (1043, '', 25, 9, 40, 67, 15);
INSERT INTO `del_delivery_product` VALUES (1044, '', 25, 9, 40, 67, 16);
INSERT INTO `del_delivery_product` VALUES (1045, '', 80, 9, 120, 67, 17);
INSERT INTO `del_delivery_product` VALUES (1046, '', 80, 9, 120, 67, 18);
INSERT INTO `del_delivery_product` VALUES (1047, '', 25, 9, 40, 67, 1);
INSERT INTO `del_delivery_product` VALUES (1048, '', 25, 9, 40, 67, 2);
INSERT INTO `del_delivery_product` VALUES (1049, '', 80, 9, 120, 67, 5);
INSERT INTO `del_delivery_product` VALUES (1050, '', 80, 9, 120, 67, 6);
INSERT INTO `del_delivery_product` VALUES (1051, '', 25, 9, 40, 67, 7);
INSERT INTO `del_delivery_product` VALUES (1052, '', 25, 9, 40, 67, 8);
INSERT INTO `del_delivery_product` VALUES (1053, '', 80, 9, 120, 67, 9);
INSERT INTO `del_delivery_product` VALUES (1054, '', 80, 9, 120, 67, 10);
INSERT INTO `del_delivery_product` VALUES (1055, '', 25, 9, 40, 67, 11);
INSERT INTO `del_delivery_product` VALUES (1056, '', 25, 9, 40, 67, 12);
INSERT INTO `del_delivery_product` VALUES (1057, '', 80, 9, 120, 67, 13);
INSERT INTO `del_delivery_product` VALUES (1058, '', 80, 9, 120, 67, 14);
INSERT INTO `del_delivery_product` VALUES (1059, '', 25, 9, 40, 71, 15);
INSERT INTO `del_delivery_product` VALUES (1060, '', 25, 9, 40, 71, 16);
INSERT INTO `del_delivery_product` VALUES (1061, '', 80, 9, 120, 71, 17);
INSERT INTO `del_delivery_product` VALUES (1062, '', 80, 9, 120, 71, 18);
INSERT INTO `del_delivery_product` VALUES (1063, '', 25, 9, 40, 71, 1);
INSERT INTO `del_delivery_product` VALUES (1064, '', 25, 9, 40, 71, 2);
INSERT INTO `del_delivery_product` VALUES (1065, '', 80, 9, 120, 71, 5);
INSERT INTO `del_delivery_product` VALUES (1066, '', 80, 9, 120, 71, 6);
INSERT INTO `del_delivery_product` VALUES (1067, '', 25, 9, 40, 71, 7);
INSERT INTO `del_delivery_product` VALUES (1068, '', 25, 9, 40, 71, 8);
INSERT INTO `del_delivery_product` VALUES (1069, '', 80, 9, 120, 71, 9);
INSERT INTO `del_delivery_product` VALUES (1070, '', 80, 9, 120, 71, 10);
INSERT INTO `del_delivery_product` VALUES (1071, '', 25, 9, 40, 71, 11);
INSERT INTO `del_delivery_product` VALUES (1072, '', 25, 9, 40, 71, 12);
INSERT INTO `del_delivery_product` VALUES (1073, '', 80, 9, 120, 71, 13);
INSERT INTO `del_delivery_product` VALUES (1074, '', 80, 9, 120, 71, 14);
INSERT INTO `del_delivery_product` VALUES (1075, '', 25, 9, 40, 36, 15);
INSERT INTO `del_delivery_product` VALUES (1076, '', 25, 9, 40, 36, 16);
INSERT INTO `del_delivery_product` VALUES (1077, '', 80, 9, 120, 36, 17);
INSERT INTO `del_delivery_product` VALUES (1078, '', 80, 9, 120, 36, 18);
INSERT INTO `del_delivery_product` VALUES (1079, '', 25, 9, 40, 36, 1);
INSERT INTO `del_delivery_product` VALUES (1080, '', 25, 9, 40, 36, 2);
INSERT INTO `del_delivery_product` VALUES (1081, '', 80, 9, 120, 36, 5);
INSERT INTO `del_delivery_product` VALUES (1082, '', 80, 9, 120, 36, 6);
INSERT INTO `del_delivery_product` VALUES (1083, '', 25, 9, 40, 36, 7);
INSERT INTO `del_delivery_product` VALUES (1084, '', 25, 9, 40, 36, 8);
INSERT INTO `del_delivery_product` VALUES (1085, '', 80, 9, 120, 36, 9);
INSERT INTO `del_delivery_product` VALUES (1086, '', 80, 9, 120, 36, 10);
INSERT INTO `del_delivery_product` VALUES (1087, '', 25, 9, 40, 36, 11);
INSERT INTO `del_delivery_product` VALUES (1088, '', 25, 9, 40, 36, 12);
INSERT INTO `del_delivery_product` VALUES (1089, '', 80, 9, 120, 36, 13);
INSERT INTO `del_delivery_product` VALUES (1090, '', 80, 9, 120, 36, 14);
INSERT INTO `del_delivery_product` VALUES (1091, '', 25, 9, 40, 78, 15);
INSERT INTO `del_delivery_product` VALUES (1092, '', 25, 9, 40, 78, 16);
INSERT INTO `del_delivery_product` VALUES (1093, '', 80, 9, 120, 78, 17);
INSERT INTO `del_delivery_product` VALUES (1094, '', 80, 9, 120, 78, 18);
INSERT INTO `del_delivery_product` VALUES (1095, '', 25, 9, 40, 78, 1);
INSERT INTO `del_delivery_product` VALUES (1096, '', 25, 9, 40, 78, 2);
INSERT INTO `del_delivery_product` VALUES (1097, '', 80, 9, 120, 78, 5);
INSERT INTO `del_delivery_product` VALUES (1098, '', 80, 9, 120, 78, 6);
INSERT INTO `del_delivery_product` VALUES (1099, '', 25, 9, 40, 78, 7);
INSERT INTO `del_delivery_product` VALUES (1100, '', 25, 9, 40, 78, 8);
INSERT INTO `del_delivery_product` VALUES (1101, '', 80, 9, 120, 78, 9);
INSERT INTO `del_delivery_product` VALUES (1102, '', 80, 9, 120, 78, 10);
INSERT INTO `del_delivery_product` VALUES (1103, '', 25, 9, 40, 78, 11);
INSERT INTO `del_delivery_product` VALUES (1104, '', 25, 9, 40, 78, 12);
INSERT INTO `del_delivery_product` VALUES (1105, '', 80, 9, 120, 78, 13);
INSERT INTO `del_delivery_product` VALUES (1106, '', 80, 9, 120, 78, 14);
INSERT INTO `del_delivery_product` VALUES (1107, '', 25, 9, 40, 68, 15);
INSERT INTO `del_delivery_product` VALUES (1108, '', 25, 9, 40, 68, 16);
INSERT INTO `del_delivery_product` VALUES (1109, '', 80, 9, 120, 68, 17);
INSERT INTO `del_delivery_product` VALUES (1110, '', 80, 9, 120, 68, 18);
INSERT INTO `del_delivery_product` VALUES (1111, '', 25, 9, 40, 68, 1);
INSERT INTO `del_delivery_product` VALUES (1112, '', 25, 9, 40, 68, 2);
INSERT INTO `del_delivery_product` VALUES (1113, '', 80, 9, 120, 68, 5);
INSERT INTO `del_delivery_product` VALUES (1114, '', 80, 9, 120, 68, 6);
INSERT INTO `del_delivery_product` VALUES (1115, '', 25, 9, 40, 68, 7);
INSERT INTO `del_delivery_product` VALUES (1116, '', 25, 9, 40, 68, 8);
INSERT INTO `del_delivery_product` VALUES (1117, '', 80, 9, 120, 68, 9);
INSERT INTO `del_delivery_product` VALUES (1118, '', 80, 9, 120, 68, 10);
INSERT INTO `del_delivery_product` VALUES (1119, '', 25, 9, 40, 68, 11);
INSERT INTO `del_delivery_product` VALUES (1120, '', 25, 9, 40, 68, 12);
INSERT INTO `del_delivery_product` VALUES (1121, '', 80, 9, 120, 68, 13);
INSERT INTO `del_delivery_product` VALUES (1122, '', 80, 9, 120, 68, 14);
INSERT INTO `del_delivery_product` VALUES (1123, '', 25, 9, 40, 38, 15);
INSERT INTO `del_delivery_product` VALUES (1124, '', 25, 9, 40, 38, 16);
INSERT INTO `del_delivery_product` VALUES (1125, '', 80, 9, 120, 38, 17);
INSERT INTO `del_delivery_product` VALUES (1126, '', 80, 9, 120, 38, 18);
INSERT INTO `del_delivery_product` VALUES (1127, '', 25, 9, 40, 38, 1);
INSERT INTO `del_delivery_product` VALUES (1128, '', 25, 9, 40, 38, 2);
INSERT INTO `del_delivery_product` VALUES (1129, '', 80, 9, 120, 38, 5);
INSERT INTO `del_delivery_product` VALUES (1130, '', 80, 9, 120, 38, 6);
INSERT INTO `del_delivery_product` VALUES (1131, '', 25, 9, 40, 38, 7);
INSERT INTO `del_delivery_product` VALUES (1132, '', 25, 9, 40, 38, 8);
INSERT INTO `del_delivery_product` VALUES (1133, '', 80, 9, 120, 38, 9);
INSERT INTO `del_delivery_product` VALUES (1134, '', 80, 9, 120, 38, 10);
INSERT INTO `del_delivery_product` VALUES (1135, '', 25, 9, 40, 38, 11);
INSERT INTO `del_delivery_product` VALUES (1136, '', 25, 9, 40, 38, 12);
INSERT INTO `del_delivery_product` VALUES (1137, '', 80, 9, 120, 38, 13);
INSERT INTO `del_delivery_product` VALUES (1138, '', 80, 9, 120, 38, 14);
INSERT INTO `del_delivery_product` VALUES (1139, '', 25, 9, 40, 74, 15);
INSERT INTO `del_delivery_product` VALUES (1140, '', 25, 9, 40, 74, 16);
INSERT INTO `del_delivery_product` VALUES (1141, '', 80, 9, 120, 74, 17);
INSERT INTO `del_delivery_product` VALUES (1142, '', 80, 9, 120, 74, 18);
INSERT INTO `del_delivery_product` VALUES (1143, '', 25, 9, 40, 74, 1);
INSERT INTO `del_delivery_product` VALUES (1144, '', 25, 9, 40, 74, 2);
INSERT INTO `del_delivery_product` VALUES (1145, '', 80, 9, 120, 74, 5);
INSERT INTO `del_delivery_product` VALUES (1146, '', 80, 9, 120, 74, 6);
INSERT INTO `del_delivery_product` VALUES (1147, '', 25, 9, 40, 74, 7);
INSERT INTO `del_delivery_product` VALUES (1148, '', 25, 9, 40, 74, 8);
INSERT INTO `del_delivery_product` VALUES (1149, '', 80, 9, 120, 74, 9);
INSERT INTO `del_delivery_product` VALUES (1150, '', 80, 9, 120, 74, 10);
INSERT INTO `del_delivery_product` VALUES (1151, '', 25, 9, 40, 74, 11);
INSERT INTO `del_delivery_product` VALUES (1152, '', 25, 9, 40, 74, 12);
INSERT INTO `del_delivery_product` VALUES (1153, '', 80, 9, 120, 74, 13);
INSERT INTO `del_delivery_product` VALUES (1154, '', 80, 9, 120, 74, 14);
INSERT INTO `del_delivery_product` VALUES (1155, '', 25, 9, 40, 97, 15);
INSERT INTO `del_delivery_product` VALUES (1156, '', 25, 9, 40, 97, 16);
INSERT INTO `del_delivery_product` VALUES (1157, '', 80, 9, 120, 97, 17);
INSERT INTO `del_delivery_product` VALUES (1158, '', 80, 9, 120, 97, 18);
INSERT INTO `del_delivery_product` VALUES (1159, '', 25, 9, 40, 97, 1);
INSERT INTO `del_delivery_product` VALUES (1160, '', 25, 9, 40, 97, 2);
INSERT INTO `del_delivery_product` VALUES (1161, '', 80, 9, 120, 97, 5);
INSERT INTO `del_delivery_product` VALUES (1162, '', 80, 9, 120, 97, 6);
INSERT INTO `del_delivery_product` VALUES (1163, '', 25, 9, 40, 97, 7);
INSERT INTO `del_delivery_product` VALUES (1164, '', 25, 9, 40, 97, 8);
INSERT INTO `del_delivery_product` VALUES (1165, '', 80, 9, 120, 97, 9);
INSERT INTO `del_delivery_product` VALUES (1166, '', 80, 9, 120, 97, 10);
INSERT INTO `del_delivery_product` VALUES (1167, '', 25, 9, 40, 97, 11);
INSERT INTO `del_delivery_product` VALUES (1168, '', 25, 9, 40, 97, 12);
INSERT INTO `del_delivery_product` VALUES (1169, '', 80, 9, 120, 97, 13);
INSERT INTO `del_delivery_product` VALUES (1170, '', 80, 9, 120, 97, 14);
INSERT INTO `del_delivery_product` VALUES (1171, '', 25, 9, 40, 85, 15);
INSERT INTO `del_delivery_product` VALUES (1172, '', 25, 9, 40, 85, 16);
INSERT INTO `del_delivery_product` VALUES (1173, '', 80, 9, 120, 85, 17);
INSERT INTO `del_delivery_product` VALUES (1174, '', 80, 9, 120, 85, 18);
INSERT INTO `del_delivery_product` VALUES (1175, '', 25, 9, 40, 85, 1);
INSERT INTO `del_delivery_product` VALUES (1176, '', 25, 9, 40, 85, 2);
INSERT INTO `del_delivery_product` VALUES (1177, '', 80, 9, 120, 85, 5);
INSERT INTO `del_delivery_product` VALUES (1178, '', 80, 9, 120, 85, 6);
INSERT INTO `del_delivery_product` VALUES (1179, '', 25, 9, 40, 85, 7);
INSERT INTO `del_delivery_product` VALUES (1180, '', 25, 9, 40, 85, 8);
INSERT INTO `del_delivery_product` VALUES (1181, '', 80, 9, 120, 85, 9);
INSERT INTO `del_delivery_product` VALUES (1182, '', 80, 9, 120, 85, 10);
INSERT INTO `del_delivery_product` VALUES (1183, '', 25, 9, 40, 85, 11);
INSERT INTO `del_delivery_product` VALUES (1184, '', 25, 9, 40, 85, 12);
INSERT INTO `del_delivery_product` VALUES (1185, '', 80, 9, 120, 85, 13);
INSERT INTO `del_delivery_product` VALUES (1186, '', 80, 9, 120, 85, 14);
INSERT INTO `del_delivery_product` VALUES (1187, '', 25, 9, 40, 150, 15);
INSERT INTO `del_delivery_product` VALUES (1188, '', 25, 9, 40, 150, 16);
INSERT INTO `del_delivery_product` VALUES (1189, '', 80, 9, 120, 150, 17);
INSERT INTO `del_delivery_product` VALUES (1190, '', 80, 9, 120, 150, 18);
INSERT INTO `del_delivery_product` VALUES (1191, '', 25, 9, 40, 150, 1);
INSERT INTO `del_delivery_product` VALUES (1192, '', 25, 9, 40, 150, 2);
INSERT INTO `del_delivery_product` VALUES (1193, '', 80, 9, 120, 150, 5);
INSERT INTO `del_delivery_product` VALUES (1194, '', 80, 9, 120, 150, 6);
INSERT INTO `del_delivery_product` VALUES (1195, '', 25, 9, 40, 150, 7);
INSERT INTO `del_delivery_product` VALUES (1196, '', 25, 9, 40, 150, 8);
INSERT INTO `del_delivery_product` VALUES (1197, '', 80, 9, 120, 150, 9);
INSERT INTO `del_delivery_product` VALUES (1198, '', 80, 9, 120, 150, 10);
INSERT INTO `del_delivery_product` VALUES (1199, '', 25, 9, 40, 150, 11);
INSERT INTO `del_delivery_product` VALUES (1200, '', 25, 9, 40, 150, 12);
INSERT INTO `del_delivery_product` VALUES (1201, '', 80, 9, 120, 150, 13);
INSERT INTO `del_delivery_product` VALUES (1202, '', 80, 9, 120, 150, 14);
INSERT INTO `del_delivery_product` VALUES (1203, '', 25, 9, 40, 149, 15);
INSERT INTO `del_delivery_product` VALUES (1204, '', 25, 9, 40, 149, 16);
INSERT INTO `del_delivery_product` VALUES (1205, '', 80, 9, 120, 149, 17);
INSERT INTO `del_delivery_product` VALUES (1206, '', 80, 9, 120, 149, 18);
INSERT INTO `del_delivery_product` VALUES (1207, '', 25, 9, 40, 149, 1);
INSERT INTO `del_delivery_product` VALUES (1208, '', 25, 9, 40, 149, 2);
INSERT INTO `del_delivery_product` VALUES (1209, '', 80, 9, 120, 149, 5);
INSERT INTO `del_delivery_product` VALUES (1210, '', 80, 9, 120, 149, 6);
INSERT INTO `del_delivery_product` VALUES (1211, '', 25, 9, 40, 149, 7);
INSERT INTO `del_delivery_product` VALUES (1212, '', 25, 9, 40, 149, 8);
INSERT INTO `del_delivery_product` VALUES (1213, '', 80, 9, 120, 149, 9);
INSERT INTO `del_delivery_product` VALUES (1214, '', 80, 9, 120, 149, 10);
INSERT INTO `del_delivery_product` VALUES (1215, '', 25, 9, 40, 149, 11);
INSERT INTO `del_delivery_product` VALUES (1216, '', 25, 9, 40, 149, 12);
INSERT INTO `del_delivery_product` VALUES (1217, '', 80, 9, 120, 149, 13);
INSERT INTO `del_delivery_product` VALUES (1218, '', 80, 9, 120, 149, 14);
INSERT INTO `del_delivery_product` VALUES (1219, '', 25, 9, 40, 148, 15);
INSERT INTO `del_delivery_product` VALUES (1220, '', 25, 9, 40, 148, 16);
INSERT INTO `del_delivery_product` VALUES (1221, '', 80, 9, 120, 148, 17);
INSERT INTO `del_delivery_product` VALUES (1222, '', 80, 9, 120, 148, 18);
INSERT INTO `del_delivery_product` VALUES (1223, '', 25, 9, 40, 148, 1);
INSERT INTO `del_delivery_product` VALUES (1224, '', 25, 9, 40, 148, 2);
INSERT INTO `del_delivery_product` VALUES (1225, '', 80, 9, 120, 148, 5);
INSERT INTO `del_delivery_product` VALUES (1226, '', 80, 9, 120, 148, 6);
INSERT INTO `del_delivery_product` VALUES (1227, '', 25, 9, 40, 148, 7);
INSERT INTO `del_delivery_product` VALUES (1228, '', 25, 9, 40, 148, 8);
INSERT INTO `del_delivery_product` VALUES (1229, '', 80, 9, 120, 148, 9);
INSERT INTO `del_delivery_product` VALUES (1230, '', 80, 9, 120, 148, 10);
INSERT INTO `del_delivery_product` VALUES (1231, '', 25, 9, 40, 148, 11);
INSERT INTO `del_delivery_product` VALUES (1232, '', 25, 9, 40, 148, 12);
INSERT INTO `del_delivery_product` VALUES (1233, '', 80, 9, 120, 148, 13);
INSERT INTO `del_delivery_product` VALUES (1234, '', 80, 9, 120, 148, 14);
INSERT INTO `del_delivery_product` VALUES (1235, '', 25, 9, 40, 60, 15);
INSERT INTO `del_delivery_product` VALUES (1236, '', 25, 9, 40, 60, 16);
INSERT INTO `del_delivery_product` VALUES (1237, '', 80, 9, 120, 60, 17);
INSERT INTO `del_delivery_product` VALUES (1238, '', 80, 9, 120, 60, 18);
INSERT INTO `del_delivery_product` VALUES (1239, '', 25, 9, 40, 60, 1);
INSERT INTO `del_delivery_product` VALUES (1240, '', 25, 9, 40, 60, 2);
INSERT INTO `del_delivery_product` VALUES (1241, '', 80, 9, 120, 60, 5);
INSERT INTO `del_delivery_product` VALUES (1242, '', 80, 9, 120, 60, 6);
INSERT INTO `del_delivery_product` VALUES (1243, '', 25, 9, 40, 60, 7);
INSERT INTO `del_delivery_product` VALUES (1244, '', 25, 9, 40, 60, 8);
INSERT INTO `del_delivery_product` VALUES (1245, '', 80, 9, 120, 60, 9);
INSERT INTO `del_delivery_product` VALUES (1246, '', 80, 9, 120, 60, 10);
INSERT INTO `del_delivery_product` VALUES (1247, '', 25, 9, 40, 60, 11);
INSERT INTO `del_delivery_product` VALUES (1248, '', 25, 9, 40, 60, 12);
INSERT INTO `del_delivery_product` VALUES (1249, '', 80, 9, 120, 60, 13);
INSERT INTO `del_delivery_product` VALUES (1250, '', 80, 9, 120, 60, 14);
INSERT INTO `del_delivery_product` VALUES (1251, '', 25, 9, 40, 90, 15);
INSERT INTO `del_delivery_product` VALUES (1252, '', 25, 9, 40, 90, 16);
INSERT INTO `del_delivery_product` VALUES (1253, '', 80, 9, 120, 90, 17);
INSERT INTO `del_delivery_product` VALUES (1254, '', 80, 9, 120, 90, 18);
INSERT INTO `del_delivery_product` VALUES (1255, '', 25, 9, 40, 90, 1);
INSERT INTO `del_delivery_product` VALUES (1256, '', 25, 9, 40, 90, 2);
INSERT INTO `del_delivery_product` VALUES (1257, '', 80, 9, 120, 90, 5);
INSERT INTO `del_delivery_product` VALUES (1258, '', 80, 9, 120, 90, 6);
INSERT INTO `del_delivery_product` VALUES (1259, '', 25, 9, 40, 90, 7);
INSERT INTO `del_delivery_product` VALUES (1260, '', 25, 9, 40, 90, 8);
INSERT INTO `del_delivery_product` VALUES (1261, '', 80, 9, 120, 90, 9);
INSERT INTO `del_delivery_product` VALUES (1262, '', 80, 9, 120, 90, 10);
INSERT INTO `del_delivery_product` VALUES (1263, '', 25, 9, 40, 90, 11);
INSERT INTO `del_delivery_product` VALUES (1264, '', 25, 9, 40, 90, 12);
INSERT INTO `del_delivery_product` VALUES (1265, '', 80, 9, 120, 90, 13);
INSERT INTO `del_delivery_product` VALUES (1266, '', 80, 9, 120, 90, 14);
INSERT INTO `del_delivery_product` VALUES (1267, '', 25, 9, 40, 5, 15);
INSERT INTO `del_delivery_product` VALUES (1268, '', 25, 9, 40, 5, 16);
INSERT INTO `del_delivery_product` VALUES (1269, '', 80, 9, 120, 5, 17);
INSERT INTO `del_delivery_product` VALUES (1270, '', 80, 9, 120, 5, 18);
INSERT INTO `del_delivery_product` VALUES (1271, '', 25, 9, 40, 5, 1);
INSERT INTO `del_delivery_product` VALUES (1272, '', 25, 9, 40, 5, 2);
INSERT INTO `del_delivery_product` VALUES (1273, '', 80, 9, 120, 5, 5);
INSERT INTO `del_delivery_product` VALUES (1274, '', 80, 9, 120, 5, 6);
INSERT INTO `del_delivery_product` VALUES (1275, '', 25, 9, 40, 5, 7);
INSERT INTO `del_delivery_product` VALUES (1276, '', 25, 9, 40, 5, 8);
INSERT INTO `del_delivery_product` VALUES (1277, '', 80, 9, 120, 5, 9);
INSERT INTO `del_delivery_product` VALUES (1278, '', 80, 9, 120, 5, 10);
INSERT INTO `del_delivery_product` VALUES (1279, '', 25, 9, 40, 5, 11);
INSERT INTO `del_delivery_product` VALUES (1280, '', 25, 9, 40, 5, 12);
INSERT INTO `del_delivery_product` VALUES (1281, '', 80, 9, 120, 5, 13);
INSERT INTO `del_delivery_product` VALUES (1282, '', 80, 9, 120, 5, 14);
INSERT INTO `del_delivery_product` VALUES (1283, '', 25, 9, 40, 87, 15);
INSERT INTO `del_delivery_product` VALUES (1284, '', 25, 9, 40, 87, 16);
INSERT INTO `del_delivery_product` VALUES (1285, '', 80, 9, 120, 87, 17);
INSERT INTO `del_delivery_product` VALUES (1286, '', 80, 9, 120, 87, 18);
INSERT INTO `del_delivery_product` VALUES (1287, '', 25, 9, 40, 87, 1);
INSERT INTO `del_delivery_product` VALUES (1288, '', 25, 9, 40, 87, 2);
INSERT INTO `del_delivery_product` VALUES (1289, '', 80, 9, 120, 87, 5);
INSERT INTO `del_delivery_product` VALUES (1290, '', 80, 9, 120, 87, 6);
INSERT INTO `del_delivery_product` VALUES (1291, '', 25, 9, 40, 87, 7);
INSERT INTO `del_delivery_product` VALUES (1292, '', 25, 9, 40, 87, 8);
INSERT INTO `del_delivery_product` VALUES (1293, '', 80, 9, 120, 87, 9);
INSERT INTO `del_delivery_product` VALUES (1294, '', 80, 9, 120, 87, 10);
INSERT INTO `del_delivery_product` VALUES (1295, '', 25, 9, 40, 87, 11);
INSERT INTO `del_delivery_product` VALUES (1296, '', 25, 9, 40, 87, 12);
INSERT INTO `del_delivery_product` VALUES (1297, '', 80, 9, 120, 87, 13);
INSERT INTO `del_delivery_product` VALUES (1298, '', 80, 9, 120, 87, 14);
INSERT INTO `del_delivery_product` VALUES (1299, '', 25, 9, 40, 19, 15);
INSERT INTO `del_delivery_product` VALUES (1300, '', 25, 9, 40, 19, 16);
INSERT INTO `del_delivery_product` VALUES (1301, '', 80, 9, 120, 19, 17);
INSERT INTO `del_delivery_product` VALUES (1302, '', 80, 9, 120, 19, 18);
INSERT INTO `del_delivery_product` VALUES (1303, '', 25, 9, 40, 19, 1);
INSERT INTO `del_delivery_product` VALUES (1304, '', 25, 9, 40, 19, 2);
INSERT INTO `del_delivery_product` VALUES (1305, '', 80, 9, 120, 19, 5);
INSERT INTO `del_delivery_product` VALUES (1306, '', 80, 9, 120, 19, 6);
INSERT INTO `del_delivery_product` VALUES (1307, '', 25, 9, 40, 19, 7);
INSERT INTO `del_delivery_product` VALUES (1308, '', 25, 9, 40, 19, 8);
INSERT INTO `del_delivery_product` VALUES (1309, '', 80, 9, 120, 19, 9);
INSERT INTO `del_delivery_product` VALUES (1310, '', 80, 9, 120, 19, 10);
INSERT INTO `del_delivery_product` VALUES (1311, '', 25, 9, 40, 19, 11);
INSERT INTO `del_delivery_product` VALUES (1312, '', 25, 9, 40, 19, 12);
INSERT INTO `del_delivery_product` VALUES (1313, '', 80, 9, 120, 19, 13);
INSERT INTO `del_delivery_product` VALUES (1314, '', 80, 9, 120, 19, 14);
INSERT INTO `del_delivery_product` VALUES (1315, '', 25, 9, 40, 22, 15);
INSERT INTO `del_delivery_product` VALUES (1316, '', 25, 9, 40, 22, 16);
INSERT INTO `del_delivery_product` VALUES (1317, '', 80, 9, 120, 22, 17);
INSERT INTO `del_delivery_product` VALUES (1318, '', 80, 9, 120, 22, 18);
INSERT INTO `del_delivery_product` VALUES (1319, '', 25, 9, 40, 22, 1);
INSERT INTO `del_delivery_product` VALUES (1320, '', 25, 9, 40, 22, 2);
INSERT INTO `del_delivery_product` VALUES (1321, '', 80, 9, 120, 22, 5);
INSERT INTO `del_delivery_product` VALUES (1322, '', 80, 9, 120, 22, 6);
INSERT INTO `del_delivery_product` VALUES (1323, '', 25, 9, 40, 22, 7);
INSERT INTO `del_delivery_product` VALUES (1324, '', 25, 9, 40, 22, 8);
INSERT INTO `del_delivery_product` VALUES (1325, '', 80, 9, 120, 22, 9);
INSERT INTO `del_delivery_product` VALUES (1326, '', 80, 9, 120, 22, 10);
INSERT INTO `del_delivery_product` VALUES (1327, '', 25, 9, 40, 22, 11);
INSERT INTO `del_delivery_product` VALUES (1328, '', 25, 9, 40, 22, 12);
INSERT INTO `del_delivery_product` VALUES (1329, '', 80, 9, 120, 22, 13);
INSERT INTO `del_delivery_product` VALUES (1330, '', 80, 9, 120, 22, 14);
INSERT INTO `del_delivery_product` VALUES (1331, '', 25, 9, 40, 10, 15);
INSERT INTO `del_delivery_product` VALUES (1332, '', 25, 9, 40, 10, 16);
INSERT INTO `del_delivery_product` VALUES (1333, '', 80, 9, 120, 10, 17);
INSERT INTO `del_delivery_product` VALUES (1334, '', 80, 9, 120, 10, 18);
INSERT INTO `del_delivery_product` VALUES (1335, '', 25, 9, 40, 10, 1);
INSERT INTO `del_delivery_product` VALUES (1336, '', 25, 9, 40, 10, 2);
INSERT INTO `del_delivery_product` VALUES (1337, '', 80, 9, 120, 10, 5);
INSERT INTO `del_delivery_product` VALUES (1338, '', 80, 9, 120, 10, 6);
INSERT INTO `del_delivery_product` VALUES (1339, '', 25, 9, 40, 10, 7);
INSERT INTO `del_delivery_product` VALUES (1340, '', 25, 9, 40, 10, 8);
INSERT INTO `del_delivery_product` VALUES (1341, '', 80, 9, 120, 10, 9);
INSERT INTO `del_delivery_product` VALUES (1342, '', 80, 9, 120, 10, 10);
INSERT INTO `del_delivery_product` VALUES (1343, '', 25, 9, 40, 10, 11);
INSERT INTO `del_delivery_product` VALUES (1344, '', 25, 9, 40, 10, 12);
INSERT INTO `del_delivery_product` VALUES (1345, '', 80, 9, 120, 10, 13);
INSERT INTO `del_delivery_product` VALUES (1346, '', 80, 9, 120, 10, 14);
INSERT INTO `del_delivery_product` VALUES (1347, '', 25, 9, 40, 61, 15);
INSERT INTO `del_delivery_product` VALUES (1348, '', 25, 9, 40, 61, 16);
INSERT INTO `del_delivery_product` VALUES (1349, '', 80, 9, 120, 61, 17);
INSERT INTO `del_delivery_product` VALUES (1350, '', 80, 9, 120, 61, 18);
INSERT INTO `del_delivery_product` VALUES (1351, '', 25, 9, 40, 61, 1);
INSERT INTO `del_delivery_product` VALUES (1352, '', 25, 9, 40, 61, 2);
INSERT INTO `del_delivery_product` VALUES (1353, '', 80, 9, 120, 61, 5);
INSERT INTO `del_delivery_product` VALUES (1354, '', 80, 9, 120, 61, 6);
INSERT INTO `del_delivery_product` VALUES (1355, '', 25, 9, 40, 61, 7);
INSERT INTO `del_delivery_product` VALUES (1356, '', 25, 9, 40, 61, 8);
INSERT INTO `del_delivery_product` VALUES (1357, '', 80, 9, 120, 61, 9);
INSERT INTO `del_delivery_product` VALUES (1358, '', 80, 9, 120, 61, 10);
INSERT INTO `del_delivery_product` VALUES (1359, '', 25, 9, 40, 61, 11);
INSERT INTO `del_delivery_product` VALUES (1360, '', 25, 9, 40, 61, 12);
INSERT INTO `del_delivery_product` VALUES (1361, '', 80, 9, 120, 61, 13);
INSERT INTO `del_delivery_product` VALUES (1362, '', 80, 9, 120, 61, 14);
INSERT INTO `del_delivery_product` VALUES (1363, '', 25, 9, 40, 91, 15);
INSERT INTO `del_delivery_product` VALUES (1364, '', 25, 9, 40, 91, 16);
INSERT INTO `del_delivery_product` VALUES (1365, '', 80, 9, 120, 91, 17);
INSERT INTO `del_delivery_product` VALUES (1366, '', 80, 9, 120, 91, 18);
INSERT INTO `del_delivery_product` VALUES (1367, '', 25, 9, 40, 91, 1);
INSERT INTO `del_delivery_product` VALUES (1368, '', 25, 9, 40, 91, 2);
INSERT INTO `del_delivery_product` VALUES (1369, '', 80, 9, 120, 91, 5);
INSERT INTO `del_delivery_product` VALUES (1370, '', 80, 9, 120, 91, 6);
INSERT INTO `del_delivery_product` VALUES (1371, '', 25, 9, 40, 91, 7);
INSERT INTO `del_delivery_product` VALUES (1372, '', 25, 9, 40, 91, 8);
INSERT INTO `del_delivery_product` VALUES (1373, '', 80, 9, 120, 91, 9);
INSERT INTO `del_delivery_product` VALUES (1374, '', 80, 9, 120, 91, 10);
INSERT INTO `del_delivery_product` VALUES (1375, '', 25, 9, 40, 91, 11);
INSERT INTO `del_delivery_product` VALUES (1376, '', 25, 9, 40, 91, 12);
INSERT INTO `del_delivery_product` VALUES (1377, '', 80, 9, 120, 91, 13);
INSERT INTO `del_delivery_product` VALUES (1378, '', 80, 9, 120, 91, 14);
INSERT INTO `del_delivery_product` VALUES (1379, '', 25, 9, 40, 151, 15);
INSERT INTO `del_delivery_product` VALUES (1380, '', 25, 9, 40, 151, 16);
INSERT INTO `del_delivery_product` VALUES (1381, '', 80, 9, 120, 151, 17);
INSERT INTO `del_delivery_product` VALUES (1382, '', 80, 9, 120, 151, 18);
INSERT INTO `del_delivery_product` VALUES (1383, '', 25, 9, 40, 151, 1);
INSERT INTO `del_delivery_product` VALUES (1384, '', 25, 9, 40, 151, 2);
INSERT INTO `del_delivery_product` VALUES (1385, '', 80, 9, 120, 151, 5);
INSERT INTO `del_delivery_product` VALUES (1386, '', 80, 9, 120, 151, 6);
INSERT INTO `del_delivery_product` VALUES (1387, '', 25, 9, 40, 151, 7);
INSERT INTO `del_delivery_product` VALUES (1388, '', 25, 9, 40, 151, 8);
INSERT INTO `del_delivery_product` VALUES (1389, '', 80, 9, 120, 151, 9);
INSERT INTO `del_delivery_product` VALUES (1390, '', 80, 9, 120, 151, 10);
INSERT INTO `del_delivery_product` VALUES (1391, '', 25, 9, 40, 151, 11);
INSERT INTO `del_delivery_product` VALUES (1392, '', 25, 9, 40, 151, 12);
INSERT INTO `del_delivery_product` VALUES (1393, '', 80, 9, 120, 151, 13);
INSERT INTO `del_delivery_product` VALUES (1394, '', 80, 9, 120, 151, 14);
INSERT INTO `del_delivery_product` VALUES (1395, '', 25, 9, 40, 152, 15);
INSERT INTO `del_delivery_product` VALUES (1396, '', 25, 9, 40, 152, 16);
INSERT INTO `del_delivery_product` VALUES (1397, '', 80, 9, 120, 152, 17);
INSERT INTO `del_delivery_product` VALUES (1398, '', 80, 9, 120, 152, 18);
INSERT INTO `del_delivery_product` VALUES (1399, '', 25, 9, 40, 152, 1);
INSERT INTO `del_delivery_product` VALUES (1400, '', 25, 9, 40, 152, 2);
INSERT INTO `del_delivery_product` VALUES (1401, '', 80, 9, 120, 152, 5);
INSERT INTO `del_delivery_product` VALUES (1402, '', 80, 9, 120, 152, 6);
INSERT INTO `del_delivery_product` VALUES (1403, '', 25, 9, 40, 152, 7);
INSERT INTO `del_delivery_product` VALUES (1404, '', 25, 9, 40, 152, 8);
INSERT INTO `del_delivery_product` VALUES (1405, '', 80, 9, 120, 152, 9);
INSERT INTO `del_delivery_product` VALUES (1406, '', 80, 9, 120, 152, 10);
INSERT INTO `del_delivery_product` VALUES (1407, '', 25, 9, 40, 152, 11);
INSERT INTO `del_delivery_product` VALUES (1408, '', 25, 9, 40, 152, 12);
INSERT INTO `del_delivery_product` VALUES (1409, '', 80, 9, 120, 152, 13);
INSERT INTO `del_delivery_product` VALUES (1410, '', 80, 9, 120, 152, 14);
INSERT INTO `del_delivery_product` VALUES (1411, '', 25, 9, 40, 72, 15);
INSERT INTO `del_delivery_product` VALUES (1412, '', 25, 9, 40, 72, 16);
INSERT INTO `del_delivery_product` VALUES (1413, '', 80, 9, 120, 72, 17);
INSERT INTO `del_delivery_product` VALUES (1414, '', 80, 9, 120, 72, 18);
INSERT INTO `del_delivery_product` VALUES (1415, '', 25, 9, 40, 72, 1);
INSERT INTO `del_delivery_product` VALUES (1416, '', 25, 9, 40, 72, 2);
INSERT INTO `del_delivery_product` VALUES (1417, '', 80, 9, 120, 72, 5);
INSERT INTO `del_delivery_product` VALUES (1418, '', 80, 9, 120, 72, 6);
INSERT INTO `del_delivery_product` VALUES (1419, '', 25, 9, 40, 72, 7);
INSERT INTO `del_delivery_product` VALUES (1420, '', 25, 9, 40, 72, 8);
INSERT INTO `del_delivery_product` VALUES (1421, '', 80, 9, 120, 72, 9);
INSERT INTO `del_delivery_product` VALUES (1422, '', 80, 9, 120, 72, 10);
INSERT INTO `del_delivery_product` VALUES (1423, '', 25, 9, 40, 72, 11);
INSERT INTO `del_delivery_product` VALUES (1424, '', 25, 9, 40, 72, 12);
INSERT INTO `del_delivery_product` VALUES (1425, '', 80, 9, 120, 72, 13);
INSERT INTO `del_delivery_product` VALUES (1426, '', 80, 9, 120, 72, 14);
INSERT INTO `del_delivery_product` VALUES (1427, '', 25, 9, 40, 92, 15);
INSERT INTO `del_delivery_product` VALUES (1428, '', 25, 9, 40, 92, 16);
INSERT INTO `del_delivery_product` VALUES (1429, '', 80, 9, 120, 92, 17);
INSERT INTO `del_delivery_product` VALUES (1430, '', 80, 9, 120, 92, 18);
INSERT INTO `del_delivery_product` VALUES (1431, '', 25, 9, 40, 92, 1);
INSERT INTO `del_delivery_product` VALUES (1432, '', 25, 9, 40, 92, 2);
INSERT INTO `del_delivery_product` VALUES (1433, '', 80, 9, 120, 92, 5);
INSERT INTO `del_delivery_product` VALUES (1434, '', 80, 9, 120, 92, 6);
INSERT INTO `del_delivery_product` VALUES (1435, '', 25, 9, 40, 92, 7);
INSERT INTO `del_delivery_product` VALUES (1436, '', 25, 9, 40, 92, 8);
INSERT INTO `del_delivery_product` VALUES (1437, '', 80, 9, 120, 92, 9);
INSERT INTO `del_delivery_product` VALUES (1438, '', 80, 9, 120, 92, 10);
INSERT INTO `del_delivery_product` VALUES (1439, '', 25, 9, 40, 92, 11);
INSERT INTO `del_delivery_product` VALUES (1440, '', 25, 9, 40, 92, 12);
INSERT INTO `del_delivery_product` VALUES (1441, '', 80, 9, 120, 92, 13);
INSERT INTO `del_delivery_product` VALUES (1442, '', 80, 9, 120, 92, 14);
INSERT INTO `del_delivery_product` VALUES (1443, '', 25, 9, 40, 46, 15);
INSERT INTO `del_delivery_product` VALUES (1444, '', 25, 9, 40, 46, 16);
INSERT INTO `del_delivery_product` VALUES (1445, '', 80, 9, 120, 46, 17);
INSERT INTO `del_delivery_product` VALUES (1446, '', 80, 9, 120, 46, 18);
INSERT INTO `del_delivery_product` VALUES (1447, '', 25, 9, 40, 46, 1);
INSERT INTO `del_delivery_product` VALUES (1448, '', 25, 9, 40, 46, 2);
INSERT INTO `del_delivery_product` VALUES (1449, '', 80, 9, 120, 46, 5);
INSERT INTO `del_delivery_product` VALUES (1450, '', 80, 9, 120, 46, 6);
INSERT INTO `del_delivery_product` VALUES (1451, '', 25, 9, 40, 46, 7);
INSERT INTO `del_delivery_product` VALUES (1452, '', 25, 9, 40, 46, 8);
INSERT INTO `del_delivery_product` VALUES (1453, '', 80, 9, 120, 46, 9);
INSERT INTO `del_delivery_product` VALUES (1454, '', 80, 9, 120, 46, 10);
INSERT INTO `del_delivery_product` VALUES (1455, '', 25, 9, 40, 46, 11);
INSERT INTO `del_delivery_product` VALUES (1456, '', 25, 9, 40, 46, 12);
INSERT INTO `del_delivery_product` VALUES (1457, '', 80, 9, 120, 46, 13);
INSERT INTO `del_delivery_product` VALUES (1458, '', 80, 9, 120, 46, 14);
INSERT INTO `del_delivery_product` VALUES (1459, '', 25, 9, 40, 50, 15);
INSERT INTO `del_delivery_product` VALUES (1460, '', 25, 9, 40, 50, 16);
INSERT INTO `del_delivery_product` VALUES (1461, '', 80, 9, 120, 50, 17);
INSERT INTO `del_delivery_product` VALUES (1462, '', 80, 9, 120, 50, 18);
INSERT INTO `del_delivery_product` VALUES (1463, '', 25, 9, 40, 50, 1);
INSERT INTO `del_delivery_product` VALUES (1464, '', 25, 9, 40, 50, 2);
INSERT INTO `del_delivery_product` VALUES (1465, '', 80, 9, 120, 50, 5);
INSERT INTO `del_delivery_product` VALUES (1466, '', 80, 9, 120, 50, 6);
INSERT INTO `del_delivery_product` VALUES (1467, '', 25, 9, 40, 50, 7);
INSERT INTO `del_delivery_product` VALUES (1468, '', 25, 9, 40, 50, 8);
INSERT INTO `del_delivery_product` VALUES (1469, '', 80, 9, 120, 50, 9);
INSERT INTO `del_delivery_product` VALUES (1470, '', 80, 9, 120, 50, 10);
INSERT INTO `del_delivery_product` VALUES (1471, '', 25, 9, 40, 50, 11);
INSERT INTO `del_delivery_product` VALUES (1472, '', 25, 9, 40, 50, 12);
INSERT INTO `del_delivery_product` VALUES (1473, '', 80, 9, 120, 50, 13);
INSERT INTO `del_delivery_product` VALUES (1474, '', 80, 9, 120, 50, 14);
INSERT INTO `del_delivery_product` VALUES (1475, '', 25, 9, 40, 73, 15);
INSERT INTO `del_delivery_product` VALUES (1476, '', 25, 9, 40, 73, 16);
INSERT INTO `del_delivery_product` VALUES (1477, '', 80, 9, 120, 73, 17);
INSERT INTO `del_delivery_product` VALUES (1478, '', 80, 9, 120, 73, 18);
INSERT INTO `del_delivery_product` VALUES (1479, '', 25, 9, 40, 73, 1);
INSERT INTO `del_delivery_product` VALUES (1480, '', 25, 9, 40, 73, 2);
INSERT INTO `del_delivery_product` VALUES (1481, '', 80, 9, 120, 73, 5);
INSERT INTO `del_delivery_product` VALUES (1482, '', 80, 9, 120, 73, 6);
INSERT INTO `del_delivery_product` VALUES (1483, '', 25, 9, 40, 73, 7);
INSERT INTO `del_delivery_product` VALUES (1484, '', 25, 9, 40, 73, 8);
INSERT INTO `del_delivery_product` VALUES (1485, '', 80, 9, 120, 73, 9);
INSERT INTO `del_delivery_product` VALUES (1486, '', 80, 9, 120, 73, 10);
INSERT INTO `del_delivery_product` VALUES (1487, '', 25, 9, 40, 73, 11);
INSERT INTO `del_delivery_product` VALUES (1488, '', 25, 9, 40, 73, 12);
INSERT INTO `del_delivery_product` VALUES (1489, '', 80, 9, 120, 73, 13);
INSERT INTO `del_delivery_product` VALUES (1490, '', 80, 9, 120, 73, 14);
INSERT INTO `del_delivery_product` VALUES (1491, '', 25, 9, 40, 63, 15);
INSERT INTO `del_delivery_product` VALUES (1492, '', 25, 9, 40, 63, 16);
INSERT INTO `del_delivery_product` VALUES (1493, '', 80, 9, 120, 63, 17);
INSERT INTO `del_delivery_product` VALUES (1494, '', 80, 9, 120, 63, 18);
INSERT INTO `del_delivery_product` VALUES (1495, '', 25, 9, 40, 63, 1);
INSERT INTO `del_delivery_product` VALUES (1496, '', 25, 9, 40, 63, 2);
INSERT INTO `del_delivery_product` VALUES (1497, '', 80, 9, 120, 63, 5);
INSERT INTO `del_delivery_product` VALUES (1498, '', 80, 9, 120, 63, 6);
INSERT INTO `del_delivery_product` VALUES (1499, '', 25, 9, 40, 63, 7);
INSERT INTO `del_delivery_product` VALUES (1500, '', 25, 9, 40, 63, 8);
INSERT INTO `del_delivery_product` VALUES (1501, '', 80, 9, 120, 63, 9);
INSERT INTO `del_delivery_product` VALUES (1502, '', 80, 9, 120, 63, 10);
INSERT INTO `del_delivery_product` VALUES (1503, '', 25, 9, 40, 63, 11);
INSERT INTO `del_delivery_product` VALUES (1504, '', 25, 9, 40, 63, 12);
INSERT INTO `del_delivery_product` VALUES (1505, '', 80, 9, 120, 63, 13);
INSERT INTO `del_delivery_product` VALUES (1506, '', 80, 9, 120, 63, 14);
INSERT INTO `del_delivery_product` VALUES (1507, '', 25, 9, 40, 44, 15);
INSERT INTO `del_delivery_product` VALUES (1508, '', 25, 9, 40, 44, 16);
INSERT INTO `del_delivery_product` VALUES (1509, '', 80, 9, 120, 44, 17);
INSERT INTO `del_delivery_product` VALUES (1510, '', 80, 9, 120, 44, 18);
INSERT INTO `del_delivery_product` VALUES (1511, '', 25, 9, 40, 44, 1);
INSERT INTO `del_delivery_product` VALUES (1512, '', 25, 9, 40, 44, 2);
INSERT INTO `del_delivery_product` VALUES (1513, '', 80, 9, 120, 44, 5);
INSERT INTO `del_delivery_product` VALUES (1514, '', 80, 9, 120, 44, 6);
INSERT INTO `del_delivery_product` VALUES (1515, '', 25, 9, 40, 44, 7);
INSERT INTO `del_delivery_product` VALUES (1516, '', 25, 9, 40, 44, 8);
INSERT INTO `del_delivery_product` VALUES (1517, '', 80, 9, 120, 44, 9);
INSERT INTO `del_delivery_product` VALUES (1518, '', 80, 9, 120, 44, 10);
INSERT INTO `del_delivery_product` VALUES (1519, '', 25, 9, 40, 44, 11);
INSERT INTO `del_delivery_product` VALUES (1520, '', 25, 9, 40, 44, 12);
INSERT INTO `del_delivery_product` VALUES (1521, '', 80, 9, 120, 44, 13);
INSERT INTO `del_delivery_product` VALUES (1522, '', 80, 9, 120, 44, 14);
INSERT INTO `del_delivery_product` VALUES (1523, '', 25, 9, 40, 145, 15);
INSERT INTO `del_delivery_product` VALUES (1524, '', 25, 9, 40, 145, 16);
INSERT INTO `del_delivery_product` VALUES (1525, '', 80, 9, 120, 145, 17);
INSERT INTO `del_delivery_product` VALUES (1526, '', 80, 9, 120, 145, 18);
INSERT INTO `del_delivery_product` VALUES (1527, '', 25, 9, 40, 145, 1);
INSERT INTO `del_delivery_product` VALUES (1528, '', 25, 9, 40, 145, 2);
INSERT INTO `del_delivery_product` VALUES (1529, '', 80, 9, 120, 145, 5);
INSERT INTO `del_delivery_product` VALUES (1530, '', 80, 9, 120, 145, 6);
INSERT INTO `del_delivery_product` VALUES (1531, '', 25, 9, 40, 145, 7);
INSERT INTO `del_delivery_product` VALUES (1532, '', 25, 9, 40, 145, 8);
INSERT INTO `del_delivery_product` VALUES (1533, '', 80, 9, 120, 145, 9);
INSERT INTO `del_delivery_product` VALUES (1534, '', 80, 9, 120, 145, 10);
INSERT INTO `del_delivery_product` VALUES (1535, '', 25, 9, 40, 145, 11);
INSERT INTO `del_delivery_product` VALUES (1536, '', 25, 9, 40, 145, 12);
INSERT INTO `del_delivery_product` VALUES (1537, '', 80, 9, 120, 145, 13);
INSERT INTO `del_delivery_product` VALUES (1538, '', 80, 9, 120, 145, 14);
INSERT INTO `del_delivery_product` VALUES (1539, '', 25, 9, 40, 12, 15);
INSERT INTO `del_delivery_product` VALUES (1540, '', 25, 9, 40, 12, 16);
INSERT INTO `del_delivery_product` VALUES (1541, '', 80, 9, 120, 12, 17);
INSERT INTO `del_delivery_product` VALUES (1542, '', 80, 9, 120, 12, 18);
INSERT INTO `del_delivery_product` VALUES (1543, '', 25, 9, 40, 12, 1);
INSERT INTO `del_delivery_product` VALUES (1544, '', 25, 9, 40, 12, 2);
INSERT INTO `del_delivery_product` VALUES (1545, '', 80, 9, 120, 12, 5);
INSERT INTO `del_delivery_product` VALUES (1546, '', 80, 9, 120, 12, 6);
INSERT INTO `del_delivery_product` VALUES (1547, '', 25, 9, 40, 12, 7);
INSERT INTO `del_delivery_product` VALUES (1548, '', 25, 9, 40, 12, 8);
INSERT INTO `del_delivery_product` VALUES (1549, '', 80, 9, 120, 12, 9);
INSERT INTO `del_delivery_product` VALUES (1550, '', 80, 9, 120, 12, 10);
INSERT INTO `del_delivery_product` VALUES (1551, '', 25, 9, 40, 12, 11);
INSERT INTO `del_delivery_product` VALUES (1552, '', 25, 9, 40, 12, 12);
INSERT INTO `del_delivery_product` VALUES (1553, '', 80, 9, 120, 12, 13);
INSERT INTO `del_delivery_product` VALUES (1554, '', 80, 9, 120, 12, 14);
INSERT INTO `del_delivery_product` VALUES (1555, '', 25, 9, 40, 69, 15);
INSERT INTO `del_delivery_product` VALUES (1556, '', 25, 9, 40, 69, 16);
INSERT INTO `del_delivery_product` VALUES (1557, '', 80, 9, 120, 69, 17);
INSERT INTO `del_delivery_product` VALUES (1558, '', 80, 9, 120, 69, 18);
INSERT INTO `del_delivery_product` VALUES (1559, '', 25, 9, 40, 69, 1);
INSERT INTO `del_delivery_product` VALUES (1560, '', 25, 9, 40, 69, 2);
INSERT INTO `del_delivery_product` VALUES (1561, '', 80, 9, 120, 69, 5);
INSERT INTO `del_delivery_product` VALUES (1562, '', 80, 9, 120, 69, 6);
INSERT INTO `del_delivery_product` VALUES (1563, '', 25, 9, 40, 69, 7);
INSERT INTO `del_delivery_product` VALUES (1564, '', 25, 9, 40, 69, 8);
INSERT INTO `del_delivery_product` VALUES (1565, '', 80, 9, 120, 69, 9);
INSERT INTO `del_delivery_product` VALUES (1566, '', 80, 9, 120, 69, 10);
INSERT INTO `del_delivery_product` VALUES (1567, '', 25, 9, 40, 69, 11);
INSERT INTO `del_delivery_product` VALUES (1568, '', 25, 9, 40, 69, 12);
INSERT INTO `del_delivery_product` VALUES (1569, '', 80, 9, 120, 69, 13);
INSERT INTO `del_delivery_product` VALUES (1570, '', 80, 9, 120, 69, 14);
INSERT INTO `del_delivery_product` VALUES (1571, '', 25, 9, 40, 15, 15);
INSERT INTO `del_delivery_product` VALUES (1572, '', 25, 9, 40, 15, 16);
INSERT INTO `del_delivery_product` VALUES (1573, '', 80, 9, 120, 15, 17);
INSERT INTO `del_delivery_product` VALUES (1574, '', 80, 9, 120, 15, 18);
INSERT INTO `del_delivery_product` VALUES (1575, '', 25, 9, 40, 15, 1);
INSERT INTO `del_delivery_product` VALUES (1576, '', 25, 9, 40, 15, 2);
INSERT INTO `del_delivery_product` VALUES (1577, '', 80, 9, 120, 15, 5);
INSERT INTO `del_delivery_product` VALUES (1578, '', 80, 9, 120, 15, 6);
INSERT INTO `del_delivery_product` VALUES (1579, '', 25, 9, 40, 15, 7);
INSERT INTO `del_delivery_product` VALUES (1580, '', 25, 9, 40, 15, 8);
INSERT INTO `del_delivery_product` VALUES (1581, '', 80, 9, 120, 15, 9);
INSERT INTO `del_delivery_product` VALUES (1582, '', 80, 9, 120, 15, 10);
INSERT INTO `del_delivery_product` VALUES (1583, '', 25, 9, 40, 15, 11);
INSERT INTO `del_delivery_product` VALUES (1584, '', 25, 9, 40, 15, 12);
INSERT INTO `del_delivery_product` VALUES (1585, '', 80, 9, 120, 15, 13);
INSERT INTO `del_delivery_product` VALUES (1586, '', 80, 9, 120, 15, 14);
INSERT INTO `del_delivery_product` VALUES (1587, '', 25, 9, 40, 16, 15);
INSERT INTO `del_delivery_product` VALUES (1588, '', 25, 9, 40, 16, 16);
INSERT INTO `del_delivery_product` VALUES (1589, '', 80, 9, 120, 16, 17);
INSERT INTO `del_delivery_product` VALUES (1590, '', 80, 9, 120, 16, 18);
INSERT INTO `del_delivery_product` VALUES (1591, '', 25, 9, 40, 16, 1);
INSERT INTO `del_delivery_product` VALUES (1592, '', 25, 9, 40, 16, 2);
INSERT INTO `del_delivery_product` VALUES (1593, '', 80, 9, 120, 16, 5);
INSERT INTO `del_delivery_product` VALUES (1594, '', 80, 9, 120, 16, 6);
INSERT INTO `del_delivery_product` VALUES (1595, '', 25, 9, 40, 16, 7);
INSERT INTO `del_delivery_product` VALUES (1596, '', 25, 9, 40, 16, 8);
INSERT INTO `del_delivery_product` VALUES (1597, '', 80, 9, 120, 16, 9);
INSERT INTO `del_delivery_product` VALUES (1598, '', 80, 9, 120, 16, 10);
INSERT INTO `del_delivery_product` VALUES (1599, '', 25, 9, 40, 16, 11);
INSERT INTO `del_delivery_product` VALUES (1600, '', 25, 9, 40, 16, 12);
INSERT INTO `del_delivery_product` VALUES (1601, '', 80, 9, 120, 16, 13);
INSERT INTO `del_delivery_product` VALUES (1602, '', 80, 9, 120, 16, 14);
INSERT INTO `del_delivery_product` VALUES (1603, '', 25, 9, 40, 88, 15);
INSERT INTO `del_delivery_product` VALUES (1604, '', 25, 9, 40, 88, 16);
INSERT INTO `del_delivery_product` VALUES (1605, '', 80, 9, 120, 88, 17);
INSERT INTO `del_delivery_product` VALUES (1606, '', 80, 9, 120, 88, 18);
INSERT INTO `del_delivery_product` VALUES (1607, '', 25, 9, 40, 88, 1);
INSERT INTO `del_delivery_product` VALUES (1608, '', 25, 9, 40, 88, 2);
INSERT INTO `del_delivery_product` VALUES (1609, '', 80, 9, 120, 88, 5);
INSERT INTO `del_delivery_product` VALUES (1610, '', 80, 9, 120, 88, 6);
INSERT INTO `del_delivery_product` VALUES (1611, '', 25, 9, 40, 88, 7);
INSERT INTO `del_delivery_product` VALUES (1612, '', 25, 9, 40, 88, 8);
INSERT INTO `del_delivery_product` VALUES (1613, '', 80, 9, 120, 88, 9);
INSERT INTO `del_delivery_product` VALUES (1614, '', 80, 9, 120, 88, 10);
INSERT INTO `del_delivery_product` VALUES (1615, '', 25, 9, 40, 88, 11);
INSERT INTO `del_delivery_product` VALUES (1616, '', 25, 9, 40, 88, 12);
INSERT INTO `del_delivery_product` VALUES (1617, '', 80, 9, 120, 88, 13);
INSERT INTO `del_delivery_product` VALUES (1618, '', 80, 9, 120, 88, 14);
INSERT INTO `del_delivery_product` VALUES (1619, '', 25, 9, 40, 66, 15);
INSERT INTO `del_delivery_product` VALUES (1620, '', 25, 9, 40, 66, 16);
INSERT INTO `del_delivery_product` VALUES (1621, '', 80, 9, 120, 66, 17);
INSERT INTO `del_delivery_product` VALUES (1622, '', 80, 9, 120, 66, 18);
INSERT INTO `del_delivery_product` VALUES (1623, '', 25, 9, 40, 66, 1);
INSERT INTO `del_delivery_product` VALUES (1624, '', 25, 9, 40, 66, 2);
INSERT INTO `del_delivery_product` VALUES (1625, '', 80, 9, 120, 66, 5);
INSERT INTO `del_delivery_product` VALUES (1626, '', 80, 9, 120, 66, 6);
INSERT INTO `del_delivery_product` VALUES (1627, '', 25, 9, 40, 66, 7);
INSERT INTO `del_delivery_product` VALUES (1628, '', 25, 9, 40, 66, 8);
INSERT INTO `del_delivery_product` VALUES (1629, '', 80, 9, 120, 66, 9);
INSERT INTO `del_delivery_product` VALUES (1630, '', 80, 9, 120, 66, 10);
INSERT INTO `del_delivery_product` VALUES (1631, '', 25, 9, 40, 66, 11);
INSERT INTO `del_delivery_product` VALUES (1632, '', 80, 9, 120, 66, 12);
INSERT INTO `del_delivery_product` VALUES (1633, '', 80, 9, 120, 66, 13);
INSERT INTO `del_delivery_product` VALUES (1634, '', 80, 9, 120, 66, 14);
INSERT INTO `del_delivery_product` VALUES (1635, '', 25, 9, 40, 140, 15);
INSERT INTO `del_delivery_product` VALUES (1636, '', 25, 9, 40, 140, 16);
INSERT INTO `del_delivery_product` VALUES (1637, '', 80, 9, 120, 140, 17);
INSERT INTO `del_delivery_product` VALUES (1638, '', 80, 9, 120, 140, 18);
INSERT INTO `del_delivery_product` VALUES (1639, '', 25, 9, 40, 140, 1);
INSERT INTO `del_delivery_product` VALUES (1640, '', 25, 9, 40, 140, 2);
INSERT INTO `del_delivery_product` VALUES (1641, '', 80, 9, 120, 140, 5);
INSERT INTO `del_delivery_product` VALUES (1642, '', 80, 9, 120, 140, 6);
INSERT INTO `del_delivery_product` VALUES (1643, '', 25, 9, 40, 140, 7);
INSERT INTO `del_delivery_product` VALUES (1644, '', 25, 9, 40, 140, 8);
INSERT INTO `del_delivery_product` VALUES (1645, '', 80, 9, 120, 140, 9);
INSERT INTO `del_delivery_product` VALUES (1646, '', 80, 9, 120, 140, 10);
INSERT INTO `del_delivery_product` VALUES (1647, '', 25, 9, 40, 140, 11);
INSERT INTO `del_delivery_product` VALUES (1648, '', 25, 9, 40, 140, 12);
INSERT INTO `del_delivery_product` VALUES (1649, '', 80, 9, 120, 140, 13);
INSERT INTO `del_delivery_product` VALUES (1650, '', 80, 9, 120, 140, 14);
INSERT INTO `del_delivery_product` VALUES (1651, '', 25, 9, 40, 47, 15);
INSERT INTO `del_delivery_product` VALUES (1652, '', 25, 9, 40, 47, 16);
INSERT INTO `del_delivery_product` VALUES (1653, '', 80, 9, 120, 47, 17);
INSERT INTO `del_delivery_product` VALUES (1654, '', 80, 9, 120, 47, 18);
INSERT INTO `del_delivery_product` VALUES (1655, '', 25, 9, 40, 47, 1);
INSERT INTO `del_delivery_product` VALUES (1656, '', 25, 9, 40, 47, 2);
INSERT INTO `del_delivery_product` VALUES (1657, '', 80, 9, 120, 47, 5);
INSERT INTO `del_delivery_product` VALUES (1658, '', 80, 9, 120, 47, 6);
INSERT INTO `del_delivery_product` VALUES (1659, '', 25, 9, 40, 47, 7);
INSERT INTO `del_delivery_product` VALUES (1660, '', 25, 9, 40, 47, 8);
INSERT INTO `del_delivery_product` VALUES (1661, '', 80, 9, 120, 47, 9);
INSERT INTO `del_delivery_product` VALUES (1662, '', 80, 9, 120, 47, 10);
INSERT INTO `del_delivery_product` VALUES (1663, '', 25, 9, 40, 47, 11);
INSERT INTO `del_delivery_product` VALUES (1664, '', 25, 9, 40, 47, 12);
INSERT INTO `del_delivery_product` VALUES (1665, '', 80, 9, 120, 47, 13);
INSERT INTO `del_delivery_product` VALUES (1666, '', 80, 9, 120, 47, 14);
INSERT INTO `del_delivery_product` VALUES (1667, '', 25, 9, 40, 14, 15);
INSERT INTO `del_delivery_product` VALUES (1668, '', 25, 9, 40, 14, 16);
INSERT INTO `del_delivery_product` VALUES (1669, '', 80, 9, 120, 14, 17);
INSERT INTO `del_delivery_product` VALUES (1670, '', 80, 9, 120, 14, 18);
INSERT INTO `del_delivery_product` VALUES (1671, '', 25, 9, 40, 14, 1);
INSERT INTO `del_delivery_product` VALUES (1672, '', 25, 9, 40, 14, 2);
INSERT INTO `del_delivery_product` VALUES (1673, '', 80, 9, 120, 14, 5);
INSERT INTO `del_delivery_product` VALUES (1674, '', 80, 9, 120, 14, 6);
INSERT INTO `del_delivery_product` VALUES (1675, '', 25, 9, 40, 14, 7);
INSERT INTO `del_delivery_product` VALUES (1676, '', 25, 9, 40, 14, 8);
INSERT INTO `del_delivery_product` VALUES (1677, '', 80, 9, 120, 14, 9);
INSERT INTO `del_delivery_product` VALUES (1678, '', 80, 9, 120, 14, 10);
INSERT INTO `del_delivery_product` VALUES (1679, '', 25, 9, 40, 14, 11);
INSERT INTO `del_delivery_product` VALUES (1680, '', 25, 9, 40, 14, 12);
INSERT INTO `del_delivery_product` VALUES (1681, '', 80, 9, 120, 14, 13);
INSERT INTO `del_delivery_product` VALUES (1682, '', 80, 9, 120, 14, 14);
INSERT INTO `del_delivery_product` VALUES (1683, '', 25, 9, 40, 35, 15);
INSERT INTO `del_delivery_product` VALUES (1684, '', 25, 9, 40, 35, 16);
INSERT INTO `del_delivery_product` VALUES (1685, '', 80, 9, 120, 35, 17);
INSERT INTO `del_delivery_product` VALUES (1686, '', 80, 9, 120, 35, 18);
INSERT INTO `del_delivery_product` VALUES (1687, '', 25, 9, 40, 35, 1);
INSERT INTO `del_delivery_product` VALUES (1688, '', 25, 9, 40, 35, 2);
INSERT INTO `del_delivery_product` VALUES (1689, '', 80, 9, 120, 35, 5);
INSERT INTO `del_delivery_product` VALUES (1690, '', 80, 9, 120, 35, 6);
INSERT INTO `del_delivery_product` VALUES (1691, '', 25, 9, 40, 35, 7);
INSERT INTO `del_delivery_product` VALUES (1692, '', 25, 9, 40, 35, 8);
INSERT INTO `del_delivery_product` VALUES (1693, '', 80, 9, 120, 35, 9);
INSERT INTO `del_delivery_product` VALUES (1694, '', 80, 9, 120, 35, 10);
INSERT INTO `del_delivery_product` VALUES (1695, '', 25, 9, 40, 35, 11);
INSERT INTO `del_delivery_product` VALUES (1696, '', 25, 9, 40, 35, 12);
INSERT INTO `del_delivery_product` VALUES (1697, '', 80, 9, 120, 35, 13);
INSERT INTO `del_delivery_product` VALUES (1698, '', 80, 9, 120, 35, 14);
INSERT INTO `del_delivery_product` VALUES (1699, '', 25, 9, 40, 34, 15);
INSERT INTO `del_delivery_product` VALUES (1700, '', 25, 9, 40, 34, 16);
INSERT INTO `del_delivery_product` VALUES (1701, '', 80, 9, 120, 34, 17);
INSERT INTO `del_delivery_product` VALUES (1702, '', 80, 9, 120, 34, 18);
INSERT INTO `del_delivery_product` VALUES (1703, '', 25, 9, 40, 34, 1);
INSERT INTO `del_delivery_product` VALUES (1704, '', 25, 9, 40, 34, 2);
INSERT INTO `del_delivery_product` VALUES (1705, '', 80, 9, 120, 34, 5);
INSERT INTO `del_delivery_product` VALUES (1706, '', 80, 9, 120, 34, 6);
INSERT INTO `del_delivery_product` VALUES (1707, '', 25, 9, 40, 34, 7);
INSERT INTO `del_delivery_product` VALUES (1708, '', 25, 9, 40, 34, 8);
INSERT INTO `del_delivery_product` VALUES (1709, '', 80, 9, 120, 34, 9);
INSERT INTO `del_delivery_product` VALUES (1710, '', 80, 9, 120, 34, 10);
INSERT INTO `del_delivery_product` VALUES (1711, '', 25, 9, 40, 34, 11);
INSERT INTO `del_delivery_product` VALUES (1712, '', 25, 9, 40, 34, 12);
INSERT INTO `del_delivery_product` VALUES (1713, '', 80, 9, 120, 34, 13);
INSERT INTO `del_delivery_product` VALUES (1714, '', 80, 9, 120, 34, 14);
INSERT INTO `del_delivery_product` VALUES (1715, '', 25, 9, 40, 32, 15);
INSERT INTO `del_delivery_product` VALUES (1716, '', 25, 9, 40, 32, 16);
INSERT INTO `del_delivery_product` VALUES (1717, '', 80, 9, 120, 32, 17);
INSERT INTO `del_delivery_product` VALUES (1718, '', 80, 9, 120, 32, 18);
INSERT INTO `del_delivery_product` VALUES (1719, '', 25, 9, 40, 32, 1);
INSERT INTO `del_delivery_product` VALUES (1720, '', 25, 9, 40, 32, 2);
INSERT INTO `del_delivery_product` VALUES (1721, '', 80, 9, 120, 32, 5);
INSERT INTO `del_delivery_product` VALUES (1722, '', 80, 9, 120, 32, 6);
INSERT INTO `del_delivery_product` VALUES (1723, '', 25, 9, 40, 32, 7);
INSERT INTO `del_delivery_product` VALUES (1724, '', 25, 9, 40, 32, 8);
INSERT INTO `del_delivery_product` VALUES (1725, '', 80, 9, 120, 32, 9);
INSERT INTO `del_delivery_product` VALUES (1726, '', 80, 9, 120, 32, 10);
INSERT INTO `del_delivery_product` VALUES (1727, '', 25, 9, 40, 32, 11);
INSERT INTO `del_delivery_product` VALUES (1728, '', 25, 9, 40, 32, 12);
INSERT INTO `del_delivery_product` VALUES (1729, '', 80, 9, 120, 32, 13);
INSERT INTO `del_delivery_product` VALUES (1730, '', 80, 9, 120, 32, 14);
INSERT INTO `del_delivery_product` VALUES (1731, '', 25, 9, 40, 62, 15);
INSERT INTO `del_delivery_product` VALUES (1732, '', 25, 9, 40, 62, 16);
INSERT INTO `del_delivery_product` VALUES (1733, '', 80, 9, 120, 62, 17);
INSERT INTO `del_delivery_product` VALUES (1734, '', 80, 9, 120, 62, 18);
INSERT INTO `del_delivery_product` VALUES (1735, '', 25, 9, 40, 62, 1);
INSERT INTO `del_delivery_product` VALUES (1736, '', 25, 9, 40, 62, 2);
INSERT INTO `del_delivery_product` VALUES (1737, '', 80, 9, 120, 62, 5);
INSERT INTO `del_delivery_product` VALUES (1738, '', 80, 9, 120, 62, 6);
INSERT INTO `del_delivery_product` VALUES (1739, '', 25, 9, 40, 62, 7);
INSERT INTO `del_delivery_product` VALUES (1740, '', 25, 9, 40, 62, 8);
INSERT INTO `del_delivery_product` VALUES (1741, '', 80, 9, 120, 62, 9);
INSERT INTO `del_delivery_product` VALUES (1742, '', 80, 9, 120, 62, 10);
INSERT INTO `del_delivery_product` VALUES (1743, '', 25, 9, 40, 62, 11);
INSERT INTO `del_delivery_product` VALUES (1744, '', 25, 9, 40, 62, 12);
INSERT INTO `del_delivery_product` VALUES (1745, '', 80, 9, 120, 62, 13);
INSERT INTO `del_delivery_product` VALUES (1746, '', 80, 9, 120, 62, 14);
INSERT INTO `del_delivery_product` VALUES (1747, '', 25, 9, 40, 41, 15);
INSERT INTO `del_delivery_product` VALUES (1748, '', 25, 9, 40, 41, 16);
INSERT INTO `del_delivery_product` VALUES (1749, '', 80, 9, 120, 41, 17);
INSERT INTO `del_delivery_product` VALUES (1750, '', 80, 9, 120, 41, 18);
INSERT INTO `del_delivery_product` VALUES (1751, '', 25, 9, 40, 41, 1);
INSERT INTO `del_delivery_product` VALUES (1752, '', 25, 9, 40, 41, 2);
INSERT INTO `del_delivery_product` VALUES (1753, '', 80, 9, 120, 41, 5);
INSERT INTO `del_delivery_product` VALUES (1754, '', 80, 9, 120, 41, 6);
INSERT INTO `del_delivery_product` VALUES (1755, '', 25, 9, 40, 41, 7);
INSERT INTO `del_delivery_product` VALUES (1756, '', 25, 9, 40, 41, 8);
INSERT INTO `del_delivery_product` VALUES (1757, '', 80, 9, 120, 41, 9);
INSERT INTO `del_delivery_product` VALUES (1758, '', 80, 9, 120, 41, 10);
INSERT INTO `del_delivery_product` VALUES (1759, '', 25, 9, 40, 41, 11);
INSERT INTO `del_delivery_product` VALUES (1760, '', 25, 9, 40, 41, 12);
INSERT INTO `del_delivery_product` VALUES (1761, '', 80, 9, 120, 41, 13);
INSERT INTO `del_delivery_product` VALUES (1762, '', 80, 9, 120, 41, 14);
INSERT INTO `del_delivery_product` VALUES (1763, '', 25, 9, 40, 42, 15);
INSERT INTO `del_delivery_product` VALUES (1764, '', 25, 9, 40, 42, 16);
INSERT INTO `del_delivery_product` VALUES (1765, '', 80, 9, 120, 42, 17);
INSERT INTO `del_delivery_product` VALUES (1766, '', 80, 9, 120, 42, 18);
INSERT INTO `del_delivery_product` VALUES (1767, '', 25, 9, 40, 42, 1);
INSERT INTO `del_delivery_product` VALUES (1768, '', 25, 9, 40, 42, 2);
INSERT INTO `del_delivery_product` VALUES (1769, '', 80, 9, 120, 42, 5);
INSERT INTO `del_delivery_product` VALUES (1770, '', 80, 9, 120, 42, 6);
INSERT INTO `del_delivery_product` VALUES (1771, '', 25, 9, 40, 42, 7);
INSERT INTO `del_delivery_product` VALUES (1772, '', 25, 9, 40, 42, 8);
INSERT INTO `del_delivery_product` VALUES (1773, '', 80, 9, 120, 42, 9);
INSERT INTO `del_delivery_product` VALUES (1774, '', 25, 9, 40, 42, 10);
INSERT INTO `del_delivery_product` VALUES (1775, '', 25, 9, 40, 42, 11);
INSERT INTO `del_delivery_product` VALUES (1776, '', 25, 9, 40, 42, 12);
INSERT INTO `del_delivery_product` VALUES (1777, '', 80, 9, 120, 42, 13);
INSERT INTO `del_delivery_product` VALUES (1778, '', 80, 9, 120, 42, 14);
INSERT INTO `del_delivery_product` VALUES (1779, '', 25, 9, 40, 79, 15);
INSERT INTO `del_delivery_product` VALUES (1780, '', 25, 9, 40, 79, 16);
INSERT INTO `del_delivery_product` VALUES (1781, '', 80, 9, 120, 79, 17);
INSERT INTO `del_delivery_product` VALUES (1782, '', 80, 9, 120, 79, 18);
INSERT INTO `del_delivery_product` VALUES (1783, '', 25, 9, 40, 79, 1);
INSERT INTO `del_delivery_product` VALUES (1784, '', 25, 9, 40, 79, 2);
INSERT INTO `del_delivery_product` VALUES (1785, '', 80, 9, 120, 79, 5);
INSERT INTO `del_delivery_product` VALUES (1786, '', 80, 9, 120, 79, 6);
INSERT INTO `del_delivery_product` VALUES (1787, '', 25, 9, 40, 79, 7);
INSERT INTO `del_delivery_product` VALUES (1788, '', 25, 9, 40, 79, 8);
INSERT INTO `del_delivery_product` VALUES (1789, '', 80, 9, 120, 79, 9);
INSERT INTO `del_delivery_product` VALUES (1790, '', 80, 9, 120, 79, 10);
INSERT INTO `del_delivery_product` VALUES (1791, '', 25, 9, 40, 79, 11);
INSERT INTO `del_delivery_product` VALUES (1792, '', 25, 9, 40, 79, 12);
INSERT INTO `del_delivery_product` VALUES (1793, '', 80, 9, 120, 79, 13);
INSERT INTO `del_delivery_product` VALUES (1794, '', 80, 9, 120, 79, 14);
INSERT INTO `del_delivery_product` VALUES (1795, '', 0, 3, 500, 160, 3);
INSERT INTO `del_delivery_product` VALUES (1796, '', 0, 9, 0, 160, 15);
INSERT INTO `del_delivery_product` VALUES (1797, '', 0, 9, 0, 160, 16);
INSERT INTO `del_delivery_product` VALUES (1798, '', 0, 9, 0, 160, 17);
INSERT INTO `del_delivery_product` VALUES (1799, '', 0, 9, 0, 160, 18);
INSERT INTO `del_delivery_product` VALUES (1800, '', 0, 9, 0, 160, 1);
INSERT INTO `del_delivery_product` VALUES (1801, '', 0, 9, 0, 160, 2);
INSERT INTO `del_delivery_product` VALUES (1802, '', 0, 9, 0, 160, 5);
INSERT INTO `del_delivery_product` VALUES (1803, '', 0, 9, 0, 160, 6);
INSERT INTO `del_delivery_product` VALUES (1804, '', 0, 9, 0, 160, 7);
INSERT INTO `del_delivery_product` VALUES (1805, '', 0, 9, 0, 160, 8);
INSERT INTO `del_delivery_product` VALUES (1806, '', 0, 9, 0, 160, 9);
INSERT INTO `del_delivery_product` VALUES (1807, '', 0, 9, 0, 160, 10);
INSERT INTO `del_delivery_product` VALUES (1808, '', 0, 9, 0, 160, 11);
INSERT INTO `del_delivery_product` VALUES (1809, '', 0, 9, 0, 160, 12);
INSERT INTO `del_delivery_product` VALUES (1810, '', 0, 9, 0, 160, 13);
INSERT INTO `del_delivery_product` VALUES (1811, '', 0, 9, 0, 160, 14);
INSERT INTO `del_delivery_product` VALUES (1812, '', 25, 9, 40, 80, 15);
INSERT INTO `del_delivery_product` VALUES (1813, '', 25, 9, 40, 80, 16);
INSERT INTO `del_delivery_product` VALUES (1814, '', 80, 9, 120, 80, 17);
INSERT INTO `del_delivery_product` VALUES (1815, '', 80, 9, 120, 80, 18);
INSERT INTO `del_delivery_product` VALUES (1816, '', 25, 9, 40, 80, 1);
INSERT INTO `del_delivery_product` VALUES (1817, '', 25, 9, 40, 80, 2);
INSERT INTO `del_delivery_product` VALUES (1818, '', 80, 9, 120, 80, 5);
INSERT INTO `del_delivery_product` VALUES (1819, '', 80, 9, 120, 80, 6);
INSERT INTO `del_delivery_product` VALUES (1820, '', 25, 9, 40, 80, 7);
INSERT INTO `del_delivery_product` VALUES (1821, '', 25, 9, 40, 80, 8);
INSERT INTO `del_delivery_product` VALUES (1822, '', 80, 9, 120, 80, 9);
INSERT INTO `del_delivery_product` VALUES (1823, '', 80, 9, 120, 80, 10);
INSERT INTO `del_delivery_product` VALUES (1824, '', 25, 9, 40, 80, 11);
INSERT INTO `del_delivery_product` VALUES (1825, '', 80, 9, 120, 80, 13);
INSERT INTO `del_delivery_product` VALUES (1826, '', 80, 9, 120, 80, 14);
INSERT INTO `del_delivery_product` VALUES (1827, '', 25, 9, 40, 80, 12);
INSERT INTO `del_delivery_product` VALUES (1828, '', 5500, 14, 7000, 141, 30);
INSERT INTO `del_delivery_product` VALUES (1829, '', 0, 3, 1200, 161, 3);
INSERT INTO `del_delivery_product` VALUES (1830, '', 0, 13, 1700, 161, 29);
INSERT INTO `del_delivery_product` VALUES (1831, '', 18000, 11, 20000, 163, 31);
INSERT INTO `del_delivery_product` VALUES (1832, '', 25, 9, 40, 162, 1);
INSERT INTO `del_delivery_product` VALUES (1833, '', 25, 9, 40, 163, 1);
INSERT INTO `del_delivery_product` VALUES (1834, '', 0, 9, 100, 164, 32);
INSERT INTO `del_delivery_product` VALUES (1835, '', 6900, 15, 8500, 139, 34);
INSERT INTO `del_delivery_product` VALUES (1836, '', 3500, 14, 5000, 142, 30);
INSERT INTO `del_delivery_product` VALUES (1837, '', 8500, 3, 10200, 165, 3);
INSERT INTO `del_delivery_product` VALUES (1838, '', 8500, 3, 10500, 166, 3);
INSERT INTO `del_delivery_product` VALUES (1839, '', 8500, 3, 10500, 167, 3);
INSERT INTO `del_delivery_product` VALUES (1840, '', 9500, 3, 11500, 168, 3);
INSERT INTO `del_delivery_product` VALUES (1841, '', 9000, 3, 10500, 169, 3);
INSERT INTO `del_delivery_product` VALUES (1842, '', 8000, 3, 9900, 170, 3);
INSERT INTO `del_delivery_product` VALUES (1843, '', 8500, 15, 9300, 170, 34);
INSERT INTO `del_delivery_product` VALUES (1844, '', 8900, 3, 10400, 171, 3);
INSERT INTO `del_delivery_product` VALUES (1845, '', 25, 9, 40, 171, 15);
INSERT INTO `del_delivery_product` VALUES (1846, '', 25, 9, 40, 171, 16);
INSERT INTO `del_delivery_product` VALUES (1847, '', 80, 9, 120, 171, 17);
INSERT INTO `del_delivery_product` VALUES (1848, '', 80, 9, 120, 171, 18);
INSERT INTO `del_delivery_product` VALUES (1849, '', 25, 9, 40, 171, 1);
INSERT INTO `del_delivery_product` VALUES (1850, '', 25, 9, 40, 171, 2);
INSERT INTO `del_delivery_product` VALUES (1851, '', 80, 9, 120, 171, 5);
INSERT INTO `del_delivery_product` VALUES (1852, '', 80, 9, 120, 171, 6);
INSERT INTO `del_delivery_product` VALUES (1853, '', 25, 9, 40, 171, 7);
INSERT INTO `del_delivery_product` VALUES (1854, '', 25, 9, 40, 171, 8);
INSERT INTO `del_delivery_product` VALUES (1855, '', 80, 9, 120, 171, 9);
INSERT INTO `del_delivery_product` VALUES (1856, '', 80, 9, 120, 171, 10);
INSERT INTO `del_delivery_product` VALUES (1857, '', 25, 9, 40, 171, 11);
INSERT INTO `del_delivery_product` VALUES (1858, '', 25, 9, 40, 171, 12);
INSERT INTO `del_delivery_product` VALUES (1859, '', 80, 9, 120, 171, 13);
INSERT INTO `del_delivery_product` VALUES (1860, '', 80, 9, 120, 171, 14);
INSERT INTO `del_delivery_product` VALUES (1861, '', 10575, 3, 12000, 172, 3);
INSERT INTO `del_delivery_product` VALUES (1862, '', 25, 9, 40, 172, 15);
INSERT INTO `del_delivery_product` VALUES (1863, '', 25, 9, 40, 172, 16);
INSERT INTO `del_delivery_product` VALUES (1864, '', 80, 9, 120, 172, 17);
INSERT INTO `del_delivery_product` VALUES (1865, '', 80, 9, 120, 172, 18);
INSERT INTO `del_delivery_product` VALUES (1866, '', 25, 9, 40, 172, 1);
INSERT INTO `del_delivery_product` VALUES (1867, '', 25, 9, 40, 172, 2);
INSERT INTO `del_delivery_product` VALUES (1868, '', 80, 9, 120, 172, 5);
INSERT INTO `del_delivery_product` VALUES (1869, '', 80, 9, 120, 172, 6);
INSERT INTO `del_delivery_product` VALUES (1870, '', 25, 9, 40, 172, 7);
INSERT INTO `del_delivery_product` VALUES (1871, '', 25, 9, 40, 172, 8);
INSERT INTO `del_delivery_product` VALUES (1872, '', 80, 9, 120, 172, 9);
INSERT INTO `del_delivery_product` VALUES (1873, '', 80, 9, 120, 172, 10);
INSERT INTO `del_delivery_product` VALUES (1874, '', 25, 9, 40, 172, 11);
INSERT INTO `del_delivery_product` VALUES (1875, '', 25, 9, 40, 172, 12);
INSERT INTO `del_delivery_product` VALUES (1876, '', 80, 9, 120, 172, 13);
INSERT INTO `del_delivery_product` VALUES (1877, '', 80, 9, 120, 172, 14);
INSERT INTO `del_delivery_product` VALUES (1878, '', 8675, 3, 10500, 173, 3);
INSERT INTO `del_delivery_product` VALUES (1879, '', 25, 9, 40, 173, 15);
INSERT INTO `del_delivery_product` VALUES (1880, '', 25, 9, 40, 173, 16);
INSERT INTO `del_delivery_product` VALUES (1881, '', 80, 9, 120, 173, 17);
INSERT INTO `del_delivery_product` VALUES (1882, '', 80, 9, 120, 173, 18);
INSERT INTO `del_delivery_product` VALUES (1883, '', 25, 9, 40, 173, 1);
INSERT INTO `del_delivery_product` VALUES (1884, '', 25, 9, 40, 173, 2);
INSERT INTO `del_delivery_product` VALUES (1885, '', 80, 9, 120, 173, 5);
INSERT INTO `del_delivery_product` VALUES (1886, '', 80, 9, 120, 173, 6);
INSERT INTO `del_delivery_product` VALUES (1887, '', 25, 9, 40, 173, 7);
INSERT INTO `del_delivery_product` VALUES (1888, '', 25, 9, 40, 173, 8);
INSERT INTO `del_delivery_product` VALUES (1889, '', 80, 9, 120, 173, 9);
INSERT INTO `del_delivery_product` VALUES (1890, '', 80, 9, 120, 173, 10);
INSERT INTO `del_delivery_product` VALUES (1891, '', 25, 9, 40, 173, 11);
INSERT INTO `del_delivery_product` VALUES (1892, '', 25, 9, 40, 173, 12);
INSERT INTO `del_delivery_product` VALUES (1893, '', 80, 9, 120, 173, 13);
INSERT INTO `del_delivery_product` VALUES (1894, '', 80, 9, 120, 173, 14);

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
) ENGINE = InnoDB AUTO_INCREMENT = 10 CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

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
) ENGINE = InnoDB AUTO_INCREMENT = 640 CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of del_deliveryproduct_rel
-- ----------------------------
INSERT INTO `del_deliveryproduct_rel` VALUES (638, 538, 54, 10200, 2, 20400, 0, 44, 2, 2);
INSERT INTO `del_deliveryproduct_rel` VALUES (639, 539, 113, 10200, 2, 20400, 0, 44, 0, 0);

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
) ENGINE = InnoDB AUTO_INCREMENT = 45 CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of del_warehouse
-- ----------------------------
INSERT INTO `del_warehouse` VALUES (44, 'kanat');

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
) ENGINE = InnoDB AUTO_INCREMENT = 562 CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of del_warehouse_product_rel
-- ----------------------------
INSERT INTO `del_warehouse_product_rel` VALUES (562, 96, 44, 100, '2020-06-02 16:45:20', '2020-06-02 16:45:18', 0, 7250, '2020-06-02 00:00:00', 0);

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
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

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
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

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

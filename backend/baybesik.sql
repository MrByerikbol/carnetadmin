/*
Navicat MySQL Data Transfer

Source Server         : localConnection
Source Server Version : 80011
Source Host           : localhost:3306
Source Database       : baybesik

Target Server Type    : MYSQL
Target Server Version : 80011
File Encoding         : 65001

Date: 2020-01-31 04:41:45
*/

SET FOREIGN_KEY_CHECKS=0;

-- ----------------------------
-- Table structure for banqtechcore_config
-- ----------------------------
DROP TABLE IF EXISTS `banqtechcore_config`;
CREATE TABLE `banqtechcore_config` (
  `id` int(10) unsigned NOT NULL AUTO_INCREMENT,
  `config_code` varchar(45) CHARACTER SET utf8 COLLATE utf8_unicode_ci NOT NULL,
  `config_value` varchar(45) CHARACTER SET utf8 COLLATE utf8_unicode_ci NOT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci ROW_FORMAT=COMPACT;

-- ----------------------------
-- Records of banqtechcore_config
-- ----------------------------

-- ----------------------------
-- Table structure for banqtechcore_menu
-- ----------------------------
DROP TABLE IF EXISTS `banqtechcore_menu`;
CREATE TABLE `banqtechcore_menu` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `url` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT NULL,
  `component` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT NULL,
  `icon` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT NULL,
  `datecreated` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `datemodified` timestamp NOT NULL ON UPDATE CURRENT_TIMESTAMP,
  `createduser_id` int(11) DEFAULT NULL,
  `name` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT NULL,
  `parent_id` bigint(20) DEFAULT NULL,
  `iswrapper` int(11) DEFAULT '0',
  `isbadge` int(11) DEFAULT '0',
  `title` int(11) DEFAULT '0',
  PRIMARY KEY (`id`) USING BTREE,
  KEY `banqtechcore_menu_ibfk_1` (`parent_id`) USING BTREE,
  CONSTRAINT `banqtechcore_menu_ibfk_1` FOREIGN KEY (`parent_id`) REFERENCES `banqtechcore_menu` (`id`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci ROW_FORMAT=COMPACT;

-- ----------------------------
-- Records of banqtechcore_menu
-- ----------------------------

-- ----------------------------
-- Table structure for banqtechcore_menubadge
-- ----------------------------
DROP TABLE IF EXISTS `banqtechcore_menubadge`;
CREATE TABLE `banqtechcore_menubadge` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `menu_id` bigint(20) DEFAULT NULL,
  `variant` varchar(50) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT NULL,
  `badge` varchar(50) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE KEY `menu_id` (`menu_id`) USING BTREE,
  CONSTRAINT `banqtechcore_menubadge_ibfk_1` FOREIGN KEY (`menu_id`) REFERENCES `banqtechcore_menu` (`id`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci ROW_FORMAT=COMPACT;

-- ----------------------------
-- Records of banqtechcore_menubadge
-- ----------------------------

-- ----------------------------
-- Table structure for banqtechcore_role
-- ----------------------------
DROP TABLE IF EXISTS `banqtechcore_role`;
CREATE TABLE `banqtechcore_role` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `name` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  `defination` varchar(50) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=11 DEFAULT CHARSET=utf8 ROW_FORMAT=COMPACT;

-- ----------------------------
-- Records of banqtechcore_role
-- ----------------------------
INSERT INTO `banqtechcore_role` VALUES ('6', 'ADMIN', 'Админ');
INSERT INTO `banqtechcore_role` VALUES ('7', 'DELIVERY', 'Хүргэгч');
INSERT INTO `banqtechcore_role` VALUES ('8', 'OPERATOR', 'Оператор');
INSERT INTO `banqtechcore_role` VALUES ('9', 'MANAGER', 'Хүргэлт хувиарлагч');
INSERT INTO `banqtechcore_role` VALUES ('10', 'CLIENT', 'КЛИЕНТ');

-- ----------------------------
-- Table structure for banqtechcore_rolemenurel
-- ----------------------------
DROP TABLE IF EXISTS `banqtechcore_rolemenurel`;
CREATE TABLE `banqtechcore_rolemenurel` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `role_id` bigint(20) DEFAULT NULL,
  `menu_id` int(11) DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci ROW_FORMAT=COMPACT;

-- ----------------------------
-- Records of banqtechcore_rolemenurel
-- ----------------------------

-- ----------------------------
-- Table structure for banqtechcore_user
-- ----------------------------
DROP TABLE IF EXISTS `banqtechcore_user`;
CREATE TABLE `banqtechcore_user` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `username` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT NULL,
  `password` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT NULL,
  `createduser_id` int(11) DEFAULT NULL,
  `datemodified` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `datecreated` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `majorid` int(11) DEFAULT '0',
  `phonenumber` varchar(50) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT NULL,
  `firstname` varchar(45) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT NULL,
  `lastname` varchar(45) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT NULL,
  `country` varchar(45) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT NULL,
  `branchid` bigint(20) DEFAULT NULL,
  `org_id` bigint(20) DEFAULT NULL,
  `email` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT NULL,
  `image_path` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT NULL,
  `customer_id` bigint(20) unsigned DEFAULT NULL,
  `loan_limit` double DEFAULT '0',
  `loan_balance` double DEFAULT '0',
  `last_loan_paid_date` timestamp NULL DEFAULT NULL,
  `last_loan_take_date` timestamp NULL DEFAULT NULL,
  `user_type` int(11) DEFAULT '0',
  PRIMARY KEY (`id`) USING BTREE,
  KEY `customer_fk` (`customer_id`) USING BTREE,
  CONSTRAINT `customer_fk` FOREIGN KEY (`customer_id`) REFERENCES `sys_customer` (`id`) ON DELETE SET NULL
) ENGINE=InnoDB AUTO_INCREMENT=26 DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci ROW_FORMAT=COMPACT;

-- ----------------------------
-- Records of banqtechcore_user
-- ----------------------------
INSERT INTO `banqtechcore_user` VALUES ('1', 'admin', '$2a$04$I9Q2sDc4QGGg5WNTLmsz0.fvGv3OjoZyj81PrSFyGOqMphqfS2qKu', null, '2019-08-27 14:41:29', '2019-08-27 14:41:31', '0', null, 'admin', 'admin', null, null, null, 'admin', null, null, '0', '0', null, null, '0');
INSERT INTO `banqtechcore_user` VALUES ('10', 'berikboltt@gmail.com', '$2a$10$7VdU29lbOAUwLTDohWj9..itwZq92ntlg/CwzwzFq94Ip1u8l6aO.', null, '2019-11-05 17:26:44', '2019-09-25 00:26:01', null, '88082640', 'Берикбол', 'Тимур', null, null, null, 'berikboltt@gmail.com', null, null, '0', '0', null, null, '0');
INSERT INTO `banqtechcore_user` VALUES ('12', 'emd@gmail.com', '$2a$10$kA49nDxIfcNy6M19DddkvexqklK6nsA5WkaCN5zQQsXpT43GCY7S.', null, '2019-09-25 19:43:20', '2019-09-25 12:20:37', null, '95968383', 'Pujee', 'Pujee', null, null, null, 'emd@gmail.com', null, null, '0', '0', null, null, '0');
INSERT INTO `banqtechcore_user` VALUES ('13', 'test22@yahoo.com', '$2a$10$TTEXoO2ePoK4rWVAZkCnC.97g3Chnt/4U7nRSu8I0wVqFd4SWfn6S', null, '2019-11-07 18:54:57', '2019-10-19 16:20:28', null, 't', 'f', 'f', null, null, null, 'test22@yahoo.com', null, null, '0', '0', null, null, '0');
INSERT INTO `banqtechcore_user` VALUES ('14', 'test33@gmail.com', '$2a$10$t8Lm/ExrMp6morGKutE14ObZKbMlu1RP7YaWd3VCbolqTez1T5k/q', null, '2019-11-03 16:38:37', '2019-10-19 17:27:17', null, 'fdf', 'test', 'test', null, null, null, 'test33@gmail.com', null, null, '0', '0', null, null, '0');
INSERT INTO `banqtechcore_user` VALUES ('15', 'delivery@gmail.com', '$2a$10$q8SYVucfJv4cdC1iYICGoOaxGzDzok4iz8B.md.2FVg.pBS1b.Fkm', null, '2019-10-29 12:48:46', '2019-10-29 12:48:46', null, '44444', 'delivery', 'delivery', null, null, null, 'delivery@gmail.com', null, null, '0', '0', null, null, '0');
INSERT INTO `banqtechcore_user` VALUES ('16', 'testuser@gmail.com', '$2a$10$FluKPyKsx2WKMfJZHnY5k.qNUETHtrmUsm6t.6Rj3xlbkfvOP5xFi', null, '2019-11-03 15:00:03', '2019-11-03 15:00:03', null, 'testuser', 'testuser', 'testuser', null, null, null, 'testuser@gmail.com', null, null, '0', '0', null, null, '0');
INSERT INTO `banqtechcore_user` VALUES ('17', 'kanat@gmail.com', '$2a$10$eYql5k.5VN6MpXPGBaYpbOqaNnRAnpi2eYkP2nmsewOr5LILPjIfm', null, '2019-12-12 23:55:12', '2019-12-12 23:55:12', null, '88118562', 'Kanat', 'Unurkhaan', null, null, null, 'kanat@gmail.com', null, null, '0', '0', null, null, '0');
INSERT INTO `banqtechcore_user` VALUES ('18', 'bek@gmail.com', '$2a$10$za8BzIc3xeOcSdV8g59PGu6map/fmFCn3vTJ3e4D5jojnbZ/1lzSy', null, '2019-12-12 23:55:42', '2019-12-12 23:55:42', null, '88082640', 'Byerikbol', 'Timur', null, null, null, 'bek@gmail.com', null, null, '0', '0', null, null, '0');
INSERT INTO `banqtechcore_user` VALUES ('19', 'nurka@gmail.com', '$2a$10$C.MjWHEzUArC1IT5eSRZ/Oku16AsMBx570sUEhLdA2FOS/zmd9ZK2', null, '2019-12-13 00:42:08', '2019-12-13 00:42:08', null, '8808555', 'Nurka', 'Unurkhan', null, null, null, 'nurka@gmail.com', null, null, '0', '0', null, null, '0');
INSERT INTO `banqtechcore_user` VALUES ('20', 'berikjan@gmail.com', '$2a$10$LI6nzydzWUkbYgPhY33VkeE4siZchneX61wxLlOTNAM3AzRkT1Mu.', null, '2019-12-13 00:42:44', '2019-12-13 00:42:44', null, '123456', 'Berikjam', 'Bekuovog', null, null, null, 'berikjan@gmail.com', null, null, '0', '0', null, null, '0');
INSERT INTO `banqtechcore_user` VALUES ('21', 'em0d@gmail.com', '$2a$10$Ax.6Q/a8l64Mxz5cKQI.b.5C8T0FbbOp8YByXY6gsbviKLaEPNY7u', null, '2019-12-24 19:00:00', '2019-12-24 19:00:00', null, 'eeee', 'e', 'e', null, null, null, 'em0d@gmail.com', null, null, '0', '0', null, null, '0');
INSERT INTO `banqtechcore_user` VALUES ('22', 'r@g.com', '$2a$10$amOo6l5jt7oNN/U9Nx/tcOA/yE.3daf4RJxUctVDc/w29rs0eB8VS', null, '2019-12-24 19:24:03', '2019-12-24 19:08:11', null, 'rr', 'rrr', 'zaival sol', null, null, null, 'r@g.com', null, null, '0', '0', null, null, '1');
INSERT INTO `banqtechcore_user` VALUES ('23', 'nurjan@gmail.com', '$2a$10$vnZcJT2Ge3obKSk8T30pt.lMIUwGvVFas.7jQBjO03Y21jWeD6MH.', null, '2019-12-24 19:43:48', '2019-12-24 19:31:50', null, '88082640', 'Нуржан', 'Өнерхан', null, null, null, 'nurjan@gmail.com', null, null, '5000', '0', null, null, '1');
INSERT INTO `banqtechcore_user` VALUES ('24', 'berikbolttt@gmai.com', '$2a$10$kvrGendkKm98.KTSVBYXleRS/yezY/H9xSVFxll8gVaYaZcjkQqvW', null, '2019-12-24 19:47:38', '2019-12-24 19:47:38', null, '88082640', 'Timur', 'Byerikbol Client', null, null, null, 'berikbolttt@gmai.com', null, null, '5000', '0', null, null, '1');
INSERT INTO `banqtechcore_user` VALUES ('25', 'daulet@gmail.com', '$2a$10$md1RtpxjJd.RKzGIEzPM3ut.o3OpY3pY0gT1Phr0g2CN12s9XWcMK', null, '2020-01-16 21:58:14', '2019-12-25 21:42:13', null, '87768423016', 'Даулет', 'Даулет', null, null, null, 'daulet@gmail.com', null, null, '10000', '0', null, null, '1');

-- ----------------------------
-- Table structure for banqtechcore_userrolerel
-- ----------------------------
DROP TABLE IF EXISTS `banqtechcore_userrolerel`;
CREATE TABLE `banqtechcore_userrolerel` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `role_id` bigint(20) DEFAULT NULL,
  `user_id` bigint(20) DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=71 DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci ROW_FORMAT=COMPACT;

-- ----------------------------
-- Records of banqtechcore_userrolerel
-- ----------------------------
INSERT INTO `banqtechcore_userrolerel` VALUES ('27', '6', '1');
INSERT INTO `banqtechcore_userrolerel` VALUES ('29', '6', '3');
INSERT INTO `banqtechcore_userrolerel` VALUES ('30', '6', '4');
INSERT INTO `banqtechcore_userrolerel` VALUES ('31', '6', '5');
INSERT INTO `banqtechcore_userrolerel` VALUES ('32', '6', '6');
INSERT INTO `banqtechcore_userrolerel` VALUES ('33', '6', '7');
INSERT INTO `banqtechcore_userrolerel` VALUES ('34', '6', '8');
INSERT INTO `banqtechcore_userrolerel` VALUES ('38', '6', '9');
INSERT INTO `banqtechcore_userrolerel` VALUES ('39', '7', '2');
INSERT INTO `banqtechcore_userrolerel` VALUES ('41', '7', '11');
INSERT INTO `banqtechcore_userrolerel` VALUES ('45', '7', '12');
INSERT INTO `banqtechcore_userrolerel` VALUES ('51', '7', '15');
INSERT INTO `banqtechcore_userrolerel` VALUES ('54', '7', '16');
INSERT INTO `banqtechcore_userrolerel` VALUES ('55', '8', '14');
INSERT INTO `banqtechcore_userrolerel` VALUES ('56', '7', '10');
INSERT INTO `banqtechcore_userrolerel` VALUES ('57', '7', '13');
INSERT INTO `banqtechcore_userrolerel` VALUES ('58', '7', '17');
INSERT INTO `banqtechcore_userrolerel` VALUES ('59', '8', '18');
INSERT INTO `banqtechcore_userrolerel` VALUES ('60', '7', '19');
INSERT INTO `banqtechcore_userrolerel` VALUES ('61', '8', '20');
INSERT INTO `banqtechcore_userrolerel` VALUES ('62', '10', '21');
INSERT INTO `banqtechcore_userrolerel` VALUES ('65', '10', '22');
INSERT INTO `banqtechcore_userrolerel` VALUES ('67', '10', '23');
INSERT INTO `banqtechcore_userrolerel` VALUES ('68', '10', '24');
INSERT INTO `banqtechcore_userrolerel` VALUES ('70', '10', '25');

-- ----------------------------
-- Table structure for bay_counting
-- ----------------------------
DROP TABLE IF EXISTS `bay_counting`;
CREATE TABLE `bay_counting` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `table_name` varchar(50) COLLATE utf8_unicode_ci DEFAULT NULL,
  `count_result` bigint(20) DEFAULT '0',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci;

-- ----------------------------
-- Records of bay_counting
-- ----------------------------
INSERT INTO `bay_counting` VALUES ('1', 'warehouse_product_rel', '0');

-- ----------------------------
-- Table structure for bay_delproduct_rel_detail
-- ----------------------------
DROP TABLE IF EXISTS `bay_delproduct_rel_detail`;
CREATE TABLE `bay_delproduct_rel_detail` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `rel_id` bigint(20) DEFAULT NULL,
  `product_id` bigint(20) DEFAULT NULL,
  `product_count` int(11) DEFAULT '0',
  `product_price` double DEFAULT '0',
  `total_price` double DEFAULT '0',
  `created_date` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  `modi_date` timestamp NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `user_id` bigint(20) DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `product_id` (`product_id`),
  KEY `rel_id` (`rel_id`),
  CONSTRAINT `bay_delproduct_rel_detail_ibfk_1` FOREIGN KEY (`product_id`) REFERENCES `del_delivery_product` (`id`) ON DELETE CASCADE,
  CONSTRAINT `bay_delproduct_rel_detail_ibfk_2` FOREIGN KEY (`rel_id`) REFERENCES `del_deliveryproduct_rel` (`id`) ON DELETE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=16 DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci;

-- ----------------------------
-- Records of bay_delproduct_rel_detail
-- ----------------------------

-- ----------------------------
-- Table structure for bay_organization
-- ----------------------------
DROP TABLE IF EXISTS `bay_organization`;
CREATE TABLE `bay_organization` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `org_name` varchar(250) COLLATE utf8_unicode_ci DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci;

-- ----------------------------
-- Records of bay_organization
-- ----------------------------

-- ----------------------------
-- Table structure for bay_product_category
-- ----------------------------
DROP TABLE IF EXISTS `bay_product_category`;
CREATE TABLE `bay_product_category` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `created_date` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  `modi_date` timestamp NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `cat_name` varchar(250) COLLATE utf8_unicode_ci DEFAULT '',
  `user_id` bigint(20) DEFAULT NULL,
  `update_user_id` bigint(20) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=12 DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci;

-- ----------------------------
-- Records of bay_product_category
-- ----------------------------
INSERT INTO `bay_product_category` VALUES ('2', '2019-12-09 17:44:37', '2019-12-09 18:07:38', 'Дсп', null, null);
INSERT INTO `bay_product_category` VALUES ('3', '2019-12-09 18:05:39', '2019-12-09 18:07:21', 'Лдсп', null, null);
INSERT INTO `bay_product_category` VALUES ('4', '2019-12-09 18:06:02', '2019-12-09 18:07:49', 'Хдф', null, null);
INSERT INTO `bay_product_category` VALUES ('5', '2019-12-09 18:06:09', '2019-12-09 18:08:34', 'Столешинца', null, null);
INSERT INTO `bay_product_category` VALUES ('6', '2019-12-09 18:06:19', '2019-12-09 18:08:02', 'Двп', null, null);
INSERT INTO `bay_product_category` VALUES ('9', '2019-12-16 22:30:00', '2019-12-24 20:05:43', 'PVH', '1', '0');
INSERT INTO `bay_product_category` VALUES ('10', '2020-01-27 20:27:56', '2020-01-27 20:27:56', 'shine baraanii turul', '1', '0');
INSERT INTO `bay_product_category` VALUES ('11', '2020-01-27 20:48:14', '2020-01-27 20:48:14', 'akril', '1', '0');

-- ----------------------------
-- Table structure for bay_product_color
-- ----------------------------
DROP TABLE IF EXISTS `bay_product_color`;
CREATE TABLE `bay_product_color` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `color_name` varchar(250) COLLATE utf8_unicode_ci DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=138 DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci;

-- ----------------------------
-- Records of bay_product_color
-- ----------------------------
INSERT INTO `bay_product_color` VALUES ('4', 'Ирис');
INSERT INTO `bay_product_color` VALUES ('5', 'Ольха');
INSERT INTO `bay_product_color` VALUES ('6', 'Вишня оксфорд');
INSERT INTO `bay_product_color` VALUES ('7', 'Дуб Вотан');
INSERT INTO `bay_product_color` VALUES ('8', 'Дуб честерфилд темный');
INSERT INTO `bay_product_color` VALUES ('9', 'Винтерберг');
INSERT INTO `bay_product_color` VALUES ('10', 'Пальмира');
INSERT INTO `bay_product_color` VALUES ('11', 'Бодега Белый глянец');
INSERT INTO `bay_product_color` VALUES ('12', 'Сосна Средиземноморская ');
INSERT INTO `bay_product_color` VALUES ('13', 'Дуб Бунратти');
INSERT INTO `bay_product_color` VALUES ('14', 'Шинон');
INSERT INTO `bay_product_color` VALUES ('15', 'Трансильвания светлая');
INSERT INTO `bay_product_color` VALUES ('16', 'Трансильвания темная');
INSERT INTO `bay_product_color` VALUES ('17', 'Индиан Эбони светлый');
INSERT INTO `bay_product_color` VALUES ('18', 'Дуб честерфилд светлый');
INSERT INTO `bay_product_color` VALUES ('19', 'Орех Итальянский');
INSERT INTO `bay_product_color` VALUES ('20', 'Дуб сонома темный');
INSERT INTO `bay_product_color` VALUES ('21', 'Дуб сонома светлый');
INSERT INTO `bay_product_color` VALUES ('22', 'Орех ноче экко');
INSERT INTO `bay_product_color` VALUES ('23', 'Дуб млечный ');
INSERT INTO `bay_product_color` VALUES ('24', 'Бодега темный');
INSERT INTO `bay_product_color` VALUES ('25', 'Индиан Эбони темный');
INSERT INTO `bay_product_color` VALUES ('26', 'Бодега светлый');
INSERT INTO `bay_product_color` VALUES ('27', 'Бодега белый');
INSERT INTO `bay_product_color` VALUES ('28', 'Желтый');
INSERT INTO `bay_product_color` VALUES ('29', 'Антрацит');
INSERT INTO `bay_product_color` VALUES ('30', 'Бетон Пайн светлый');
INSERT INTO `bay_product_color` VALUES ('31', 'Бетон Пайн темный');
INSERT INTO `bay_product_color` VALUES ('32', 'Ясень Анкор темный');
INSERT INTO `bay_product_color` VALUES ('33', 'Зеленый');
INSERT INTO `bay_product_color` VALUES ('34', 'Ясень Анкор светлый');
INSERT INTO `bay_product_color` VALUES ('35', 'Ясень Анкор белый');
INSERT INTO `bay_product_color` VALUES ('36', 'Крем ');
INSERT INTO `bay_product_color` VALUES ('37', 'Алюминий ');
INSERT INTO `bay_product_color` VALUES ('38', 'Лайм ');
INSERT INTO `bay_product_color` VALUES ('39', 'Белый глянец');
INSERT INTO `bay_product_color` VALUES ('40', 'Венге Цаво');
INSERT INTO `bay_product_color` VALUES ('41', 'Ясень Шимо светлый');
INSERT INTO `bay_product_color` VALUES ('42', 'Ясень Шимо темный');
INSERT INTO `bay_product_color` VALUES ('43', 'Дуб дымчатый');
INSERT INTO `bay_product_color` VALUES ('44', 'Сосна Выбеленная ');
INSERT INTO `bay_product_color` VALUES ('45', 'Дезира белый');
INSERT INTO `bay_product_color` VALUES ('46', 'Ройал светлый');
INSERT INTO `bay_product_color` VALUES ('47', 'Черный цветочный');
INSERT INTO `bay_product_color` VALUES ('48', 'Белый цветочный');
INSERT INTO `bay_product_color` VALUES ('49', 'Дуб Белый (Шпон)');
INSERT INTO `bay_product_color` VALUES ('50', 'Ройал темный');
INSERT INTO `bay_product_color` VALUES ('51', 'Дезира светлый');
INSERT INTO `bay_product_color` VALUES ('52', 'Дезира темный');
INSERT INTO `bay_product_color` VALUES ('53', 'Кедр светлый');
INSERT INTO `bay_product_color` VALUES ('54', 'Кедр темный');
INSERT INTO `bay_product_color` VALUES ('55', 'Кедр Шоколадный');
INSERT INTO `bay_product_color` VALUES ('56', 'Дуб белый (текстурный)');
INSERT INTO `bay_product_color` VALUES ('57', 'Черный молет');
INSERT INTO `bay_product_color` VALUES ('58', 'Дуб Каньон Монумент темный');
INSERT INTO `bay_product_color` VALUES ('59', 'Дуб Каньон Монумент светлый');
INSERT INTO `bay_product_color` VALUES ('60', 'Неон Черный глянец');
INSERT INTO `bay_product_color` VALUES ('61', 'Пепель (Серий)');
INSERT INTO `bay_product_color` VALUES ('62', 'Ясень Рибейра Темный');
INSERT INTO `bay_product_color` VALUES ('63', 'Синий');
INSERT INTO `bay_product_color` VALUES ('64', 'Катхульт');
INSERT INTO `bay_product_color` VALUES ('65', 'Арабика');
INSERT INTO `bay_product_color` VALUES ('66', 'Неон Белый');
INSERT INTO `bay_product_color` VALUES ('67', 'Королевский Синий');
INSERT INTO `bay_product_color` VALUES ('68', 'Крем Цветочный');
INSERT INTO `bay_product_color` VALUES ('69', 'Титан');
INSERT INTO `bay_product_color` VALUES ('70', 'Бирюзовый');
INSERT INTO `bay_product_color` VALUES ('71', 'Красный');
INSERT INTO `bay_product_color` VALUES ('72', 'Розовый');
INSERT INTO `bay_product_color` VALUES ('73', 'Салатовый');
INSERT INTO `bay_product_color` VALUES ('74', 'Ледяное дерево');
INSERT INTO `bay_product_color` VALUES ('75', 'Дуб Юкон');
INSERT INTO `bay_product_color` VALUES ('76', 'Капучино (Азия мебель)');
INSERT INTO `bay_product_color` VALUES ('77', 'Выбелленое дерево');
INSERT INTO `bay_product_color` VALUES ('78', 'Крем глянец');
INSERT INTO `bay_product_color` VALUES ('79', 'Ясмунд');
INSERT INTO `bay_product_color` VALUES ('80', 'Белый молет');
INSERT INTO `bay_product_color` VALUES ('81', 'Каньон песчаный');
INSERT INTO `bay_product_color` VALUES ('82', 'Дуб Солсбери');
INSERT INTO `bay_product_color` VALUES ('83', 'ДСП');
INSERT INTO `bay_product_color` VALUES ('84', 'ДСП (проклодка)');
INSERT INTO `bay_product_color` VALUES ('85', 'Махагон');
INSERT INTO `bay_product_color` VALUES ('86', 'Белый гладки');
INSERT INTO `bay_product_color` VALUES ('87', 'Орех Балтимор');
INSERT INTO `bay_product_color` VALUES ('88', 'Фиолетовый');
INSERT INTO `bay_product_color` VALUES ('89', 'Клен Танзай');
INSERT INTO `bay_product_color` VALUES ('90', 'Неополис');
INSERT INTO `bay_product_color` VALUES ('91', 'Платина');
INSERT INTO `bay_product_color` VALUES ('92', 'Розовый Жемчуг');
INSERT INTO `bay_product_color` VALUES ('93', 'Белый молет 1x19 (примой)');
INSERT INTO `bay_product_color` VALUES ('94', 'Белый молет 1x36 (примой)');
INSERT INTO `bay_product_color` VALUES ('95', 'Белый 1x19 (оволный)');
INSERT INTO `bay_product_color` VALUES ('96', 'Кейптаун');
INSERT INTO `bay_product_color` VALUES ('97', 'Манго');
INSERT INTO `bay_product_color` VALUES ('98', 'Венге светлый');
INSERT INTO `bay_product_color` VALUES ('134', 'саарал');
INSERT INTO `bay_product_color` VALUES ('135', 'shine ungu');
INSERT INTO `bay_product_color` VALUES ('136', 'Бор');
INSERT INTO `bay_product_color` VALUES ('137', 'saaral');

-- ----------------------------
-- Table structure for bay_product_measure
-- ----------------------------
DROP TABLE IF EXISTS `bay_product_measure`;
CREATE TABLE `bay_product_measure` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `measure_name` varchar(250) COLLATE utf8_unicode_ci DEFAULT NULL,
  `cat_id` bigint(20) DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `cat_id` (`cat_id`),
  CONSTRAINT `bay_product_measure_ibfk_1` FOREIGN KEY (`cat_id`) REFERENCES `bay_product_category` (`id`) ON DELETE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=24 DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci;

-- ----------------------------
-- Records of bay_product_measure
-- ----------------------------
INSERT INTO `bay_product_measure` VALUES ('1', '1x19', '9');
INSERT INTO `bay_product_measure` VALUES ('2', '1x22', '9');
INSERT INTO `bay_product_measure` VALUES ('3', '2750x1830', '3');
INSERT INTO `bay_product_measure` VALUES ('5', '1x36', '9');
INSERT INTO `bay_product_measure` VALUES ('6', '1x42', '9');
INSERT INTO `bay_product_measure` VALUES ('7', '1.5x19', '9');
INSERT INTO `bay_product_measure` VALUES ('8', '1.5x22', '9');
INSERT INTO `bay_product_measure` VALUES ('9', '1.5x36', '9');
INSERT INTO `bay_product_measure` VALUES ('10', '1.5x42', '9');
INSERT INTO `bay_product_measure` VALUES ('11', '2x19', '9');
INSERT INTO `bay_product_measure` VALUES ('12', '2x22', '9');
INSERT INTO `bay_product_measure` VALUES ('13', '2x36', '9');
INSERT INTO `bay_product_measure` VALUES ('14', '2x42', '9');
INSERT INTO `bay_product_measure` VALUES ('15', '0.8x19', '9');
INSERT INTO `bay_product_measure` VALUES ('16', '0.8x22', '9');
INSERT INTO `bay_product_measure` VALUES ('17', '0.8x36', '9');
INSERT INTO `bay_product_measure` VALUES ('18', '0.8x42', '9');
INSERT INTO `bay_product_measure` VALUES ('19', '2500x1830', '3');
INSERT INTO `bay_product_measure` VALUES ('22', '2x45', '9');
INSERT INTO `bay_product_measure` VALUES ('23', '2410x1210', '3');

-- ----------------------------
-- Table structure for bay_user_loan
-- ----------------------------
DROP TABLE IF EXISTS `bay_user_loan`;
CREATE TABLE `bay_user_loan` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `is_comp` int(11) DEFAULT '0',
  `loan_price` double DEFAULT '0',
  `del_id` bigint(20) DEFAULT NULL,
  `user_id` bigint(20) DEFAULT NULL,
  `description` varchar(250) COLLATE utf8_unicode_ci DEFAULT NULL,
  `created_date` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  `modi_date` timestamp NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `loan_accept_user_id` bigint(20) DEFAULT NULL,
  `comp_date` timestamp NULL DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `user_id` (`user_id`),
  KEY `del_id` (`del_id`),
  CONSTRAINT `bay_user_loan_ibfk_1` FOREIGN KEY (`user_id`) REFERENCES `banqtechcore_user` (`id`) ON DELETE CASCADE,
  CONSTRAINT `bay_user_loan_ibfk_2` FOREIGN KEY (`del_id`) REFERENCES `del_delivery` (`id`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci;

-- ----------------------------
-- Records of bay_user_loan
-- ----------------------------

-- ----------------------------
-- Table structure for bay_user_loan_out
-- ----------------------------
DROP TABLE IF EXISTS `bay_user_loan_out`;
CREATE TABLE `bay_user_loan_out` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `is_comp` int(11) DEFAULT '0',
  `loan_price` double DEFAULT '0',
  `del_id` bigint(20) DEFAULT NULL,
  `user_id` bigint(20) DEFAULT NULL,
  `description` varchar(250) COLLATE utf8_unicode_ci DEFAULT NULL,
  `created_date` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  `modi_date` timestamp NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `loan_accept_user_id` bigint(20) DEFAULT NULL,
  `comp_date` timestamp NULL DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `user_id` (`user_id`),
  KEY `del_id` (`del_id`)
) ENGINE=InnoDB AUTO_INCREMENT=178 DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci;

-- ----------------------------
-- Records of bay_user_loan_out
-- ----------------------------
INSERT INTO `bay_user_loan_out` VALUES ('131', '0', '900', null, '25', 'fff', '2020-01-16 21:24:54', '2020-01-16 21:24:54', '1', null);
INSERT INTO `bay_user_loan_out` VALUES ('132', '0', '100', null, '25', 'ene bol busgui chinii zurag ', '2020-01-16 21:25:29', '2020-01-16 21:25:29', '1', null);
INSERT INTO `bay_user_loan_out` VALUES ('133', '0', '400', null, '25', 'sain bn shde ', '2020-01-16 21:32:13', '2020-01-16 21:32:13', '1', null);
INSERT INTO `bay_user_loan_out` VALUES ('134', '0', '400', null, '25', 'sain bn shde ', '2020-01-16 21:33:17', '2020-01-16 21:33:17', '1', null);
INSERT INTO `bay_user_loan_out` VALUES ('135', '0', '100', null, '25', 'dd', '2020-01-16 21:58:14', '2020-01-16 21:58:14', '1', null);
INSERT INTO `bay_user_loan_out` VALUES ('136', '0', '0', null, '25', 'system', '2020-01-16 22:37:49', '2020-01-16 22:37:49', '1', null);
INSERT INTO `bay_user_loan_out` VALUES ('137', '0', '0', null, '25', 'system', '2020-01-16 22:38:18', '2020-01-16 22:38:18', '1', null);
INSERT INTO `bay_user_loan_out` VALUES ('138', '0', '0', null, '25', 'system', '2020-01-16 22:41:08', '2020-01-16 22:41:08', '1', null);
INSERT INTO `bay_user_loan_out` VALUES ('139', '0', '0', null, '25', 'system', '2020-01-16 22:42:37', '2020-01-16 22:42:37', '1', null);
INSERT INTO `bay_user_loan_out` VALUES ('140', '0', '0', null, '25', 'system', '2020-01-16 22:45:18', '2020-01-16 22:45:18', '1', null);
INSERT INTO `bay_user_loan_out` VALUES ('141', '0', '0', null, '25', 'system', '2020-01-16 22:53:43', '2020-01-16 22:53:43', '1', null);
INSERT INTO `bay_user_loan_out` VALUES ('142', '0', '0', null, '25', 'system', '2020-01-16 22:54:46', '2020-01-16 22:54:46', '1', null);
INSERT INTO `bay_user_loan_out` VALUES ('143', '0', '0', null, '25', 'system', '2020-01-16 23:02:01', '2020-01-16 23:02:01', '1', null);
INSERT INTO `bay_user_loan_out` VALUES ('144', '0', '0', null, '25', 'system', '2020-01-16 23:14:13', '2020-01-16 23:14:13', '1', null);
INSERT INTO `bay_user_loan_out` VALUES ('145', '0', '0', null, '25', 'system', '2020-01-16 23:22:52', '2020-01-16 23:22:52', '1', null);
INSERT INTO `bay_user_loan_out` VALUES ('146', '0', '0', null, '25', 'system', '2020-01-16 23:24:27', '2020-01-16 23:24:27', '1', null);
INSERT INTO `bay_user_loan_out` VALUES ('147', '0', '0', null, '25', 'system', '2020-01-17 15:30:14', '2020-01-17 15:30:14', '1', null);
INSERT INTO `bay_user_loan_out` VALUES ('148', '0', '0', null, '25', 'system', '2020-01-17 15:34:16', '2020-01-17 15:34:16', '1', null);
INSERT INTO `bay_user_loan_out` VALUES ('149', '0', '0', null, '25', 'system', '2020-01-17 15:36:06', '2020-01-17 15:36:06', '1', null);
INSERT INTO `bay_user_loan_out` VALUES ('150', '0', '0', null, '25', 'system', '2020-01-17 15:37:45', '2020-01-17 15:37:45', '1', null);
INSERT INTO `bay_user_loan_out` VALUES ('151', '0', '0', null, '25', 'system', '2020-01-17 15:38:50', '2020-01-17 15:38:50', '1', null);
INSERT INTO `bay_user_loan_out` VALUES ('152', '0', '0', null, '25', 'system', '2020-01-17 15:40:47', '2020-01-17 15:40:47', '1', null);
INSERT INTO `bay_user_loan_out` VALUES ('153', '0', '0', null, '25', 'system', '2020-01-17 15:48:31', '2020-01-17 15:48:31', '1', null);
INSERT INTO `bay_user_loan_out` VALUES ('154', '0', '0', null, '25', 'system', '2020-01-17 15:49:20', '2020-01-17 15:49:20', '1', null);
INSERT INTO `bay_user_loan_out` VALUES ('155', '0', '0', null, '25', 'system', '2020-01-17 15:49:48', '2020-01-17 15:49:48', '1', null);
INSERT INTO `bay_user_loan_out` VALUES ('156', '0', '0', null, '25', 'system', '2020-01-17 15:50:09', '2020-01-17 15:50:09', '1', null);
INSERT INTO `bay_user_loan_out` VALUES ('157', '0', '0', null, '25', 'system', '2020-01-17 15:51:26', '2020-01-17 15:51:26', '1', null);
INSERT INTO `bay_user_loan_out` VALUES ('158', '0', '0', null, '25', 'system', '2020-01-17 16:19:42', '2020-01-17 16:19:42', '1', null);
INSERT INTO `bay_user_loan_out` VALUES ('159', '0', '0', null, '23', 'system', '2020-01-17 16:42:54', '2020-01-17 16:42:54', '1', null);
INSERT INTO `bay_user_loan_out` VALUES ('160', '0', '0', null, '25', 'system', '2020-01-17 16:43:57', '2020-01-17 16:43:57', '1', null);
INSERT INTO `bay_user_loan_out` VALUES ('161', '0', '0', null, '22', 'system', '2020-01-18 23:16:21', '2020-01-18 23:16:21', '1', null);
INSERT INTO `bay_user_loan_out` VALUES ('162', '0', '0', null, '24', 'system', '2020-01-19 15:30:56', '2020-01-19 15:30:56', '1', null);
INSERT INTO `bay_user_loan_out` VALUES ('163', '0', '0', null, '24', 'system', '2020-01-19 15:33:01', '2020-01-19 15:33:01', '1', null);
INSERT INTO `bay_user_loan_out` VALUES ('164', '0', '0', null, '24', 'system', '2020-01-19 15:37:44', '2020-01-19 15:37:44', '1', null);
INSERT INTO `bay_user_loan_out` VALUES ('165', '0', '0', null, '24', 'system', '2020-01-19 15:40:19', '2020-01-19 15:40:19', '1', null);
INSERT INTO `bay_user_loan_out` VALUES ('166', '0', '0', null, '25', 'system', '2020-01-19 15:43:39', '2020-01-19 15:43:39', '1', null);
INSERT INTO `bay_user_loan_out` VALUES ('167', '0', '0', null, '24', 'system', '2020-01-19 15:46:21', '2020-01-19 15:46:21', '1', null);
INSERT INTO `bay_user_loan_out` VALUES ('168', '0', '0', null, '22', 'system', '2020-01-19 15:47:47', '2020-01-19 15:47:47', '1', null);
INSERT INTO `bay_user_loan_out` VALUES ('169', '0', '0', null, '24', 'system', '2020-01-19 15:48:08', '2020-01-19 15:48:08', '1', null);
INSERT INTO `bay_user_loan_out` VALUES ('170', '0', '0', null, '24', 'system', '2020-01-19 15:54:30', '2020-01-19 15:54:30', '1', null);
INSERT INTO `bay_user_loan_out` VALUES ('171', '0', '0', null, '24', 'system', '2020-01-19 21:44:14', '2020-01-19 21:44:14', '1', null);
INSERT INTO `bay_user_loan_out` VALUES ('172', '0', '0', null, '25', 'system', '2020-01-19 21:45:48', '2020-01-19 21:45:48', '1', null);
INSERT INTO `bay_user_loan_out` VALUES ('173', '0', '0', null, '25', 'system', '2020-01-19 23:09:56', '2020-01-19 23:09:56', '1', null);
INSERT INTO `bay_user_loan_out` VALUES ('174', '0', '0', null, '24', 'system', '2020-01-19 23:10:46', '2020-01-19 23:10:46', '1', null);
INSERT INTO `bay_user_loan_out` VALUES ('175', '0', '0', null, '24', 'system', '2020-01-19 23:33:45', '2020-01-19 23:33:45', '1', null);
INSERT INTO `bay_user_loan_out` VALUES ('176', '0', '0', null, '24', 'system', '2020-01-20 02:07:48', '2020-01-20 02:07:48', '1', null);
INSERT INTO `bay_user_loan_out` VALUES ('177', '0', '0', null, '24', 'system', '2020-01-30 19:31:33', '2020-01-30 19:31:33', '1', null);

-- ----------------------------
-- Table structure for bay_warehouse_product_out_rel
-- ----------------------------
DROP TABLE IF EXISTS `bay_warehouse_product_out_rel`;
CREATE TABLE `bay_warehouse_product_out_rel` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `created_date` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  `modi_date` timestamp NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `user_id` bigint(20) DEFAULT NULL,
  `update_user_id` bigint(20) DEFAULT NULL,
  `warehouse_id` bigint(20) DEFAULT NULL,
  `product_id` bigint(20) DEFAULT NULL,
  `product_count` int(11) DEFAULT '0',
  `product_price` double DEFAULT '0',
  `defination` varchar(250) COLLATE utf8_unicode_ci DEFAULT NULL,
  `is_new` varchar(250) COLLATE utf8_unicode_ci DEFAULT '0',
  `charge_off_date` timestamp NULL DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `product_id` (`product_id`),
  KEY `bay_warehouse_product_out_rel_ibfk_3` (`warehouse_id`),
  CONSTRAINT `bay_warehouse_product_out_rel_ibfk_1` FOREIGN KEY (`product_id`) REFERENCES `del_delivery_product` (`id`) ON DELETE CASCADE,
  CONSTRAINT `bay_warehouse_product_out_rel_ibfk_3` FOREIGN KEY (`warehouse_id`) REFERENCES `del_warehouse` (`id`) ON DELETE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=69 DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci;

-- ----------------------------
-- Records of bay_warehouse_product_out_rel
-- ----------------------------
INSERT INTO `bay_warehouse_product_out_rel` VALUES ('52', '2020-01-19 21:56:03', '2020-01-19 21:56:03', null, null, '19', '48', '23', '9400', null, '1', '2020-01-23 00:00:00');
INSERT INTO `bay_warehouse_product_out_rel` VALUES ('53', '2020-01-19 22:16:46', '2020-01-19 22:16:46', null, null, '19', '61', '19', '9500', null, '1', '2020-01-19 00:00:00');
INSERT INTO `bay_warehouse_product_out_rel` VALUES ('60', '2020-01-20 02:07:48', '2020-01-20 02:07:48', null, null, '22', '62', '9', '10000', 'ordering', '0', '2020-01-20 02:07:48');
INSERT INTO `bay_warehouse_product_out_rel` VALUES ('61', '2020-01-20 21:52:29', '2020-01-20 21:52:29', null, null, '19', '62', '3', '8700', null, '1', '2020-01-20 00:00:00');
INSERT INTO `bay_warehouse_product_out_rel` VALUES ('62', '2020-01-22 16:58:47', '2020-01-28 17:12:56', null, null, '22', '21', '3', '9200', null, '0', '2020-01-14 00:00:00');
INSERT INTO `bay_warehouse_product_out_rel` VALUES ('63', '2020-01-22 17:00:17', '2020-01-28 17:12:56', null, null, '22', '23', '9', '10000', null, '0', '2020-01-14 00:00:00');
INSERT INTO `bay_warehouse_product_out_rel` VALUES ('64', '2020-01-22 18:39:27', '2020-01-28 17:12:56', null, null, '22', '20', '100', '9700', null, '0', '2020-01-14 00:00:00');
INSERT INTO `bay_warehouse_product_out_rel` VALUES ('65', '2020-01-28 17:47:38', '2020-01-28 17:47:51', null, null, '22', '27', '4', '9400', null, '0', '2020-01-30 00:00:00');
INSERT INTO `bay_warehouse_product_out_rel` VALUES ('67', '2020-01-29 21:30:11', '2020-01-29 21:30:29', null, null, '22', '125', '4', '10', null, '0', '2020-01-22 00:00:00');
INSERT INTO `bay_warehouse_product_out_rel` VALUES ('68', '2020-01-30 19:31:34', '2020-01-30 19:31:34', null, null, '22', '86', '100', '11000', 'ordering', '0', '2020-01-30 19:31:34');

-- ----------------------------
-- Table structure for bay_warehouse_product_static_rel
-- ----------------------------
DROP TABLE IF EXISTS `bay_warehouse_product_static_rel`;
CREATE TABLE `bay_warehouse_product_static_rel` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `created_date` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  `modi_date` timestamp NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `user_id` bigint(20) DEFAULT NULL,
  `update_user_id` bigint(20) DEFAULT NULL,
  `warehouse_id` bigint(20) DEFAULT NULL,
  `product_id` bigint(20) DEFAULT NULL,
  `product_count` int(11) DEFAULT '0',
  `last_charge_date` timestamp NULL DEFAULT NULL,
  `pre_count` int(11) DEFAULT '0',
  `sum_of_price` int(11) DEFAULT '0',
  `last_chargeoff_date` timestamp NULL DEFAULT NULL,
  PRIMARY KEY (`id`),
  KEY `warehouse_id` (`warehouse_id`),
  KEY `product_id` (`product_id`),
  CONSTRAINT `bay_warehouse_product_static_rel_ibfk_1` FOREIGN KEY (`warehouse_id`) REFERENCES `del_warehouse` (`id`) ON DELETE CASCADE,
  CONSTRAINT `bay_warehouse_product_static_rel_ibfk_2` FOREIGN KEY (`product_id`) REFERENCES `del_delivery_product` (`id`) ON DELETE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=160 DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci;

-- ----------------------------
-- Records of bay_warehouse_product_static_rel
-- ----------------------------
INSERT INTO `bay_warehouse_product_static_rel` VALUES ('42', '2020-01-19 18:33:35', '2020-01-19 22:16:46', '1', '1', '19', '61', '19', '2020-01-19 00:00:00', '38', '123500', null);
INSERT INTO `bay_warehouse_product_static_rel` VALUES ('43', '2020-01-19 20:58:10', '2020-01-19 20:58:10', '1', null, '19', '20', '10', '2020-01-19 00:00:00', '10', '82000', null);
INSERT INTO `bay_warehouse_product_static_rel` VALUES ('44', '2020-01-19 20:59:26', '2020-01-19 20:59:26', '1', null, '19', '21', '8', '2020-01-19 00:00:00', '8', '62400', null);
INSERT INTO `bay_warehouse_product_static_rel` VALUES ('45', '2020-01-19 20:59:51', '2020-01-19 20:59:51', '1', null, '19', '22', '2', '2020-01-19 00:00:00', '2', '15600', null);
INSERT INTO `bay_warehouse_product_static_rel` VALUES ('46', '2020-01-19 21:00:24', '2020-01-19 21:00:24', '1', null, '19', '23', '3', '2020-01-19 00:00:00', '3', '24600', null);
INSERT INTO `bay_warehouse_product_static_rel` VALUES ('47', '2020-01-19 21:03:03', '2020-01-19 21:03:03', '1', null, '19', '24', '5', '2020-01-19 00:00:00', '5', '42500', null);
INSERT INTO `bay_warehouse_product_static_rel` VALUES ('48', '2020-01-19 21:03:24', '2020-01-19 21:03:24', '1', null, '19', '25', '5', '2020-01-19 00:00:00', '5', '41000', null);
INSERT INTO `bay_warehouse_product_static_rel` VALUES ('49', '2020-01-19 21:03:38', '2020-01-19 21:03:38', '1', null, '19', '41', '6', '2020-01-19 00:00:00', '6', '49200', null);
INSERT INTO `bay_warehouse_product_static_rel` VALUES ('50', '2020-01-19 21:03:50', '2020-01-19 21:03:50', '1', null, '19', '26', '1', '2020-01-19 00:00:00', '1', '8500', null);
INSERT INTO `bay_warehouse_product_static_rel` VALUES ('51', '2020-01-19 21:06:47', '2020-01-19 21:06:47', '1', null, '19', '27', '5', '2020-01-19 00:00:00', '5', '39000', null);
INSERT INTO `bay_warehouse_product_static_rel` VALUES ('52', '2020-01-19 21:07:02', '2020-01-19 21:07:02', '1', null, '19', '28', '7', '2020-01-19 00:00:00', '7', '66500', null);
INSERT INTO `bay_warehouse_product_static_rel` VALUES ('53', '2020-01-19 21:07:19', '2020-01-19 21:07:19', '1', null, '19', '29', '6', '2020-01-19 00:00:00', '6', '51000', null);
INSERT INTO `bay_warehouse_product_static_rel` VALUES ('54', '2020-01-19 21:07:37', '2020-01-20 21:41:09', '1', '1', '19', '30', '10', '2020-01-20 00:00:00', '5', '91875', null);
INSERT INTO `bay_warehouse_product_static_rel` VALUES ('55', '2020-01-19 21:07:56', '2020-01-19 21:07:56', '1', null, '19', '31', '3', '2020-01-19 00:00:00', '3', '25500', null);
INSERT INTO `bay_warehouse_product_static_rel` VALUES ('56', '2020-01-19 21:08:06', '2020-01-19 21:08:06', '1', null, '19', '32', '4', '2020-01-19 00:00:00', '4', '34000', null);
INSERT INTO `bay_warehouse_product_static_rel` VALUES ('57', '2020-01-19 21:08:20', '2020-01-19 21:08:20', '1', null, '19', '33', '10', '2020-01-19 00:00:00', '10', '85000', null);
INSERT INTO `bay_warehouse_product_static_rel` VALUES ('58', '2020-01-19 21:08:37', '2020-01-19 21:08:37', '1', null, '19', '34', '10', '2020-01-19 00:00:00', '10', '85000', null);
INSERT INTO `bay_warehouse_product_static_rel` VALUES ('59', '2020-01-19 21:08:59', '2020-01-19 21:08:59', '1', null, '19', '35', '25', '2020-01-19 00:00:00', '25', '195000', null);
INSERT INTO `bay_warehouse_product_static_rel` VALUES ('60', '2020-01-19 21:09:14', '2020-01-20 21:50:48', '1', '1', '19', '36', '28', '2020-01-20 00:00:00', '18', '225000', null);
INSERT INTO `bay_warehouse_product_static_rel` VALUES ('61', '2020-01-19 21:09:29', '2020-01-19 21:09:29', '1', null, '19', '37', '23', '2020-01-19 00:00:00', '23', '179400', null);
INSERT INTO `bay_warehouse_product_static_rel` VALUES ('62', '2020-01-19 21:09:48', '2020-01-19 21:09:48', '1', null, '19', '38', '23', '2020-01-19 00:00:00', '23', '179400', null);
INSERT INTO `bay_warehouse_product_static_rel` VALUES ('63', '2020-01-19 21:10:12', '2020-01-19 21:10:12', '1', null, '19', '39', '17', '2020-01-19 00:00:00', '17', '132600', null);
INSERT INTO `bay_warehouse_product_static_rel` VALUES ('64', '2020-01-19 21:10:26', '2020-01-19 21:10:26', '1', null, '19', '40', '19', '2020-01-19 00:00:00', '19', '152000', null);
INSERT INTO `bay_warehouse_product_static_rel` VALUES ('65', '2020-01-19 21:10:39', '2020-01-19 21:10:39', '1', null, '19', '42', '26', '2020-01-19 00:00:00', '26', '208000', null);
INSERT INTO `bay_warehouse_product_static_rel` VALUES ('66', '2020-01-19 21:10:58', '2020-01-19 21:10:58', '1', null, '19', '43', '18', '2020-01-19 00:00:00', '18', '144000', null);
INSERT INTO `bay_warehouse_product_static_rel` VALUES ('67', '2020-01-19 21:11:09', '2020-01-19 21:11:09', '1', null, '19', '44', '18', '2020-01-19 00:00:00', '18', '147600', null);
INSERT INTO `bay_warehouse_product_static_rel` VALUES ('68', '2020-01-19 21:11:36', '2020-01-19 21:11:36', '1', null, '19', '45', '25', '2020-01-19 00:00:00', '25', '220000', null);
INSERT INTO `bay_warehouse_product_static_rel` VALUES ('69', '2020-01-19 21:11:50', '2020-01-19 21:11:50', '1', null, '19', '46', '23', '2020-01-19 00:00:00', '23', '188600', null);
INSERT INTO `bay_warehouse_product_static_rel` VALUES ('70', '2020-01-19 21:12:09', '2020-01-19 21:12:09', '1', null, '19', '47', '29', '2020-01-19 00:00:00', '29', '237800', null);
INSERT INTO `bay_warehouse_product_static_rel` VALUES ('71', '2020-01-19 21:12:39', '2020-01-19 21:58:03', '1', '1', '19', '48', '23', '2020-01-19 00:00:00', '0', '142600', null);
INSERT INTO `bay_warehouse_product_static_rel` VALUES ('72', '2020-01-19 21:13:16', '2020-01-19 21:13:16', '1', null, '19', '49', '10', '2020-01-19 00:00:00', '10', '88000', null);
INSERT INTO `bay_warehouse_product_static_rel` VALUES ('73', '2020-01-19 21:13:33', '2020-01-19 21:13:33', '1', null, '19', '50', '26', '2020-01-19 00:00:00', '26', '202800', null);
INSERT INTO `bay_warehouse_product_static_rel` VALUES ('74', '2020-01-19 21:14:08', '2020-01-19 21:14:08', '1', null, '19', '51', '3', '2020-01-19 00:00:00', '3', '23400', null);
INSERT INTO `bay_warehouse_product_static_rel` VALUES ('75', '2020-01-19 21:14:42', '2020-01-19 21:14:42', '1', null, '19', '52', '14', '2020-01-19 00:00:00', '14', '109200', null);
INSERT INTO `bay_warehouse_product_static_rel` VALUES ('76', '2020-01-19 21:15:02', '2020-01-19 21:15:02', '1', null, '19', '53', '2', '2020-01-19 00:00:00', '2', '16000', null);
INSERT INTO `bay_warehouse_product_static_rel` VALUES ('77', '2020-01-19 21:15:14', '2020-01-19 21:15:14', '1', null, '19', '54', '8', '2020-01-19 00:00:00', '8', '65600', null);
INSERT INTO `bay_warehouse_product_static_rel` VALUES ('78', '2020-01-19 21:15:32', '2020-01-19 21:15:32', '1', null, '19', '55', '14', '2020-01-19 00:00:00', '14', '109200', null);
INSERT INTO `bay_warehouse_product_static_rel` VALUES ('79', '2020-01-19 21:15:46', '2020-01-19 21:15:46', '1', null, '19', '56', '12', '2020-01-19 00:00:00', '12', '93600', null);
INSERT INTO `bay_warehouse_product_static_rel` VALUES ('80', '2020-01-19 21:16:10', '2020-01-19 21:16:10', '1', null, '19', '58', '25', '2020-01-19 00:00:00', '25', '195000', null);
INSERT INTO `bay_warehouse_product_static_rel` VALUES ('81', '2020-01-19 21:16:26', '2020-01-19 21:16:26', '1', null, '19', '57', '25', '2020-01-19 00:00:00', '25', '195000', null);
INSERT INTO `bay_warehouse_product_static_rel` VALUES ('82', '2020-01-19 21:16:48', '2020-01-19 21:16:48', '1', null, '19', '59', '9', '2020-01-19 00:00:00', '9', '75600', null);
INSERT INTO `bay_warehouse_product_static_rel` VALUES ('83', '2020-01-19 21:20:12', '2020-01-19 21:20:12', '1', null, '19', '60', '11', '2020-01-19 00:00:00', '11', '90200', null);
INSERT INTO `bay_warehouse_product_static_rel` VALUES ('84', '2020-01-19 21:20:51', '2020-01-20 21:52:28', '1', '1', '19', '62', '22', '2020-01-20 00:00:00', '25', '191400', null);
INSERT INTO `bay_warehouse_product_static_rel` VALUES ('85', '2020-01-19 21:21:08', '2020-01-19 21:21:08', '1', null, '19', '63', '14', '2020-01-19 00:00:00', '14', '109200', null);
INSERT INTO `bay_warehouse_product_static_rel` VALUES ('86', '2020-01-19 21:21:29', '2020-01-19 21:21:29', '1', null, '19', '64', '10', '2020-01-19 00:00:00', '10', '78000', null);
INSERT INTO `bay_warehouse_product_static_rel` VALUES ('87', '2020-01-19 21:21:43', '2020-01-19 21:21:43', '1', null, '19', '65', '9', '2020-01-19 00:00:00', '9', '76500', null);
INSERT INTO `bay_warehouse_product_static_rel` VALUES ('88', '2020-01-19 21:21:59', '2020-01-19 21:21:59', '1', null, '19', '66', '11', '2020-01-19 00:00:00', '11', '95700', null);
INSERT INTO `bay_warehouse_product_static_rel` VALUES ('89', '2020-01-19 21:22:14', '2020-01-19 21:22:14', '1', null, '19', '67', '10', '2020-01-19 00:00:00', '10', '82000', null);
INSERT INTO `bay_warehouse_product_static_rel` VALUES ('90', '2020-01-19 21:22:30', '2020-01-19 21:22:30', '1', null, '19', '68', '9', '2020-01-19 00:00:00', '9', '73800', null);
INSERT INTO `bay_warehouse_product_static_rel` VALUES ('91', '2020-01-19 21:22:54', '2020-01-19 21:22:54', '1', null, '19', '69', '9', '2020-01-19 00:00:00', '9', '73800', null);
INSERT INTO `bay_warehouse_product_static_rel` VALUES ('92', '2020-01-19 21:24:28', '2020-01-19 21:24:28', '1', null, '19', '71', '9', '2020-01-19 00:00:00', '9', '73800', null);
INSERT INTO `bay_warehouse_product_static_rel` VALUES ('93', '2020-01-19 21:24:56', '2020-01-19 21:24:56', '1', null, '19', '70', '11', '2020-01-19 00:00:00', '11', '90200', null);
INSERT INTO `bay_warehouse_product_static_rel` VALUES ('94', '2020-01-19 21:25:14', '2020-01-20 21:50:21', '1', '1', '19', '72', '16', '2020-01-20 00:00:00', '6', '125800', null);
INSERT INTO `bay_warehouse_product_static_rel` VALUES ('95', '2020-01-19 21:25:46', '2020-01-19 21:25:46', '1', null, '19', '73', '7', '2020-01-19 00:00:00', '7', '54600', null);
INSERT INTO `bay_warehouse_product_static_rel` VALUES ('96', '2020-01-19 21:27:52', '2020-01-19 21:27:52', '1', null, '19', '75', '11', '2020-01-19 00:00:00', '11', '90200', null);
INSERT INTO `bay_warehouse_product_static_rel` VALUES ('97', '2020-01-19 21:28:09', '2020-01-19 21:28:09', '1', null, '19', '74', '18', '2020-01-19 00:00:00', '18', '147600', null);
INSERT INTO `bay_warehouse_product_static_rel` VALUES ('98', '2020-01-19 21:28:30', '2020-01-19 21:28:30', '1', null, '19', '76', '10', '2020-01-19 00:00:00', '10', '82000', null);
INSERT INTO `bay_warehouse_product_static_rel` VALUES ('99', '2020-01-19 21:28:42', '2020-01-19 21:28:42', '1', null, '19', '77', '7', '2020-01-19 00:00:00', '7', '54600', null);
INSERT INTO `bay_warehouse_product_static_rel` VALUES ('100', '2020-01-19 21:28:59', '2020-01-19 21:28:59', '1', null, '19', '78', '2', '2020-01-19 00:00:00', '2', '16000', null);
INSERT INTO `bay_warehouse_product_static_rel` VALUES ('101', '2020-01-19 21:29:27', '2020-01-20 21:52:55', '1', '1', '19', '79', '16', '2020-01-20 00:00:00', '1', '131200', null);
INSERT INTO `bay_warehouse_product_static_rel` VALUES ('102', '2020-01-19 21:29:44', '2020-01-19 21:29:44', '1', null, '19', '80', '6', '2020-01-19 00:00:00', '6', '48000', null);
INSERT INTO `bay_warehouse_product_static_rel` VALUES ('103', '2020-01-19 21:29:52', '2020-01-20 21:41:50', '1', '1', '19', '81', '11', '2020-01-20 00:00:00', '1', '94150', null);
INSERT INTO `bay_warehouse_product_static_rel` VALUES ('104', '2020-01-19 21:30:09', '2020-01-19 21:30:09', '1', null, '19', '82', '8', '2020-01-19 00:00:00', '8', '68000', null);
INSERT INTO `bay_warehouse_product_static_rel` VALUES ('105', '2020-01-19 21:30:32', '2020-01-19 21:30:32', '1', null, '19', '83', '11', '2020-01-19 00:00:00', '11', '90200', null);
INSERT INTO `bay_warehouse_product_static_rel` VALUES ('106', '2020-01-19 21:30:47', '2020-01-19 21:30:47', '1', null, '19', '84', '9', '2020-01-19 00:00:00', '9', '72000', null);
INSERT INTO `bay_warehouse_product_static_rel` VALUES ('107', '2020-01-19 21:30:59', '2020-01-19 21:30:59', '1', null, '19', '85', '9', '2020-01-19 00:00:00', '9', '73800', null);
INSERT INTO `bay_warehouse_product_static_rel` VALUES ('108', '2020-01-19 21:31:15', '2020-01-19 21:31:15', '1', null, '19', '86', '11', '2020-01-19 00:00:00', '11', '96800', null);
INSERT INTO `bay_warehouse_product_static_rel` VALUES ('109', '2020-01-19 21:31:28', '2020-01-19 21:31:28', '1', null, '19', '87', '8', '2020-01-19 00:00:00', '8', '65600', null);
INSERT INTO `bay_warehouse_product_static_rel` VALUES ('110', '2020-01-19 21:31:44', '2020-01-19 21:31:44', '1', null, '19', '88', '7', '2020-01-19 00:00:00', '7', '61600', null);
INSERT INTO `bay_warehouse_product_static_rel` VALUES ('111', '2020-01-19 21:31:59', '2020-01-19 21:31:59', '1', null, '19', '89', '4', '2020-01-19 00:00:00', '4', '32800', null);
INSERT INTO `bay_warehouse_product_static_rel` VALUES ('112', '2020-01-19 21:32:15', '2020-01-19 21:32:15', '1', null, '19', '90', '10', '2020-01-19 00:00:00', '10', '84000', null);
INSERT INTO `bay_warehouse_product_static_rel` VALUES ('113', '2020-01-19 21:32:30', '2020-01-19 21:32:30', '1', null, '19', '91', '10', '2020-01-19 00:00:00', '10', '84000', null);
INSERT INTO `bay_warehouse_product_static_rel` VALUES ('114', '2020-01-19 21:32:42', '2020-01-20 21:41:32', '1', '1', '19', '92', '10', '2020-01-20 00:00:00', '6', '89100', null);
INSERT INTO `bay_warehouse_product_static_rel` VALUES ('115', '2020-01-19 21:32:55', '2020-01-19 21:32:55', '1', null, '19', '93', '6', '2020-01-19 00:00:00', '6', '49200', null);
INSERT INTO `bay_warehouse_product_static_rel` VALUES ('116', '2020-01-19 21:33:17', '2020-01-19 21:33:17', '1', null, '19', '94', '17', '2020-01-19 00:00:00', '17', '136000', null);
INSERT INTO `bay_warehouse_product_static_rel` VALUES ('117', '2020-01-19 21:36:54', '2020-01-19 21:36:54', '1', null, '19', '95', '10', '2020-01-19 00:00:00', '10', '80000', null);
INSERT INTO `bay_warehouse_product_static_rel` VALUES ('118', '2020-01-19 21:37:12', '2020-01-20 21:40:17', '1', '1', '19', '96', '63', '2020-01-20 00:00:00', '8', '452900', null);
INSERT INTO `bay_warehouse_product_static_rel` VALUES ('119', '2020-01-19 21:37:29', '2020-01-19 21:37:29', '1', null, '19', '97', '10', '2020-01-19 00:00:00', '10', '90000', null);
INSERT INTO `bay_warehouse_product_static_rel` VALUES ('120', '2020-01-19 21:37:40', '2020-01-19 21:37:40', '1', null, '19', '98', '10', '2020-01-19 00:00:00', '10', '90000', null);
INSERT INTO `bay_warehouse_product_static_rel` VALUES ('121', '2020-01-19 21:38:00', '2020-01-20 21:46:07', '1', '1', '19', '100', '5', '2020-01-20 00:00:00', '4', '20000', null);
INSERT INTO `bay_warehouse_product_static_rel` VALUES ('122', '2020-01-19 21:38:12', '2020-01-19 21:38:12', '1', null, '19', '101', '4', '2020-01-19 00:00:00', '4', '31200', null);
INSERT INTO `bay_warehouse_product_static_rel` VALUES ('123', '2020-01-19 21:38:28', '2020-01-19 21:38:28', '1', null, '19', '102', '3', '2020-01-19 00:00:00', '3', '23400', null);
INSERT INTO `bay_warehouse_product_static_rel` VALUES ('124', '2020-01-19 21:38:41', '2020-01-19 21:38:41', '1', null, '19', '103', '9', '2020-01-19 00:00:00', '9', '76500', null);
INSERT INTO `bay_warehouse_product_static_rel` VALUES ('125', '2020-01-19 21:38:59', '2020-01-19 21:38:59', '1', null, '19', '104', '5', '2020-01-19 00:00:00', '5', '41000', null);
INSERT INTO `bay_warehouse_product_static_rel` VALUES ('126', '2020-01-19 21:39:10', '2020-01-19 21:39:10', '1', null, '19', '105', '1', '2020-01-19 00:00:00', '1', '7800', null);
INSERT INTO `bay_warehouse_product_static_rel` VALUES ('127', '2020-01-19 21:39:24', '2020-01-19 21:39:24', '1', null, '19', '106', '1', '2020-01-19 00:00:00', '1', '8400', null);
INSERT INTO `bay_warehouse_product_static_rel` VALUES ('128', '2020-01-19 21:39:45', '2020-01-19 21:39:45', '1', null, '19', '107', '3', '2020-01-19 00:00:00', '3', '24600', null);
INSERT INTO `bay_warehouse_product_static_rel` VALUES ('129', '2020-01-19 21:40:09', '2020-01-19 21:40:09', '1', null, '19', '99', '4', '2020-01-19 00:00:00', '4', '20000', null);
INSERT INTO `bay_warehouse_product_static_rel` VALUES ('130', '2020-01-19 21:40:22', '2020-01-19 21:40:22', '1', null, '19', '108', '3', '2020-01-19 00:00:00', '3', '26100', null);
INSERT INTO `bay_warehouse_product_static_rel` VALUES ('140', '2020-01-20 02:07:08', '2020-01-20 02:07:48', '1', '1', '22', '62', '1', '2020-01-20 02:07:48', '10', '-3000', null);
INSERT INTO `bay_warehouse_product_static_rel` VALUES ('141', '2020-01-20 21:44:04', '2020-01-20 21:44:04', '1', null, '19', '113', '8', '2020-01-20 00:00:00', '8', '65600', null);
INSERT INTO `bay_warehouse_product_static_rel` VALUES ('142', '2020-01-20 21:49:30', '2020-01-20 21:49:30', '1', null, '19', '112', '4', '2020-01-20 00:00:00', '4', '36300', null);
INSERT INTO `bay_warehouse_product_static_rel` VALUES ('143', '2020-01-20 21:54:00', '2020-01-20 21:54:00', '1', null, '19', '114', '10', '2020-01-20 00:00:00', '10', '81500', null);
INSERT INTO `bay_warehouse_product_static_rel` VALUES ('144', '2020-01-22 15:56:46', '2020-01-22 15:56:46', '1', null, '22', '38', '1', '2020-01-22 00:00:00', '1', '7800', null);
INSERT INTO `bay_warehouse_product_static_rel` VALUES ('145', '2020-01-22 16:13:16', '2020-01-28 02:00:46', '1', '1', '22', '21', '4', '2020-01-30 00:00:00', '-1', '27000', null);
INSERT INTO `bay_warehouse_product_static_rel` VALUES ('146', '2020-01-22 16:32:37', '2020-01-29 20:43:52', '1', '1', '22', '20', '-91', '2020-01-14 00:00:00', '-95', '-896200', null);
INSERT INTO `bay_warehouse_product_static_rel` VALUES ('147', '2020-01-22 16:34:09', '2020-01-29 21:06:48', '1', '1', '22', '22', '2', '2020-01-23 00:00:00', '1', '15600', null);
INSERT INTO `bay_warehouse_product_static_rel` VALUES ('148', '2020-01-22 16:36:30', '2020-01-22 16:36:30', '1', null, '22', '101', '1', '2020-01-14 00:00:00', '1', '7800', null);
INSERT INTO `bay_warehouse_product_static_rel` VALUES ('149', '2020-01-22 16:41:52', '2020-01-28 16:58:50', '1', '1', '22', '26', '5', '2020-01-24 00:00:00', '1', '42500', null);
INSERT INTO `bay_warehouse_product_static_rel` VALUES ('150', '2020-01-22 16:42:11', '2020-01-22 16:42:11', '1', null, '22', '33', '6', '2020-01-14 00:00:00', '6', '51000', null);
INSERT INTO `bay_warehouse_product_static_rel` VALUES ('151', '2020-01-22 17:00:17', '2020-01-22 17:00:17', '1', null, '22', '23', '-9', '2020-01-14 00:00:00', '-9', '-90000', null);
INSERT INTO `bay_warehouse_product_static_rel` VALUES ('152', '2020-01-28 17:47:38', '2020-01-28 17:47:38', '1', null, '22', '27', '-4', '2020-01-30 00:00:00', '-4', '-37600', null);
INSERT INTO `bay_warehouse_product_static_rel` VALUES ('155', '2020-01-29 20:26:28', '2020-01-29 21:30:10', '1', '1', '22', '125', '2', '2020-01-22 00:00:00', '6', '-10', null);
INSERT INTO `bay_warehouse_product_static_rel` VALUES ('156', '2020-01-29 21:26:32', '2020-01-29 21:26:32', '1', null, '22', '25', '3', '2020-01-30 00:00:00', '3', '24600', null);
INSERT INTO `bay_warehouse_product_static_rel` VALUES ('157', '2020-01-29 22:16:28', '2020-01-29 22:16:28', '1', null, '23', '126', '100', '2020-01-15 00:00:00', '100', '6000', null);
INSERT INTO `bay_warehouse_product_static_rel` VALUES ('158', '2020-01-29 22:17:21', '2020-01-29 22:17:21', '1', null, '23', '26', '3', '2020-01-15 00:00:00', '3', '25500', null);
INSERT INTO `bay_warehouse_product_static_rel` VALUES ('159', '2020-01-30 19:31:34', '2020-01-30 19:31:34', '1', null, '22', '86', '-100', '2020-01-30 19:31:34', '-100', '-1100000', null);

-- ----------------------------
-- Table structure for bay_work_price
-- ----------------------------
DROP TABLE IF EXISTS `bay_work_price`;
CREATE TABLE `bay_work_price` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `work_price` double DEFAULT '0',
  `work_type_id` int(11) DEFAULT '0',
  `work_name` varchar(250) COLLATE utf8_unicode_ci DEFAULT NULL,
  `worker_price` double DEFAULT '0',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=15 DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci;

-- ----------------------------
-- Records of bay_work_price
-- ----------------------------
INSERT INTO `bay_work_price` VALUES ('3', '220', '1', '1 x 36', '36');
INSERT INTO `bay_work_price` VALUES ('4', '80', '1', '1 x 19', '36');
INSERT INTO `bay_work_price` VALUES ('5', '220', '1', '1 x 42', '36');
INSERT INTO `bay_work_price` VALUES ('6', '80', '1', '1 x 22', '36');
INSERT INTO `bay_work_price` VALUES ('7', '260', '0', '1 x 19', '36');
INSERT INTO `bay_work_price` VALUES ('8', '260', '0', '1 x 22', '36');
INSERT INTO `bay_work_price` VALUES ('9', '500', '0', '1 x 36', '36');
INSERT INTO `bay_work_price` VALUES ('10', '500', '0', '1 x 42', '36');
INSERT INTO `bay_work_price` VALUES ('11', '500', '0', 'фрезер 16мм ', '36');
INSERT INTO `bay_work_price` VALUES ('12', '1000', '0', 'фрезер 32мм ', '36');
INSERT INTO `bay_work_price` VALUES ('13', '500', '0', 'Овальная столешница', '36');
INSERT INTO `bay_work_price` VALUES ('14', '300', '1', 'Столешница', '20');

-- ----------------------------
-- Table structure for del_delivery
-- ----------------------------
DROP TABLE IF EXISTS `del_delivery`;
CREATE TABLE `del_delivery` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `created_date` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  `modi_date` timestamp NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `description` varchar(500) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT '',
  `deleted_date` timestamp NULL DEFAULT NULL,
  `delivery_date` timestamp NULL DEFAULT NULL,
  `user_id` bigint(20) DEFAULT NULL,
  `delivery_shop_id` bigint(20) DEFAULT NULL,
  `del_status` int(11) DEFAULT '0',
  `destination_org` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT '',
  `destination_org_address` varchar(1000) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT '',
  `reg_user_id` bigint(20) DEFAULT NULL,
  `confirmed_date` timestamp NULL DEFAULT NULL,
  `delivery_cost` int(11) DEFAULT '0',
  `is_loan` int(11) DEFAULT '0',
  `total_cost` double DEFAULT '0',
  `total_cash` double DEFAULT '0',
  `loan` double DEFAULT '0',
  PRIMARY KEY (`id`) USING BTREE,
  KEY `user_id` (`user_id`) USING BTREE,
  KEY `reg_user_id` (`reg_user_id`) USING BTREE,
  CONSTRAINT `del_delivery_ibfk_1` FOREIGN KEY (`user_id`) REFERENCES `banqtechcore_user` (`id`) ON DELETE SET NULL,
  CONSTRAINT `del_delivery_ibfk_2` FOREIGN KEY (`reg_user_id`) REFERENCES `banqtechcore_user` (`id`) ON DELETE SET NULL
) ENGINE=InnoDB AUTO_INCREMENT=155 DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci ROW_FORMAT=DYNAMIC;

-- ----------------------------
-- Records of del_delivery
-- ----------------------------
INSERT INTO `del_delivery` VALUES ('129', '2020-01-17 15:40:47', '2020-01-17 15:40:47', null, null, null, '25', null, '0', null, null, null, null, '0', '0', '9200', '9200', '0');
INSERT INTO `del_delivery` VALUES ('130', '2020-01-17 15:48:31', '2020-01-17 15:48:31', null, null, null, '25', null, '0', null, null, null, null, '0', '0', '9200', '9200', '0');
INSERT INTO `del_delivery` VALUES ('131', '2020-01-17 15:49:20', '2020-01-17 15:49:20', null, null, null, '25', null, '0', null, null, null, null, '0', '0', '27600', '27600', '0');
INSERT INTO `del_delivery` VALUES ('132', '2020-01-17 15:49:48', '2020-01-17 15:49:48', null, null, null, '25', null, '0', null, null, null, null, '0', '0', '82800', '82800', '0');
INSERT INTO `del_delivery` VALUES ('133', '2020-01-17 15:50:09', '2020-01-17 15:50:09', null, null, null, '25', null, '0', null, null, null, null, '0', '0', '83400', '83400', '0');
INSERT INTO `del_delivery` VALUES ('134', '2020-01-17 15:51:26', '2020-01-17 15:51:26', null, null, null, '25', null, '0', null, null, null, null, '0', '0', '9920', '9920', '0');
INSERT INTO `del_delivery` VALUES ('135', '2020-01-17 16:19:42', '2020-01-17 16:19:42', null, null, null, '25', null, '0', null, null, null, null, '0', '0', '9440', '9440', '0');
INSERT INTO `del_delivery` VALUES ('136', '2020-01-17 16:42:55', '2020-01-17 16:42:55', null, null, null, '23', null, '0', null, null, null, null, '0', '0', '9320', '9320', '0');
INSERT INTO `del_delivery` VALUES ('137', '2020-01-17 16:43:58', '2020-01-17 16:43:58', null, null, null, '25', null, '0', null, null, null, null, '0', '0', '13700', '13700', '0');
INSERT INTO `del_delivery` VALUES ('138', '2020-01-18 23:16:21', '2020-01-18 23:16:21', null, null, null, '22', null, '0', null, null, null, null, '0', '0', '188000', '188000', '0');
INSERT INTO `del_delivery` VALUES ('139', '2020-01-19 15:30:56', '2020-01-19 15:30:56', null, null, null, '24', null, '0', null, null, null, null, '0', '0', '940480', '940480', '0');
INSERT INTO `del_delivery` VALUES ('140', '2020-01-19 15:33:01', '2020-01-19 15:33:01', null, null, null, '24', null, '0', null, null, null, null, '0', '0', '940480', '940480', '0');
INSERT INTO `del_delivery` VALUES ('141', '2020-01-19 15:37:44', '2020-01-19 15:37:44', null, null, null, '24', null, '0', null, null, null, null, '0', '0', '9200000', '9200000', '0');
INSERT INTO `del_delivery` VALUES ('142', '2020-01-19 15:40:19', '2020-01-19 15:40:19', null, null, null, '24', null, '0', null, null, null, null, '0', '0', '350000', '350000', '0');
INSERT INTO `del_delivery` VALUES ('143', '2020-01-19 15:43:39', '2020-01-19 15:43:39', null, null, null, '25', null, '0', null, null, null, null, '0', '0', '18800', '18800', '0');
INSERT INTO `del_delivery` VALUES ('144', '2020-01-19 15:46:22', '2020-01-19 15:46:22', null, null, null, '24', null, '0', null, null, null, null, '0', '0', '9200', '9200', '0');
INSERT INTO `del_delivery` VALUES ('145', '2020-01-19 15:47:47', '2020-01-19 15:47:47', null, null, null, '22', null, '0', null, null, null, null, '0', '0', '28200', '28200', '0');
INSERT INTO `del_delivery` VALUES ('146', '2020-01-19 15:48:08', '2020-01-19 15:48:08', null, null, null, '24', null, '0', null, null, null, null, '0', '0', '9400', '9400', '0');
INSERT INTO `del_delivery` VALUES ('147', '2020-01-19 15:54:30', '2020-01-19 15:54:30', null, null, null, '24', null, '0', null, null, null, null, '0', '0', '920000', '920000', '0');
INSERT INTO `del_delivery` VALUES ('148', '2020-01-19 21:44:14', '2020-01-19 21:44:14', null, null, null, '24', null, '0', null, null, null, null, '0', '0', '552000', '552000', '0');
INSERT INTO `del_delivery` VALUES ('149', '2020-01-19 21:45:48', '2020-01-19 21:45:48', null, null, null, '25', null, '0', null, null, null, null, '0', '0', '1089000', '1089000', '0');
INSERT INTO `del_delivery` VALUES ('150', '2020-01-19 23:09:57', '2020-01-19 23:09:57', null, null, null, '25', null, '0', null, null, null, null, '0', '0', '28200', '28200', '0');
INSERT INTO `del_delivery` VALUES ('151', '2020-01-19 23:10:47', '2020-01-19 23:10:47', null, null, null, '24', null, '0', null, null, null, null, '0', '0', '47000', '47000', '0');
INSERT INTO `del_delivery` VALUES ('152', '2020-01-19 23:33:46', '2020-01-19 23:33:46', null, null, null, '24', null, '0', null, null, null, null, '0', '0', '38900', '38900', '0');
INSERT INTO `del_delivery` VALUES ('153', '2020-01-20 02:07:48', '2020-01-20 02:07:48', null, null, null, '24', null, '0', null, null, null, null, '0', '0', '90000', '90000', '0');
INSERT INTO `del_delivery` VALUES ('154', '2020-01-30 19:31:34', '2020-01-30 19:31:34', null, null, null, '24', null, '0', null, null, null, null, '0', '0', '1100000', '1100000', '0');

-- ----------------------------
-- Table structure for del_deliveryproduct_rel
-- ----------------------------
DROP TABLE IF EXISTS `del_deliveryproduct_rel`;
CREATE TABLE `del_deliveryproduct_rel` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `delivery_id` bigint(20) DEFAULT NULL,
  `product_id` bigint(20) DEFAULT NULL,
  `product_price` double DEFAULT '0',
  `product_count` int(11) DEFAULT '0',
  `total_price` double DEFAULT '0',
  `has_detail` int(11) DEFAULT '0',
  PRIMARY KEY (`id`) USING BTREE,
  KEY `del_deliveryproduct_rel_ibfk_1` (`delivery_id`) USING BTREE,
  CONSTRAINT `del_deliveryproduct_rel_ibfk_1` FOREIGN KEY (`delivery_id`) REFERENCES `del_delivery` (`id`) ON DELETE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=177 DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci ROW_FORMAT=DYNAMIC;

-- ----------------------------
-- Records of del_deliveryproduct_rel
-- ----------------------------
INSERT INTO `del_deliveryproduct_rel` VALUES ('150', '129', '13', '9200', '1', '9200', '0');
INSERT INTO `del_deliveryproduct_rel` VALUES ('151', '130', '13', '9200', '1', '9200', '0');
INSERT INTO `del_deliveryproduct_rel` VALUES ('152', '131', '13', '9200', '3', '27600', '0');
INSERT INTO `del_deliveryproduct_rel` VALUES ('153', '132', '13', '9200', '9', '82800', '0');
INSERT INTO `del_deliveryproduct_rel` VALUES ('154', '133', '13', '9200', '9', '82800', '1');
INSERT INTO `del_deliveryproduct_rel` VALUES ('155', '134', '13', '9200', '1', '9200', '1');
INSERT INTO `del_deliveryproduct_rel` VALUES ('156', '135', '13', '9200', '1', '9200', '1');
INSERT INTO `del_deliveryproduct_rel` VALUES ('157', '136', '13', '9200', '1', '9200', '1');
INSERT INTO `del_deliveryproduct_rel` VALUES ('158', '137', '11', '1700', '1', '1700', '1');
INSERT INTO `del_deliveryproduct_rel` VALUES ('159', '138', '16', '9400', '20', '188000', '0');
INSERT INTO `del_deliveryproduct_rel` VALUES ('160', '139', '16', '9400', '100', '940000', '1');
INSERT INTO `del_deliveryproduct_rel` VALUES ('161', '140', '16', '9400', '100', '940000', '1');
INSERT INTO `del_deliveryproduct_rel` VALUES ('162', '141', '13', '9200', '1000', '9200000', '0');
INSERT INTO `del_deliveryproduct_rel` VALUES ('163', '142', '14', '3500', '100', '350000', '0');
INSERT INTO `del_deliveryproduct_rel` VALUES ('164', '143', '16', '9400', '2', '18800', '0');
INSERT INTO `del_deliveryproduct_rel` VALUES ('165', '144', '13', '9200', '1', '9200', '0');
INSERT INTO `del_deliveryproduct_rel` VALUES ('166', '145', '16', '9400', '3', '28200', '0');
INSERT INTO `del_deliveryproduct_rel` VALUES ('167', '146', '16', '9400', '1', '9400', '0');
INSERT INTO `del_deliveryproduct_rel` VALUES ('168', '147', '15', '9200', '100', '920000', '0');
INSERT INTO `del_deliveryproduct_rel` VALUES ('169', '148', '96', '9200', '60', '552000', '0');
INSERT INTO `del_deliveryproduct_rel` VALUES ('170', '149', '45', '11000', '99', '1089000', '0');
INSERT INTO `del_deliveryproduct_rel` VALUES ('171', '150', '55', '9400', '3', '28200', '0');
INSERT INTO `del_deliveryproduct_rel` VALUES ('172', '151', '40', '9400', '5', '47000', '0');
INSERT INTO `del_deliveryproduct_rel` VALUES ('173', '152', '67', '9500', '1', '9500', '0');
INSERT INTO `del_deliveryproduct_rel` VALUES ('174', '152', '73', '9400', '3', '28200', '1');
INSERT INTO `del_deliveryproduct_rel` VALUES ('175', '153', '62', '10000', '9', '90000', '0');
INSERT INTO `del_deliveryproduct_rel` VALUES ('176', '154', '86', '11000', '100', '1100000', '0');

-- ----------------------------
-- Table structure for del_delivery_calculation
-- ----------------------------
DROP TABLE IF EXISTS `del_delivery_calculation`;
CREATE TABLE `del_delivery_calculation` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `user_id` bigint(20) DEFAULT NULL,
  `income_account` double DEFAULT '0',
  `income_cash` double DEFAULT '0',
  `total_outcome` double DEFAULT '0',
  `calculated` double DEFAULT '0',
  `calculation_date` timestamp NULL DEFAULT NULL,
  `tax_included` double DEFAULT '0',
  `last_balance` double DEFAULT '0',
  `created_date` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  `modi_date` timestamp NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `is_confirmed` int(11) DEFAULT '0',
  PRIMARY KEY (`id`) USING BTREE,
  KEY `user_id` (`user_id`) USING BTREE,
  CONSTRAINT `del_delivery_calculation_ibfk_1` FOREIGN KEY (`user_id`) REFERENCES `banqtechcore_user` (`id`) ON DELETE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=24 DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci ROW_FORMAT=DYNAMIC;

-- ----------------------------
-- Records of del_delivery_calculation
-- ----------------------------
INSERT INTO `del_delivery_calculation` VALUES ('20', '15', '0', '71000', '0', '71000', '2019-11-07 00:00:00', '71000', '71000', '2019-11-07 17:29:57', '2019-11-07 17:29:57', '1');
INSERT INTO `del_delivery_calculation` VALUES ('22', '17', '5500', '20000', '1000', '26500', '2019-12-12 00:00:00', '26500', '27009', '2019-12-13 00:00:29', '2019-12-13 00:00:29', '1');
INSERT INTO `del_delivery_calculation` VALUES ('23', '19', '100', '5600', '50', '5750', '2019-12-13 00:00:00', '5750', '3518', '2019-12-13 00:46:54', '2019-12-13 00:47:42', '1');

-- ----------------------------
-- Table structure for del_delivery_product
-- ----------------------------
DROP TABLE IF EXISTS `del_delivery_product`;
CREATE TABLE `del_delivery_product` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `product_name` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT '',
  `product_price` double DEFAULT '0',
  `cat_id` bigint(20) DEFAULT NULL,
  `product_out_price` double DEFAULT '0',
  `color_id` bigint(20) DEFAULT NULL,
  `measure_id` bigint(20) DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE,
  KEY `cat_id` (`cat_id`),
  KEY `color_id` (`color_id`),
  KEY `measure_id` (`measure_id`),
  CONSTRAINT `del_delivery_product_ibfk_1` FOREIGN KEY (`cat_id`) REFERENCES `bay_product_category` (`id`) ON DELETE SET NULL,
  CONSTRAINT `del_delivery_product_ibfk_2` FOREIGN KEY (`color_id`) REFERENCES `bay_product_color` (`id`) ON DELETE SET NULL,
  CONSTRAINT `del_delivery_product_ibfk_3` FOREIGN KEY (`measure_id`) REFERENCES `bay_product_measure` (`id`) ON DELETE SET NULL
) ENGINE=InnoDB AUTO_INCREMENT=127 DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci ROW_FORMAT=DYNAMIC;

-- ----------------------------
-- Records of del_delivery_product
-- ----------------------------
INSERT INTO `del_delivery_product` VALUES ('20', 'Ирис', '8200', '3', '9700', '4', '3');
INSERT INTO `del_delivery_product` VALUES ('21', 'Ольха', '7800', '3', '9200', '5', '3');
INSERT INTO `del_delivery_product` VALUES ('22', 'Вишня оксфорд', '7800', '3', '9200', '6', '3');
INSERT INTO `del_delivery_product` VALUES ('23', 'Дуб Вотан', '8200', '3', '10000', '7', '3');
INSERT INTO `del_delivery_product` VALUES ('24', 'Дуб честерфилд темный', '8500', '3', '10000', '8', '3');
INSERT INTO `del_delivery_product` VALUES ('25', 'Винтерберг', '8200', '3', '9500', '9', '3');
INSERT INTO `del_delivery_product` VALUES ('26', 'Пальмира', '8500', '3', '10000', '10', '3');
INSERT INTO `del_delivery_product` VALUES ('27', 'Бодега Белый глянец', '7800', '3', '9400', '11', '3');
INSERT INTO `del_delivery_product` VALUES ('28', 'Сосна Средиземноморская ', '9500', '3', '11000', '12', '3');
INSERT INTO `del_delivery_product` VALUES ('29', 'Дуб Бунратти', '8500', '3', '10000', '13', '3');
INSERT INTO `del_delivery_product` VALUES ('30', 'Шинон', '9000', '3', '11000', '14', '3');
INSERT INTO `del_delivery_product` VALUES ('31', 'Трансильвания светлая', '8500', '3', '10000', '15', '3');
INSERT INTO `del_delivery_product` VALUES ('32', 'Трансильвания темная', '8500', '3', '10000', '16', '3');
INSERT INTO `del_delivery_product` VALUES ('33', 'Индиан Эбони светлый', '8500', '3', '10000', '17', '3');
INSERT INTO `del_delivery_product` VALUES ('34', 'Дуб честерфилд светлый', '8500', '3', '10000', '18', '3');
INSERT INTO `del_delivery_product` VALUES ('35', 'Орех Итальянский', '7800', '3', '9200', '19', '3');
INSERT INTO `del_delivery_product` VALUES ('36', 'Дуб сонома темный', '8000', '3', '9500', '20', '3');
INSERT INTO `del_delivery_product` VALUES ('37', 'Дуб сонома светлый', '7800', '3', '9200', '21', '3');
INSERT INTO `del_delivery_product` VALUES ('38', 'Орех ноче экко', '7800', '3', '9200', '22', '3');
INSERT INTO `del_delivery_product` VALUES ('39', 'Дуб млечный ', '7800', '3', '9200', '23', '3');
INSERT INTO `del_delivery_product` VALUES ('40', 'Бодега темный', '8000', '3', '9400', '24', '3');
INSERT INTO `del_delivery_product` VALUES ('41', 'Индиан Эбони темный', '8200', '3', '10000', '25', '3');
INSERT INTO `del_delivery_product` VALUES ('42', 'Бодега светлый', '8000', '3', '9400', '26', '3');
INSERT INTO `del_delivery_product` VALUES ('43', 'Бодега белый', '8000', '3', '9400', '27', '3');
INSERT INTO `del_delivery_product` VALUES ('44', 'Желтый', '8200', '3', '9700', '28', '3');
INSERT INTO `del_delivery_product` VALUES ('45', 'Антрацит', '8800', '3', '11000', '29', '3');
INSERT INTO `del_delivery_product` VALUES ('46', 'Бетон Пайн светлый', '8200', '3', '10000', '30', '3');
INSERT INTO `del_delivery_product` VALUES ('47', 'Бетон Пайн темный', '8200', '3', '10000', '31', '3');
INSERT INTO `del_delivery_product` VALUES ('48', 'Ясень Анкор темный', '7800', '3', '9400', '32', '3');
INSERT INTO `del_delivery_product` VALUES ('49', 'Зеленый', '8800', '3', '11000', '33', '3');
INSERT INTO `del_delivery_product` VALUES ('50', 'Ясень Анкор светлый', '7800', '3', '9400', '34', '3');
INSERT INTO `del_delivery_product` VALUES ('51', 'Ясень Анкор белый', '7800', '3', '9400', '35', '3');
INSERT INTO `del_delivery_product` VALUES ('52', 'Крем ', '7800', '3', '9200', '36', '3');
INSERT INTO `del_delivery_product` VALUES ('53', 'Алюминий ', '8000', '3', '9700', '37', '3');
INSERT INTO `del_delivery_product` VALUES ('54', 'Лайм ', '8200', '3', '9700', '38', '3');
INSERT INTO `del_delivery_product` VALUES ('55', 'Белый глянец', '7800', '3', '9400', '39', '3');
INSERT INTO `del_delivery_product` VALUES ('56', 'Венге Цаво', '7800', '3', '9200', '40', '3');
INSERT INTO `del_delivery_product` VALUES ('57', 'Ясень Шимо светлый', '7800', '3', '9200', '41', '3');
INSERT INTO `del_delivery_product` VALUES ('58', 'Ясень Шимо темный', '7800', '3', '9200', '42', '3');
INSERT INTO `del_delivery_product` VALUES ('59', 'Дуб дымчатый', '8400', '3', '10000', '43', '3');
INSERT INTO `del_delivery_product` VALUES ('60', 'Сосна Выбеленная ', '8200', '3', '9500', '44', '3');
INSERT INTO `del_delivery_product` VALUES ('61', 'Дезира белый', '8000', '3', '9500', '45', '3');
INSERT INTO `del_delivery_product` VALUES ('62', 'Ройал светлый', '8700', '3', '10000', '46', '3');
INSERT INTO `del_delivery_product` VALUES ('63', 'Черный цветочный', '7800', '3', '9400', '47', '3');
INSERT INTO `del_delivery_product` VALUES ('64', 'Белый цветочный', '7800', '3', '9400', '48', '3');
INSERT INTO `del_delivery_product` VALUES ('65', 'Дуб Белый (Шпон)', '8500', '3', '10000', '49', '3');
INSERT INTO `del_delivery_product` VALUES ('66', 'Ройал темный', '8700', '3', '10000', '50', '3');
INSERT INTO `del_delivery_product` VALUES ('67', 'Дезира светлый', '8200', '3', '9500', '51', '3');
INSERT INTO `del_delivery_product` VALUES ('68', 'Дезира темный', '8200', '3', '9500', '52', '3');
INSERT INTO `del_delivery_product` VALUES ('69', 'Кедр светлый', '8200', '3', '9700', '53', '3');
INSERT INTO `del_delivery_product` VALUES ('70', 'Кедр темный', '8200', '3', '9700', '54', '3');
INSERT INTO `del_delivery_product` VALUES ('71', 'Кедр Шоколадный', '8200', '3', '9700', '55', '3');
INSERT INTO `del_delivery_product` VALUES ('72', 'Дуб белый (текстурный)', '7800', '3', '9400', '56', '3');
INSERT INTO `del_delivery_product` VALUES ('73', 'Черный молет', '7800', '3', '9400', '57', '3');
INSERT INTO `del_delivery_product` VALUES ('74', 'Дуб Каньон Монумент темный', '8200', '3', '9700', '58', '3');
INSERT INTO `del_delivery_product` VALUES ('75', 'Дуб Каньон Монумент светлый', '8200', '3', '9700', '59', '3');
INSERT INTO `del_delivery_product` VALUES ('76', 'Неон Черный глянец', '8200', '3', '10000', '60', '3');
INSERT INTO `del_delivery_product` VALUES ('77', 'Пепель (Серий)', '7800', '3', '9200', '61', '3');
INSERT INTO `del_delivery_product` VALUES ('78', 'Ясень Рибейра Темный', '8000', '3', '9700', '62', '3');
INSERT INTO `del_delivery_product` VALUES ('79', 'Синий', '8200', '3', '9700', '63', '3');
INSERT INTO `del_delivery_product` VALUES ('80', 'Катхульт', '8000', '3', '9700', '64', '3');
INSERT INTO `del_delivery_product` VALUES ('81', 'Арабика', '8400', '3', '10000', '65', '3');
INSERT INTO `del_delivery_product` VALUES ('82', 'Неон Белый', '8500', '3', '10000', '66', '3');
INSERT INTO `del_delivery_product` VALUES ('83', 'Королевский Синий', '8200', '3', '10000', '67', '3');
INSERT INTO `del_delivery_product` VALUES ('84', 'Крем Цветочный', '8000', '3', '9400', '68', '3');
INSERT INTO `del_delivery_product` VALUES ('85', 'Титан', '8200', '3', '9700', '69', '3');
INSERT INTO `del_delivery_product` VALUES ('86', 'Бирюзовый', '8800', '3', '11000', '70', '3');
INSERT INTO `del_delivery_product` VALUES ('87', 'Красный', '8200', '3', '9700', '71', '3');
INSERT INTO `del_delivery_product` VALUES ('88', 'Розовый', '8800', '3', '11000', '72', '3');
INSERT INTO `del_delivery_product` VALUES ('89', 'Салатовый', '8200', '3', '9700', '73', '3');
INSERT INTO `del_delivery_product` VALUES ('90', 'Ледяное дерево', '8400', '3', '10000', '74', '3');
INSERT INTO `del_delivery_product` VALUES ('91', 'Дуб Юкон', '8400', '3', '10000', '75', '3');
INSERT INTO `del_delivery_product` VALUES ('92', 'Капучино (Азия мебель)', '8800', '3', '11000', '76', '3');
INSERT INTO `del_delivery_product` VALUES ('93', 'Выбелленое дерево', '8200', '3', '10000', '77', '3');
INSERT INTO `del_delivery_product` VALUES ('94', 'Крем глянец', '8000', '3', '9400', '78', '3');
INSERT INTO `del_delivery_product` VALUES ('95', 'Ясмунд', '8000', '3', '9500', '79', '3');
INSERT INTO `del_delivery_product` VALUES ('96', 'Белый молет', '7800', '3', '9200', '80', '3');
INSERT INTO `del_delivery_product` VALUES ('97', 'Каньон песчаный', '9000', '3', '11000', '81', '3');
INSERT INTO `del_delivery_product` VALUES ('98', 'Дуб Солсбери', '9000', '3', '11000', '82', '3');
INSERT INTO `del_delivery_product` VALUES ('99', 'ДСП', '5000', '2', '6500', '83', '3');
INSERT INTO `del_delivery_product` VALUES ('100', 'ДСП (проклодка)', '4000', '2', '5500', '84', '3');
INSERT INTO `del_delivery_product` VALUES ('101', 'Махагон', '7800', '3', '9200', '85', '3');
INSERT INTO `del_delivery_product` VALUES ('102', 'Белый гладки', '7800', '3', '9200', '86', '3');
INSERT INTO `del_delivery_product` VALUES ('103', 'Орех Балтимор', '8500', '3', '10000', '87', '3');
INSERT INTO `del_delivery_product` VALUES ('104', 'Фиолетовый', '8200', '3', '9700', '88', '3');
INSERT INTO `del_delivery_product` VALUES ('105', 'Клен Танзай', '7800', '3', '9200', '89', '3');
INSERT INTO `del_delivery_product` VALUES ('106', 'Неополис', '8400', '3', '10000', '90', '3');
INSERT INTO `del_delivery_product` VALUES ('107', 'Платина', '8200', '3', '9700', '91', '3');
INSERT INTO `del_delivery_product` VALUES ('108', 'Розовый Жемчуг', '8700', '3', '11000', '92', '3');
INSERT INTO `del_delivery_product` VALUES ('112', 'Кейптаун', '9075', '3', '11000', '96', '3');
INSERT INTO `del_delivery_product` VALUES ('113', 'Манго', '8200', '3', '9700', '97', '3');
INSERT INTO `del_delivery_product` VALUES ('114', 'Венге светлый', '8150', '3', '9500', '98', '3');
INSERT INTO `del_delivery_product` VALUES ('118', '', '15', '3', '0', '134', '15');
INSERT INTO `del_delivery_product` VALUES ('120', '', '100', '10', '200', '136', '22');
INSERT INTO `del_delivery_product` VALUES ('121', '', '12500', '11', '13500', '137', '23');
INSERT INTO `del_delivery_product` VALUES ('124', '', '15', '3', '111', '93', '3');
INSERT INTO `del_delivery_product` VALUES ('125', '', '5', '9', '10', '137', '13');
INSERT INTO `del_delivery_product` VALUES ('126', '', '60', '9', '80', '29', '12');

-- ----------------------------
-- Table structure for del_delivery_shop
-- ----------------------------
DROP TABLE IF EXISTS `del_delivery_shop`;
CREATE TABLE `del_delivery_shop` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `address` varchar(500) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT '',
  `phone` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT '',
  `created_date` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  `modi_date` timestamp NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `name` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT '',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=10 DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci ROW_FORMAT=DYNAMIC;

-- ----------------------------
-- Records of del_delivery_shop
-- ----------------------------
INSERT INTO `del_delivery_shop` VALUES ('8', 'hayagnuudaa zov oruulna', '75556004', '2019-09-25 12:18:12', '2019-09-25 12:18:12', 'ebrand');
INSERT INTO `del_delivery_shop` VALUES ('9', 'hayag zov oruulna', '95108380', '2019-09-25 12:19:50', '2019-09-25 12:19:50', 'chop ');

-- ----------------------------
-- Table structure for del_user_product_rel
-- ----------------------------
DROP TABLE IF EXISTS `del_user_product_rel`;
CREATE TABLE `del_user_product_rel` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `product_id` bigint(20) DEFAULT NULL,
  `user_id` bigint(20) DEFAULT NULL,
  `product_count` int(11) DEFAULT '0',
  `created_date` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  `modi_date` timestamp NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `is_confirmed` int(11) DEFAULT '0',
  `pre_count` int(11) DEFAULT '0',
  `from_warehouse_id` bigint(20) DEFAULT '0',
  `from_user_id` bigint(20) DEFAULT '0',
  `to_warehouse_id` bigint(20) DEFAULT '0',
  `charged_count` int(11) DEFAULT '0',
  PRIMARY KEY (`id`) USING BTREE,
  KEY `user_id` (`user_id`) USING BTREE,
  KEY `product_id` (`product_id`) USING BTREE,
  CONSTRAINT `del_user_product_rel_ibfk_1` FOREIGN KEY (`user_id`) REFERENCES `banqtechcore_user` (`id`) ON DELETE CASCADE,
  CONSTRAINT `del_user_product_rel_ibfk_2` FOREIGN KEY (`product_id`) REFERENCES `del_delivery_product` (`id`) ON DELETE CASCADE,
  CONSTRAINT `del_user_product_rel_ibfk_3` FOREIGN KEY (`product_id`) REFERENCES `del_delivery_product` (`id`) ON DELETE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=48 DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci ROW_FORMAT=DYNAMIC;

-- ----------------------------
-- Records of del_user_product_rel
-- ----------------------------

-- ----------------------------
-- Table structure for del_warehouse
-- ----------------------------
DROP TABLE IF EXISTS `del_warehouse`;
CREATE TABLE `del_warehouse` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `warehouse_name` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT '',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB AUTO_INCREMENT=24 DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci ROW_FORMAT=DYNAMIC;

-- ----------------------------
-- Records of del_warehouse
-- ----------------------------
INSERT INTO `del_warehouse` VALUES ('19', 'Склад ЛДСП');
INSERT INTO `del_warehouse` VALUES ('22', 'kanat');
INSERT INTO `del_warehouse` VALUES ('23', 'PVH sclad');

-- ----------------------------
-- Table structure for del_warehouse_product_rel
-- ----------------------------
DROP TABLE IF EXISTS `del_warehouse_product_rel`;
CREATE TABLE `del_warehouse_product_rel` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `product_id` bigint(20) DEFAULT NULL,
  `warehouse_id` bigint(20) DEFAULT NULL,
  `product_count` int(11) DEFAULT '0',
  `modi_date` timestamp NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `created_date` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  `pre_count` int(11) DEFAULT '0',
  `product_price` double DEFAULT '0',
  `charge_date` timestamp NULL DEFAULT NULL,
  `is_new` int(11) DEFAULT '1',
  PRIMARY KEY (`id`) USING BTREE,
  KEY `product_id` (`product_id`) USING BTREE,
  KEY `warehouse_id` (`warehouse_id`) USING BTREE,
  CONSTRAINT `del_warehouse_product_rel_ibfk_1` FOREIGN KEY (`product_id`) REFERENCES `del_delivery_product` (`id`) ON DELETE CASCADE,
  CONSTRAINT `del_warehouse_product_rel_ibfk_2` FOREIGN KEY (`warehouse_id`) REFERENCES `del_warehouse` (`id`) ON DELETE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=202 DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci ROW_FORMAT=DYNAMIC;

-- ----------------------------
-- Records of del_warehouse_product_rel
-- ----------------------------
INSERT INTO `del_warehouse_product_rel` VALUES ('72', '61', '19', '19', '2020-01-19 18:33:39', '2020-01-19 18:33:35', '0', '8000', '2020-01-19 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('73', '20', '19', '10', '2020-01-19 21:00:50', '2020-01-19 20:58:10', '0', '8200', '2020-01-19 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('74', '21', '19', '8', '2020-01-19 21:00:50', '2020-01-19 20:59:26', '0', '7800', '2020-01-19 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('75', '22', '19', '2', '2020-01-19 21:00:50', '2020-01-19 20:59:51', '0', '7800', '2020-01-19 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('76', '23', '19', '3', '2020-01-19 21:00:50', '2020-01-19 21:00:24', '0', '8200', '2020-01-19 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('77', '24', '19', '5', '2020-01-19 21:04:34', '2020-01-19 21:03:03', '0', '8500', '2020-01-19 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('78', '25', '19', '5', '2020-01-19 21:04:34', '2020-01-19 21:03:24', '0', '8200', '2020-01-19 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('79', '41', '19', '6', '2020-01-19 21:04:34', '2020-01-19 21:03:38', '0', '8200', '2020-01-19 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('80', '26', '19', '1', '2020-01-19 21:04:34', '2020-01-19 21:03:50', '0', '8500', '2020-01-19 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('81', '27', '19', '5', '2020-01-19 21:40:28', '2020-01-19 21:06:47', '0', '7800', '2020-01-19 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('82', '28', '19', '7', '2020-01-19 21:40:28', '2020-01-19 21:07:02', '0', '9500', '2020-01-19 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('83', '29', '19', '6', '2020-01-19 21:40:28', '2020-01-19 21:07:19', '0', '8500', '2020-01-19 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('84', '30', '19', '5', '2020-01-19 21:40:28', '2020-01-19 21:07:37', '0', '9000', '2020-01-19 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('85', '31', '19', '3', '2020-01-19 21:40:28', '2020-01-19 21:07:56', '0', '8500', '2020-01-19 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('86', '32', '19', '4', '2020-01-19 21:40:28', '2020-01-19 21:08:06', '0', '8500', '2020-01-19 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('87', '33', '19', '10', '2020-01-19 21:40:28', '2020-01-19 21:08:20', '0', '8500', '2020-01-19 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('88', '34', '19', '10', '2020-01-19 21:40:28', '2020-01-19 21:08:37', '0', '8500', '2020-01-19 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('89', '35', '19', '25', '2020-01-19 21:40:28', '2020-01-19 21:08:59', '0', '7800', '2020-01-19 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('90', '36', '19', '18', '2020-01-19 21:40:28', '2020-01-19 21:09:14', '0', '8000', '2020-01-19 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('91', '37', '19', '23', '2020-01-19 21:40:28', '2020-01-19 21:09:29', '0', '7800', '2020-01-19 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('92', '38', '19', '23', '2020-01-19 21:40:28', '2020-01-19 21:09:48', '0', '7800', '2020-01-19 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('93', '39', '19', '17', '2020-01-19 21:40:28', '2020-01-19 21:10:12', '0', '7800', '2020-01-19 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('94', '40', '19', '19', '2020-01-19 21:40:28', '2020-01-19 21:10:26', '0', '8000', '2020-01-19 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('95', '42', '19', '26', '2020-01-19 21:40:28', '2020-01-19 21:10:39', '0', '8000', '2020-01-19 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('96', '43', '19', '18', '2020-01-19 21:40:28', '2020-01-19 21:10:58', '0', '8000', '2020-01-19 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('97', '44', '19', '18', '2020-01-19 21:40:28', '2020-01-19 21:11:09', '0', '8200', '2020-01-19 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('98', '45', '19', '25', '2020-01-19 21:40:28', '2020-01-19 21:11:36', '0', '8800', '2020-01-19 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('99', '46', '19', '23', '2020-01-19 21:40:28', '2020-01-19 21:11:50', '0', '8200', '2020-01-19 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('100', '47', '19', '29', '2020-01-19 21:40:28', '2020-01-19 21:12:10', '0', '8200', '2020-01-19 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('101', '48', '19', '23', '2020-01-19 21:40:28', '2020-01-19 21:12:39', '0', '7800', '2020-01-29 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('102', '49', '19', '10', '2020-01-19 21:40:28', '2020-01-19 21:13:16', '0', '8800', '2020-01-19 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('103', '50', '19', '26', '2020-01-19 21:40:28', '2020-01-19 21:13:33', '0', '7800', '2020-01-19 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('104', '51', '19', '3', '2020-01-19 21:40:28', '2020-01-19 21:14:08', '0', '7800', '2020-01-19 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('105', '52', '19', '14', '2020-01-19 21:40:28', '2020-01-19 21:14:42', '0', '7800', '2020-01-19 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('106', '53', '19', '2', '2020-01-19 21:40:28', '2020-01-19 21:15:02', '0', '8000', '2020-01-19 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('107', '54', '19', '8', '2020-01-19 21:40:28', '2020-01-19 21:15:15', '0', '8200', '2020-01-19 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('108', '55', '19', '14', '2020-01-19 21:40:28', '2020-01-19 21:15:32', '0', '7800', '2020-01-19 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('109', '56', '19', '12', '2020-01-19 21:40:28', '2020-01-19 21:15:46', '0', '7800', '2020-01-19 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('110', '58', '19', '25', '2020-01-19 21:40:28', '2020-01-19 21:16:10', '0', '7800', '2020-01-19 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('111', '57', '19', '25', '2020-01-19 21:40:28', '2020-01-19 21:16:27', '0', '7800', '2020-01-19 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('112', '59', '19', '9', '2020-01-19 21:40:28', '2020-01-19 21:16:48', '0', '8400', '2020-01-19 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('113', '60', '19', '11', '2020-01-19 21:40:28', '2020-01-19 21:20:12', '0', '8200', '2020-01-19 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('114', '61', '19', '19', '2020-01-19 21:40:28', '2020-01-19 21:20:31', '0', '8000', '2020-01-19 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('115', '62', '19', '12', '2020-01-19 21:40:28', '2020-01-19 21:20:51', '0', '8700', '2020-01-19 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('116', '63', '19', '14', '2020-01-19 21:40:28', '2020-01-19 21:21:08', '0', '7800', '2020-01-19 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('117', '64', '19', '10', '2020-01-19 21:40:28', '2020-01-19 21:21:30', '0', '7800', '2020-01-19 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('118', '65', '19', '9', '2020-01-19 21:40:28', '2020-01-19 21:21:43', '0', '8500', '2020-01-19 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('119', '66', '19', '11', '2020-01-19 21:40:28', '2020-01-19 21:21:59', '0', '8700', '2020-01-19 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('120', '67', '19', '10', '2020-01-19 21:40:28', '2020-01-19 21:22:14', '0', '8200', '2020-01-19 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('121', '68', '19', '9', '2020-01-19 21:40:28', '2020-01-19 21:22:30', '0', '8200', '2020-01-19 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('122', '69', '19', '9', '2020-01-19 21:40:28', '2020-01-19 21:22:54', '0', '8200', '2020-01-19 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('123', '71', '19', '9', '2020-01-19 21:40:28', '2020-01-19 21:24:28', '0', '8200', '2020-01-19 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('124', '70', '19', '11', '2020-01-19 21:40:28', '2020-01-19 21:24:57', '0', '8200', '2020-01-19 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('125', '72', '19', '6', '2020-01-19 21:40:28', '2020-01-19 21:25:14', '0', '7800', '2020-01-19 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('126', '73', '19', '7', '2020-01-19 21:40:28', '2020-01-19 21:25:46', '0', '7800', '2020-01-19 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('127', '75', '19', '11', '2020-01-19 21:40:28', '2020-01-19 21:27:52', '0', '8200', '2020-01-19 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('128', '74', '19', '18', '2020-01-19 21:40:28', '2020-01-19 21:28:09', '0', '8200', '2020-01-19 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('129', '76', '19', '10', '2020-01-19 21:40:28', '2020-01-19 21:28:30', '0', '8200', '2020-01-19 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('130', '77', '19', '7', '2020-01-19 21:40:28', '2020-01-19 21:28:42', '0', '7800', '2020-01-19 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('131', '78', '19', '2', '2020-01-19 21:40:28', '2020-01-19 21:28:59', '0', '8000', '2020-01-19 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('132', '79', '19', '1', '2020-01-19 21:40:28', '2020-01-19 21:29:27', '0', '8200', '2020-01-19 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('133', '80', '19', '6', '2020-01-19 21:40:28', '2020-01-19 21:29:44', '0', '8000', '2020-01-19 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('134', '81', '19', '1', '2020-01-19 21:40:28', '2020-01-19 21:29:52', '0', '8400', '2020-01-19 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('135', '82', '19', '8', '2020-01-19 21:40:28', '2020-01-19 21:30:09', '0', '8500', '2020-01-19 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('136', '83', '19', '11', '2020-01-19 21:40:28', '2020-01-19 21:30:32', '0', '8200', '2020-01-19 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('137', '84', '19', '9', '2020-01-19 21:40:28', '2020-01-19 21:30:47', '0', '8000', '2020-01-19 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('138', '85', '19', '9', '2020-01-19 21:40:28', '2020-01-19 21:30:59', '0', '8200', '2020-01-19 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('139', '86', '19', '11', '2020-01-19 21:40:28', '2020-01-19 21:31:15', '0', '8800', '2020-01-19 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('140', '87', '19', '8', '2020-01-19 21:40:28', '2020-01-19 21:31:28', '0', '8200', '2020-01-19 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('141', '88', '19', '7', '2020-01-19 21:40:28', '2020-01-19 21:31:44', '0', '8800', '2020-01-19 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('142', '89', '19', '4', '2020-01-19 21:40:28', '2020-01-19 21:31:59', '0', '8200', '2020-01-19 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('143', '90', '19', '10', '2020-01-19 21:40:28', '2020-01-19 21:32:15', '0', '8400', '2020-01-19 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('144', '91', '19', '10', '2020-01-19 21:40:28', '2020-01-19 21:32:30', '0', '8400', '2020-01-19 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('145', '92', '19', '6', '2020-01-19 21:40:28', '2020-01-19 21:32:42', '0', '8800', '2020-01-19 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('146', '93', '19', '6', '2020-01-19 21:40:28', '2020-01-19 21:32:55', '0', '8200', '2020-01-19 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('147', '94', '19', '17', '2020-01-19 21:40:28', '2020-01-19 21:33:17', '0', '8000', '2020-01-19 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('148', '95', '19', '10', '2020-01-19 21:40:28', '2020-01-19 21:36:54', '0', '8000', '2020-01-19 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('149', '96', '19', '8', '2020-01-19 21:40:28', '2020-01-19 21:37:12', '0', '7800', '2020-01-19 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('150', '97', '19', '10', '2020-01-19 21:40:28', '2020-01-19 21:37:29', '0', '9000', '2020-01-19 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('151', '98', '19', '10', '2020-01-19 21:40:28', '2020-01-19 21:37:40', '0', '9000', '2020-01-19 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('152', '100', '19', '3', '2020-01-19 21:40:28', '2020-01-19 21:38:00', '0', '4000', '2020-01-19 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('153', '101', '19', '4', '2020-01-19 21:40:28', '2020-01-19 21:38:12', '0', '7800', '2020-01-19 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('154', '102', '19', '3', '2020-01-19 21:40:28', '2020-01-19 21:38:28', '0', '7800', '2020-01-19 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('155', '103', '19', '9', '2020-01-19 21:40:28', '2020-01-19 21:38:41', '0', '8500', '2020-01-19 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('156', '104', '19', '5', '2020-01-19 21:40:28', '2020-01-19 21:38:59', '0', '8200', '2020-01-19 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('157', '105', '19', '1', '2020-01-19 21:40:28', '2020-01-19 21:39:10', '0', '7800', '2020-01-19 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('158', '106', '19', '1', '2020-01-19 21:40:28', '2020-01-19 21:39:24', '0', '8400', '2020-01-19 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('159', '107', '19', '3', '2020-01-19 21:40:28', '2020-01-19 21:39:45', '0', '8200', '2020-01-19 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('160', '99', '19', '4', '2020-01-19 21:40:28', '2020-01-19 21:40:09', '0', '5000', '2020-01-19 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('161', '108', '19', '3', '2020-01-19 21:40:28', '2020-01-19 21:40:22', '0', '8700', '2020-01-19 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('164', '48', '19', '23', '2020-01-19 21:58:20', '2020-01-19 21:58:04', '0', '7800', '2020-01-19 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('167', '62', '22', '10', '2020-01-20 02:07:11', '2020-01-20 02:07:08', '0', '8700', '2020-01-14 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('168', '96', '19', '55', '2020-01-20 21:41:59', '2020-01-20 21:40:18', '0', '7100', '2020-01-20 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('169', '30', '19', '5', '2020-01-20 21:41:59', '2020-01-20 21:41:10', '0', '9375', '2020-01-20 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('170', '92', '19', '4', '2020-01-20 21:41:59', '2020-01-20 21:41:32', '0', '9075', '2020-01-20 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('171', '81', '19', '10', '2020-01-20 21:41:59', '2020-01-20 21:41:50', '0', '8575', '2020-01-20 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('172', '113', '19', '8', '2020-01-20 21:46:10', '2020-01-20 21:44:04', '0', '8200', '2020-01-20 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('173', '100', '19', '1', '2020-01-20 21:46:10', '2020-01-20 21:45:53', '0', '4000', '2020-01-20 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('174', '100', '19', '1', '2020-01-20 21:46:10', '2020-01-20 21:46:07', '0', '4000', '2020-01-20 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('175', '112', '19', '4', '2020-01-20 21:54:03', '2020-01-20 21:49:30', '0', '9075', '2020-01-20 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('176', '72', '19', '10', '2020-01-20 21:54:03', '2020-01-20 21:50:22', '0', '7900', '2020-01-20 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('177', '36', '19', '10', '2020-01-20 21:54:03', '2020-01-20 21:50:49', '0', '8100', '2020-01-20 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('178', '62', '19', '13', '2020-01-20 21:54:03', '2020-01-20 21:51:26', '0', '8700', '2020-01-20 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('179', '79', '19', '15', '2020-01-20 21:54:03', '2020-01-20 21:52:56', '0', '8200', '2020-01-20 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('180', '114', '19', '10', '2020-01-20 21:54:03', '2020-01-20 21:54:00', '0', '8150', '2020-01-20 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('181', '38', '22', '1', '2020-01-22 15:57:14', '2020-01-22 15:56:46', '0', '7800', '2020-01-22 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('182', '21', '22', '1', '2020-01-22 16:18:39', '2020-01-22 16:13:16', '0', '7800', '2020-01-26 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('183', '20', '22', '1', '2020-01-22 16:33:49', '2020-01-22 16:32:37', '0', '8200', '2020-01-22 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('184', '22', '22', '1', '2020-01-22 16:36:36', '2020-01-22 16:34:10', '0', '7800', '2020-01-23 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('185', '20', '22', '1', '2020-01-22 16:36:36', '2020-01-22 16:35:24', '0', '8200', '2020-01-07 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('186', '101', '22', '1', '2020-01-22 16:36:36', '2020-01-22 16:36:30', '0', '7800', '2020-01-14 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('187', '26', '22', '1', '2020-01-22 16:42:22', '2020-01-22 16:41:52', '0', '8500', '2020-01-15 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('188', '33', '22', '6', '2020-01-22 16:42:22', '2020-01-22 16:42:11', '0', '8500', '2020-01-14 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('189', '21', '22', '1', '2020-01-28 02:00:09', '2020-01-28 01:59:56', '0', '7800', '2020-01-24 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('190', '21', '22', '5', '2020-01-28 02:00:50', '2020-01-28 02:00:47', '0', '7800', '2020-01-30 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('191', '20', '22', '3', '2020-01-28 16:58:09', '2020-01-28 02:06:56', '0', '8200', '2020-01-25 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('192', '26', '22', '4', '2020-01-28 16:58:56', '2020-01-28 16:58:51', '0', '8500', '2020-01-24 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('195', '125', '22', '3', '2020-01-29 20:28:25', '2020-01-29 20:26:28', '0', '5', '2020-01-13 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('196', '20', '22', '4', '2020-01-29 20:45:45', '2020-01-29 20:43:53', '0', '8200', '2020-01-14 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('197', '125', '22', '3', '2020-01-29 21:07:02', '2020-01-29 21:06:30', '0', '5', '2020-01-17 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('198', '22', '22', '1', '2020-01-29 21:07:02', '2020-01-29 21:06:49', '0', '7800', '2020-01-23 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('199', '25', '22', '3', '2020-01-29 21:26:56', '2020-01-29 21:26:33', '0', '8200', '2020-01-30 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('200', '126', '23', '100', '2020-01-29 22:16:49', '2020-01-29 22:16:28', '0', '60', '2020-01-15 00:00:00', '0');
INSERT INTO `del_warehouse_product_rel` VALUES ('201', '26', '23', '3', '2020-01-29 22:17:23', '2020-01-29 22:17:21', '0', '8500', '2020-01-15 00:00:00', '0');

-- ----------------------------
-- Table structure for fleet_address
-- ----------------------------
DROP TABLE IF EXISTS `fleet_address`;
CREATE TABLE `fleet_address` (
  `id` bigint(20) unsigned NOT NULL AUTO_INCREMENT,
  `district_id` bigint(20) unsigned NOT NULL,
  `khoroo_id` bigint(20) unsigned NOT NULL,
  `lat` double NOT NULL,
  `lng` double NOT NULL,
  `note` varchar(1000) CHARACTER SET utf8 COLLATE utf8_unicode_ci NOT NULL,
  `datecreated` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  `datemodified` timestamp NOT NULL ON UPDATE CURRENT_TIMESTAMP,
  `createduser_id` bigint(20) DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE,
  KEY `Index_2` (`district_id`) USING BTREE,
  KEY `Index_3` (`khoroo_id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci ROW_FORMAT=COMPACT;

-- ----------------------------
-- Records of fleet_address
-- ----------------------------

-- ----------------------------
-- Table structure for meta_contact_group
-- ----------------------------
DROP TABLE IF EXISTS `meta_contact_group`;
CREATE TABLE `meta_contact_group` (
  `id` bigint(20) unsigned NOT NULL AUTO_INCREMENT,
  `contact_group_name` varchar(45) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci ROW_FORMAT=DYNAMIC;

-- ----------------------------
-- Records of meta_contact_group
-- ----------------------------

-- ----------------------------
-- Table structure for meta_contact_type
-- ----------------------------
DROP TABLE IF EXISTS `meta_contact_type`;
CREATE TABLE `meta_contact_type` (
  `id` bigint(20) unsigned NOT NULL AUTO_INCREMENT,
  `contact_type_name` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT NULL,
  `contact_group_id` bigint(20) unsigned DEFAULT NULL,
  `contact_type_engname` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci NOT NULL DEFAULT '',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci ROW_FORMAT=DYNAMIC;

-- ----------------------------
-- Records of meta_contact_type
-- ----------------------------

-- ----------------------------
-- Table structure for meta_customer_group
-- ----------------------------
DROP TABLE IF EXISTS `meta_customer_group`;
CREATE TABLE `meta_customer_group` (
  `id` bigint(20) unsigned NOT NULL AUTO_INCREMENT,
  `customer_group_name` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci ROW_FORMAT=DYNAMIC;

-- ----------------------------
-- Records of meta_customer_group
-- ----------------------------

-- ----------------------------
-- Table structure for meta_department
-- ----------------------------
DROP TABLE IF EXISTS `meta_department`;
CREATE TABLE `meta_department` (
  `id` bigint(20) unsigned NOT NULL AUTO_INCREMENT,
  `department_name` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci ROW_FORMAT=DYNAMIC;

-- ----------------------------
-- Records of meta_department
-- ----------------------------

-- ----------------------------
-- Table structure for meta_org_action_type
-- ----------------------------
DROP TABLE IF EXISTS `meta_org_action_type`;
CREATE TABLE `meta_org_action_type` (
  `id` bigint(20) unsigned NOT NULL AUTO_INCREMENT,
  `org_action_type_name` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci ROW_FORMAT=DYNAMIC;

-- ----------------------------
-- Records of meta_org_action_type
-- ----------------------------

-- ----------------------------
-- Table structure for meta_org_own_type
-- ----------------------------
DROP TABLE IF EXISTS `meta_org_own_type`;
CREATE TABLE `meta_org_own_type` (
  `id` bigint(20) unsigned NOT NULL AUTO_INCREMENT,
  `org_own_type_name` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci ROW_FORMAT=DYNAMIC;

-- ----------------------------
-- Records of meta_org_own_type
-- ----------------------------

-- ----------------------------
-- Table structure for meta_org_type
-- ----------------------------
DROP TABLE IF EXISTS `meta_org_type`;
CREATE TABLE `meta_org_type` (
  `id` bigint(20) unsigned NOT NULL AUTO_INCREMENT,
  `org_type_name` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci ROW_FORMAT=DYNAMIC;

-- ----------------------------
-- Records of meta_org_type
-- ----------------------------

-- ----------------------------
-- Table structure for meta_payment_type
-- ----------------------------
DROP TABLE IF EXISTS `meta_payment_type`;
CREATE TABLE `meta_payment_type` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `payment_type_name` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci ROW_FORMAT=DYNAMIC;

-- ----------------------------
-- Records of meta_payment_type
-- ----------------------------

-- ----------------------------
-- Table structure for meta_tag
-- ----------------------------
DROP TABLE IF EXISTS `meta_tag`;
CREATE TABLE `meta_tag` (
  `id` bigint(20) unsigned NOT NULL AUTO_INCREMENT,
  `tag_name` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci NOT NULL,
  `org_id` bigint(20) unsigned DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci ROW_FORMAT=DYNAMIC;

-- ----------------------------
-- Records of meta_tag
-- ----------------------------

-- ----------------------------
-- Table structure for meta_transport_type
-- ----------------------------
DROP TABLE IF EXISTS `meta_transport_type`;
CREATE TABLE `meta_transport_type` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `transport_type_name` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci ROW_FORMAT=DYNAMIC;

-- ----------------------------
-- Records of meta_transport_type
-- ----------------------------

-- ----------------------------
-- Table structure for sumtest
-- ----------------------------
DROP TABLE IF EXISTS `sumtest`;
CREATE TABLE `sumtest` (
  `t` int(11) DEFAULT '0'
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci;

-- ----------------------------
-- Records of sumtest
-- ----------------------------
INSERT INTO `sumtest` VALUES ('1');
INSERT INTO `sumtest` VALUES ('1');
INSERT INTO `sumtest` VALUES ('7');

-- ----------------------------
-- Table structure for sys_cargo
-- ----------------------------
DROP TABLE IF EXISTS `sys_cargo`;
CREATE TABLE `sys_cargo` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `cargo_type_id` int(11) DEFAULT '0',
  `cargo_count` int(11) DEFAULT '0',
  `special_id` int(11) DEFAULT '0',
  `work_request_id` bigint(20) DEFAULT NULL,
  `cargo_size` double DEFAULT '0',
  PRIMARY KEY (`id`) USING BTREE,
  KEY `work_request_id` (`work_request_id`) USING BTREE,
  CONSTRAINT `sys_cargo_ibfk_1` FOREIGN KEY (`work_request_id`) REFERENCES `sys_work_request` (`id`) ON DELETE CASCADE,
  CONSTRAINT `sys_cargo_ibfk_2` FOREIGN KEY (`work_request_id`) REFERENCES `sys_work_request` (`id`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci ROW_FORMAT=DYNAMIC;

-- ----------------------------
-- Records of sys_cargo
-- ----------------------------

-- ----------------------------
-- Table structure for sys_cargo_detail
-- ----------------------------
DROP TABLE IF EXISTS `sys_cargo_detail`;
CREATE TABLE `sys_cargo_detail` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `cargo_weight` double DEFAULT '0',
  `cargo_height` double DEFAULT '0',
  `cargo_wide` double DEFAULT '0',
  `cargo_width` double DEFAULT '0',
  `cargo_id` bigint(20) DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE,
  KEY `cargo_id` (`cargo_id`) USING BTREE,
  CONSTRAINT `sys_cargo_detail_ibfk_1` FOREIGN KEY (`cargo_id`) REFERENCES `sys_quotation_cargo` (`id`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci ROW_FORMAT=DYNAMIC;

-- ----------------------------
-- Records of sys_cargo_detail
-- ----------------------------

-- ----------------------------
-- Table structure for sys_cargo_product_rel
-- ----------------------------
DROP TABLE IF EXISTS `sys_cargo_product_rel`;
CREATE TABLE `sys_cargo_product_rel` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `cargo_id` bigint(20) DEFAULT NULL,
  `product_id` bigint(20) DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE,
  KEY `cargo_id` (`cargo_id`) USING BTREE,
  KEY `product_id` (`product_id`) USING BTREE,
  CONSTRAINT `sys_cargo_product_rel_ibfk_1` FOREIGN KEY (`cargo_id`) REFERENCES `sys_cargo` (`id`) ON DELETE CASCADE,
  CONSTRAINT `sys_cargo_product_rel_ibfk_2` FOREIGN KEY (`product_id`) REFERENCES `sys_product` (`id`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci ROW_FORMAT=DYNAMIC;

-- ----------------------------
-- Records of sys_cargo_product_rel
-- ----------------------------

-- ----------------------------
-- Table structure for sys_city
-- ----------------------------
DROP TABLE IF EXISTS `sys_city`;
CREATE TABLE `sys_city` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `country_code` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT NULL,
  `city_name` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT NULL,
  `lat` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT NULL,
  `lng` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci ROW_FORMAT=DYNAMIC;

-- ----------------------------
-- Records of sys_city
-- ----------------------------

-- ----------------------------
-- Table structure for sys_const_station
-- ----------------------------
DROP TABLE IF EXISTS `sys_const_station`;
CREATE TABLE `sys_const_station` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `const_station_name` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci ROW_FORMAT=DYNAMIC;

-- ----------------------------
-- Records of sys_const_station
-- ----------------------------

-- ----------------------------
-- Table structure for sys_container
-- ----------------------------
DROP TABLE IF EXISTS `sys_container`;
CREATE TABLE `sys_container` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `container_type_id` bigint(20) DEFAULT NULL,
  `owner_id` bigint(20) DEFAULT NULL,
  `owner_code` varchar(50) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT NULL,
  `quotation_id` bigint(20) DEFAULT NULL,
  `free_day` int(11) DEFAULT '0',
  `container_price` double DEFAULT '0',
  `container_measure` varchar(50) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT '',
  `work_request_id` bigint(20) DEFAULT NULL,
  `agent_id` bigint(20) DEFAULT NULL,
  `currency_abbr` varchar(50) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT '',
  `container_number_date` timestamp NULL DEFAULT NULL,
  `container_number` varchar(50) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT '',
  PRIMARY KEY (`id`) USING BTREE,
  KEY `container_type_fk` (`container_type_id`) USING BTREE,
  KEY `work_request_id` (`work_request_id`) USING BTREE,
  CONSTRAINT `container_type_fk` FOREIGN KEY (`container_type_id`) REFERENCES `sys_container_type` (`id`) ON DELETE SET NULL,
  CONSTRAINT `sys_container_ibfk_1` FOREIGN KEY (`work_request_id`) REFERENCES `sys_work_request` (`id`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci ROW_FORMAT=DYNAMIC;

-- ----------------------------
-- Records of sys_container
-- ----------------------------

-- ----------------------------
-- Table structure for sys_containerowner_agent_rel
-- ----------------------------
DROP TABLE IF EXISTS `sys_containerowner_agent_rel`;
CREATE TABLE `sys_containerowner_agent_rel` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `agent_id` bigint(20) DEFAULT NULL,
  `owner_id` bigint(20) DEFAULT NULL,
  `free_day` int(11) DEFAULT '0',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci ROW_FORMAT=DYNAMIC;

-- ----------------------------
-- Records of sys_containerowner_agent_rel
-- ----------------------------

-- ----------------------------
-- Table structure for sys_container_type
-- ----------------------------
DROP TABLE IF EXISTS `sys_container_type`;
CREATE TABLE `sys_container_type` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `container_type_name` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci ROW_FORMAT=DYNAMIC;

-- ----------------------------
-- Records of sys_container_type
-- ----------------------------

-- ----------------------------
-- Table structure for sys_cost_area
-- ----------------------------
DROP TABLE IF EXISTS `sys_cost_area`;
CREATE TABLE `sys_cost_area` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `area_name` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci ROW_FORMAT=DYNAMIC;

-- ----------------------------
-- Records of sys_cost_area
-- ----------------------------

-- ----------------------------
-- Table structure for sys_cost_category
-- ----------------------------
DROP TABLE IF EXISTS `sys_cost_category`;
CREATE TABLE `sys_cost_category` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `cat_name` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci ROW_FORMAT=DYNAMIC;

-- ----------------------------
-- Records of sys_cost_category
-- ----------------------------

-- ----------------------------
-- Table structure for sys_cost_type
-- ----------------------------
DROP TABLE IF EXISTS `sys_cost_type`;
CREATE TABLE `sys_cost_type` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `cost_type_name` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT NULL,
  `category_id` bigint(20) DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE,
  KEY `category_id` (`category_id`) USING BTREE,
  CONSTRAINT `sys_cost_type_ibfk_1` FOREIGN KEY (`category_id`) REFERENCES `sys_cost_category` (`id`) ON DELETE SET NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci ROW_FORMAT=DYNAMIC;

-- ----------------------------
-- Records of sys_cost_type
-- ----------------------------

-- ----------------------------
-- Table structure for sys_country
-- ----------------------------
DROP TABLE IF EXISTS `sys_country`;
CREATE TABLE `sys_country` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `country_code` varchar(50) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT NULL,
  `country_name` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci ROW_FORMAT=DYNAMIC;

-- ----------------------------
-- Records of sys_country
-- ----------------------------

-- ----------------------------
-- Table structure for sys_currency
-- ----------------------------
DROP TABLE IF EXISTS `sys_currency`;
CREATE TABLE `sys_currency` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `currency_name` varchar(50) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT '',
  `currency_map_mnt` double DEFAULT '1',
  `currency_abbr` varchar(50) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT '',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci ROW_FORMAT=DYNAMIC;

-- ----------------------------
-- Records of sys_currency
-- ----------------------------

-- ----------------------------
-- Table structure for sys_customer
-- ----------------------------
DROP TABLE IF EXISTS `sys_customer`;
CREATE TABLE `sys_customer` (
  `id` bigint(20) unsigned NOT NULL AUTO_INCREMENT,
  `customer_name` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT NULL,
  `customer_name_eng` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT NULL,
  `customer_group_id` bigint(20) unsigned DEFAULT NULL,
  `org_id` bigint(20) unsigned DEFAULT NULL,
  `org_type_id` bigint(20) unsigned DEFAULT NULL,
  `org_own_type_id` bigint(20) unsigned DEFAULT NULL,
  `org_action_type_id` bigint(20) DEFAULT NULL,
  `note` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT NULL,
  `created_user_id` bigint(20) unsigned DEFAULT NULL,
  `date_created` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  `customer_type` int(11) DEFAULT '1',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci ROW_FORMAT=DYNAMIC COMMENT='1 bval - zahialagch /hariltsagch/\r\n2 bval - ilgeegch \r\n3 bval - teeverlegch /agent/\r\n4 bval - chingelegiin ezemshigch bn shde ';

-- ----------------------------
-- Records of sys_customer
-- ----------------------------

-- ----------------------------
-- Table structure for sys_customer_branch
-- ----------------------------
DROP TABLE IF EXISTS `sys_customer_branch`;
CREATE TABLE `sys_customer_branch` (
  `id` int(10) unsigned NOT NULL AUTO_INCREMENT,
  `customer_id` int(10) unsigned NOT NULL,
  `branch_name` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci ROW_FORMAT=DYNAMIC;

-- ----------------------------
-- Records of sys_customer_branch
-- ----------------------------

-- ----------------------------
-- Table structure for sys_customer_contact
-- ----------------------------
DROP TABLE IF EXISTS `sys_customer_contact`;
CREATE TABLE `sys_customer_contact` (
  `id` bigint(20) unsigned NOT NULL AUTO_INCREMENT,
  `customer_id` bigint(20) unsigned DEFAULT NULL,
  `contact_type_id` bigint(20) unsigned DEFAULT NULL,
  `contact_value` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT NULL,
  `is_active` bigint(20) unsigned DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci ROW_FORMAT=DYNAMIC;

-- ----------------------------
-- Records of sys_customer_contact
-- ----------------------------

-- ----------------------------
-- Table structure for sys_customer_staff
-- ----------------------------
DROP TABLE IF EXISTS `sys_customer_staff`;
CREATE TABLE `sys_customer_staff` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `customer_id` bigint(20) DEFAULT NULL,
  `first_name` varchar(50) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT NULL,
  `last_name` varchar(50) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT NULL,
  `image_path` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT NULL,
  `department_id` bigint(20) DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci ROW_FORMAT=DYNAMIC;

-- ----------------------------
-- Records of sys_customer_staff
-- ----------------------------

-- ----------------------------
-- Table structure for sys_customer_staff_contact
-- ----------------------------
DROP TABLE IF EXISTS `sys_customer_staff_contact`;
CREATE TABLE `sys_customer_staff_contact` (
  `id` bigint(20) unsigned NOT NULL AUTO_INCREMENT,
  `customer_staff_id` bigint(20) unsigned DEFAULT NULL,
  `contact_type_id` bigint(20) unsigned DEFAULT NULL,
  `contact_value` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT NULL,
  `is_active` bigint(20) unsigned DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci ROW_FORMAT=DYNAMIC;

-- ----------------------------
-- Records of sys_customer_staff_contact
-- ----------------------------

-- ----------------------------
-- Table structure for sys_customer_tag
-- ----------------------------
DROP TABLE IF EXISTS `sys_customer_tag`;
CREATE TABLE `sys_customer_tag` (
  `id` bigint(20) unsigned NOT NULL AUTO_INCREMENT,
  `customer_id` bigint(20) unsigned NOT NULL,
  `tag_id` bigint(20) unsigned NOT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci ROW_FORMAT=DYNAMIC;

-- ----------------------------
-- Records of sys_customer_tag
-- ----------------------------

-- ----------------------------
-- Table structure for sys_dstation_route_rel
-- ----------------------------
DROP TABLE IF EXISTS `sys_dstation_route_rel`;
CREATE TABLE `sys_dstation_route_rel` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `route_id` bigint(20) DEFAULT NULL,
  `station_id` bigint(20) DEFAULT NULL,
  `inconterm_condition` varchar(50) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT NULL,
  `is_start_point` int(11) DEFAULT '1',
  `load_date` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  `begin_date` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  `duration_day` int(11) DEFAULT '0',
  `end_date` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  `begin_route_id` bigint(20) DEFAULT NULL,
  `cost` double DEFAULT '0',
  `lng` varchar(100) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT '',
  `lnt` varchar(100) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT '',
  `country_name` varchar(100) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT '',
  `city_name` varchar(100) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT '',
  `location_status` varchar(100) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT '',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE KEY `begin_route_id` (`begin_route_id`) USING BTREE,
  KEY `route_kf` (`route_id`) USING BTREE,
  KEY `station_kf` (`station_id`) USING BTREE,
  CONSTRAINT `route_kf` FOREIGN KEY (`route_id`) REFERENCES `sys_route` (`id`) ON DELETE CASCADE,
  CONSTRAINT `station_kf` FOREIGN KEY (`station_id`) REFERENCES `sys_dyn_station` (`id`) ON DELETE SET NULL,
  CONSTRAINT `sys_dstation_route_rel_ibfk_1` FOREIGN KEY (`begin_route_id`) REFERENCES `sys_dstation_route_rel` (`id`) ON DELETE SET NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci ROW_FORMAT=DYNAMIC;

-- ----------------------------
-- Records of sys_dstation_route_rel
-- ----------------------------

-- ----------------------------
-- Table structure for sys_dyn_station
-- ----------------------------
DROP TABLE IF EXISTS `sys_dyn_station`;
CREATE TABLE `sys_dyn_station` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `dyn_station_name` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT NULL,
  `country_code` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT NULL,
  `lng` varchar(100) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT NULL,
  `lnt` varchar(100) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT NULL,
  `station_code` varchar(50) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT '',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci ROW_FORMAT=DYNAMIC;

-- ----------------------------
-- Records of sys_dyn_station
-- ----------------------------

-- ----------------------------
-- Table structure for sys_internal_cost
-- ----------------------------
DROP TABLE IF EXISTS `sys_internal_cost`;
CREATE TABLE `sys_internal_cost` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `cost_type_id` bigint(20) DEFAULT NULL,
  `quotation_id` bigint(20) DEFAULT NULL,
  `cost` double DEFAULT '0',
  `area_id` bigint(20) DEFAULT NULL,
  `category_id` bigint(20) DEFAULT NULL,
  `abbr` varchar(50) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT '',
  `cur_abbr_cost` double DEFAULT '0',
  `cur_mnt_ratio` double DEFAULT '0',
  PRIMARY KEY (`id`) USING BTREE,
  KEY `internal_cost_type_fk` (`cost_type_id`) USING BTREE,
  KEY `quotation_id` (`quotation_id`) USING BTREE,
  KEY `area_id` (`area_id`) USING BTREE,
  KEY `category_id` (`category_id`) USING BTREE,
  CONSTRAINT `internal_cost_type_fk` FOREIGN KEY (`cost_type_id`) REFERENCES `sys_cost_type` (`id`) ON DELETE SET NULL,
  CONSTRAINT `sys_internal_cost_ibfk_1` FOREIGN KEY (`quotation_id`) REFERENCES `sys_quotation` (`id`) ON DELETE CASCADE,
  CONSTRAINT `sys_internal_cost_ibfk_2` FOREIGN KEY (`area_id`) REFERENCES `sys_cost_area` (`id`) ON DELETE SET NULL,
  CONSTRAINT `sys_internal_cost_ibfk_3` FOREIGN KEY (`category_id`) REFERENCES `sys_cost_category` (`id`) ON DELETE SET NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci ROW_FORMAT=DYNAMIC;

-- ----------------------------
-- Records of sys_internal_cost
-- ----------------------------

-- ----------------------------
-- Table structure for sys_org
-- ----------------------------
DROP TABLE IF EXISTS `sys_org`;
CREATE TABLE `sys_org` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `org_name` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT NULL,
  `org_name_eng` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT NULL,
  `org_type_id` bigint(20) DEFAULT NULL,
  `org_own_type_id` bigint(20) DEFAULT NULL,
  `org_action_type_id` bigint(20) DEFAULT NULL,
  `created_user_id` bigint(20) unsigned DEFAULT NULL,
  `date_created` timestamp NULL DEFAULT NULL,
  `ddd` timestamp NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci ROW_FORMAT=DYNAMIC;

-- ----------------------------
-- Records of sys_org
-- ----------------------------

-- ----------------------------
-- Table structure for sys_product
-- ----------------------------
DROP TABLE IF EXISTS `sys_product`;
CREATE TABLE `sys_product` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `product_name` varchar(250) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8 ROW_FORMAT=DYNAMIC;

-- ----------------------------
-- Records of sys_product
-- ----------------------------

-- ----------------------------
-- Table structure for sys_quotation
-- ----------------------------
DROP TABLE IF EXISTS `sys_quotation`;
CREATE TABLE `sys_quotation` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `customer_id` bigint(20) DEFAULT NULL,
  `work_request_id` bigint(20) DEFAULT NULL,
  `template_id` bigint(20) DEFAULT NULL,
  `is_choosen` int(11) DEFAULT '0',
  `quotation_number` varchar(50) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT NULL,
  `created_date` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  `modi_date` timestamp NULL DEFAULT NULL ON UPDATE CURRENT_TIMESTAMP,
  `profit` double DEFAULT '0',
  PRIMARY KEY (`id`) USING BTREE,
  KEY `template_id` (`template_id`) USING BTREE,
  KEY `work_request_id` (`work_request_id`) USING BTREE,
  CONSTRAINT `sys_quotation_ibfk_1` FOREIGN KEY (`template_id`) REFERENCES `sys_task_template` (`id`) ON DELETE CASCADE,
  CONSTRAINT `sys_quotation_ibfk_2` FOREIGN KEY (`work_request_id`) REFERENCES `sys_work_request` (`id`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci ROW_FORMAT=DYNAMIC;

-- ----------------------------
-- Records of sys_quotation
-- ----------------------------

-- ----------------------------
-- Table structure for sys_quotation_cargo
-- ----------------------------
DROP TABLE IF EXISTS `sys_quotation_cargo`;
CREATE TABLE `sys_quotation_cargo` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `cargo_type_id` int(11) DEFAULT '1',
  `cargo_size` double NOT NULL DEFAULT '0',
  `container_id` bigint(20) DEFAULT NULL,
  `quotation_id` bigint(20) DEFAULT NULL,
  `count` bigint(20) NOT NULL DEFAULT '0',
  `cargo_weight` double DEFAULT '0',
  `cargo_height` double DEFAULT '0',
  `cargo_wide` double DEFAULT '0',
  `cargo_width` double DEFAULT '0',
  `cargo_waggon_type` int(11) DEFAULT '0',
  `waggon_count` int(11) DEFAULT '0',
  `is_truck` int(11) DEFAULT '0',
  `truck_height` int(11) DEFAULT '0',
  `container_measure` varchar(50) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT '',
  `truck_type` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT '',
  `work_request_id` bigint(20) DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE,
  KEY `container_fk` (`container_id`) USING BTREE,
  KEY `work_request_id` (`work_request_id`) USING BTREE,
  CONSTRAINT `container_fk` FOREIGN KEY (`container_id`) REFERENCES `sys_container` (`id`) ON DELETE SET NULL,
  CONSTRAINT `sys_quotation_cargo_ibfk_1` FOREIGN KEY (`work_request_id`) REFERENCES `sys_work_request` (`id`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci ROW_FORMAT=DYNAMIC;

-- ----------------------------
-- Records of sys_quotation_cargo
-- ----------------------------

-- ----------------------------
-- Table structure for sys_quotation_static_detail
-- ----------------------------
DROP TABLE IF EXISTS `sys_quotation_static_detail`;
CREATE TABLE `sys_quotation_static_detail` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `customer_fax` varchar(50) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT '',
  `customer_email` varchar(50) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT '',
  `customer_org_address` varchar(50) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT '',
  `quotation_id` bigint(20) DEFAULT NULL,
  `customer_org_id` bigint(20) unsigned DEFAULT NULL,
  `customer_phone` varchar(50) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT '',
  PRIMARY KEY (`id`) USING BTREE,
  KEY `quotation_id` (`quotation_id`) USING BTREE,
  KEY `sys_customer_fk` (`customer_org_id`) USING BTREE,
  CONSTRAINT `sys_customer_fk` FOREIGN KEY (`customer_org_id`) REFERENCES `sys_customer` (`id`) ON DELETE CASCADE,
  CONSTRAINT `sys_quotation_static_detail_ibfk_1` FOREIGN KEY (`quotation_id`) REFERENCES `sys_quotation` (`id`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci ROW_FORMAT=DYNAMIC;

-- ----------------------------
-- Records of sys_quotation_static_detail
-- ----------------------------

-- ----------------------------
-- Table structure for sys_quotation_static_price
-- ----------------------------
DROP TABLE IF EXISTS `sys_quotation_static_price`;
CREATE TABLE `sys_quotation_static_price` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `quotation_id` bigint(20) DEFAULT NULL,
  `price_name` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT '',
  `price` double DEFAULT '0',
  `cost_type_id` bigint(20) DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE,
  KEY `quotation_id` (`quotation_id`) USING BTREE,
  CONSTRAINT `sys_quotation_static_price_ibfk_1` FOREIGN KEY (`quotation_id`) REFERENCES `sys_quotation` (`id`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci ROW_FORMAT=DYNAMIC;

-- ----------------------------
-- Records of sys_quotation_static_price
-- ----------------------------

-- ----------------------------
-- Table structure for sys_request_respondent
-- ----------------------------
DROP TABLE IF EXISTS `sys_request_respondent`;
CREATE TABLE `sys_request_respondent` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `customer_id` bigint(20) DEFAULT NULL,
  `person_name` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT NULL,
  `phone_number` varchar(50) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT NULL,
  `country_id` bigint(20) DEFAULT NULL,
  `description` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT NULL,
  `city_id` bigint(20) DEFAULT NULL,
  `address` varchar(500) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT NULL,
  `zip_code` varchar(50) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT NULL,
  `inconterm_condition` varchar(25) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT NULL,
  `istake_from_addr` int(11) DEFAULT '1',
  `work_request_id` bigint(20) DEFAULT NULL,
  `is_sender` int(11) DEFAULT '1',
  `user_id` bigint(20) DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE,
  KEY `work_request_id` (`work_request_id`) USING BTREE,
  KEY `user_id` (`user_id`) USING BTREE,
  CONSTRAINT `sys_request_respondent_ibfk_1` FOREIGN KEY (`work_request_id`) REFERENCES `sys_work_request` (`id`) ON DELETE CASCADE,
  CONSTRAINT `sys_request_respondent_ibfk_2` FOREIGN KEY (`user_id`) REFERENCES `banqtechcore_user` (`id`) ON DELETE SET NULL
) ENGINE=InnoDB AUTO_INCREMENT=276 DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci ROW_FORMAT=DYNAMIC;

-- ----------------------------
-- Records of sys_request_respondent
-- ----------------------------

-- ----------------------------
-- Table structure for sys_route
-- ----------------------------
DROP TABLE IF EXISTS `sys_route`;
CREATE TABLE `sys_route` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `quotation_id` bigint(20) DEFAULT NULL,
  `quotation_cargo_id` bigint(20) DEFAULT NULL,
  `agent_id` bigint(20) DEFAULT NULL,
  `cost` double(10,2) NOT NULL DEFAULT '0.00',
  `route_type` int(11) DEFAULT '1',
  `abbr` varchar(50) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT '',
  `cur_abbr_cost` double DEFAULT '0',
  `cur_mnt_ratio` double DEFAULT '0',
  PRIMARY KEY (`id`) USING BTREE,
  KEY `route_quotation_fk` (`quotation_id`) USING BTREE,
  KEY `quotation_cargo_fk` (`quotation_cargo_id`) USING BTREE,
  CONSTRAINT `quotation_cargo_fk` FOREIGN KEY (`quotation_cargo_id`) REFERENCES `sys_quotation_cargo` (`id`) ON DELETE SET NULL,
  CONSTRAINT `route_quotation_fk` FOREIGN KEY (`quotation_id`) REFERENCES `sys_quotation` (`id`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci ROW_FORMAT=DYNAMIC;

-- ----------------------------
-- Records of sys_route
-- ----------------------------

-- ----------------------------
-- Table structure for sys_route_shipmenttype_rel
-- ----------------------------
DROP TABLE IF EXISTS `sys_route_shipmenttype_rel`;
CREATE TABLE `sys_route_shipmenttype_rel` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `route_id` bigint(20) DEFAULT NULL,
  `shipment_type_id` bigint(20) DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE,
  KEY `route_fk` (`route_id`) USING BTREE,
  KEY `shipment_type_fk` (`shipment_type_id`) USING BTREE,
  CONSTRAINT `route_fk` FOREIGN KEY (`route_id`) REFERENCES `sys_route` (`id`) ON DELETE CASCADE,
  CONSTRAINT `shipment_type_fk` FOREIGN KEY (`shipment_type_id`) REFERENCES `sys_shipment_type` (`id`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci ROW_FORMAT=DYNAMIC;

-- ----------------------------
-- Records of sys_route_shipmenttype_rel
-- ----------------------------

-- ----------------------------
-- Table structure for sys_shipment_type
-- ----------------------------
DROP TABLE IF EXISTS `sys_shipment_type`;
CREATE TABLE `sys_shipment_type` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `shipment_name` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT NULL,
  `shipment_icon` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci ROW_FORMAT=DYNAMIC;

-- ----------------------------
-- Records of sys_shipment_type
-- ----------------------------

-- ----------------------------
-- Table structure for sys_task
-- ----------------------------
DROP TABLE IF EXISTS `sys_task`;
CREATE TABLE `sys_task` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `parent_id` bigint(20) DEFAULT NULL,
  `name` varchar(1000) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT NULL,
  `begin_date` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  `end_date` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  `description` text CHARACTER SET utf8 COLLATE utf8_unicode_ci,
  `customer_id` bigint(20) DEFAULT NULL,
  `taskcontainer_id` bigint(20) DEFAULT NULL,
  `task_template_id` bigint(20) DEFAULT NULL,
  `task_template_header_id` bigint(20) DEFAULT NULL,
  `created_date` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  `modi_date` timestamp NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `is_done` int(11) DEFAULT '0',
  `task_id` bigint(20) DEFAULT NULL,
  `order_id` int(11) DEFAULT '0',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE KEY `task_id` (`task_id`) USING BTREE,
  KEY `task_template_header_id` (`task_template_header_id`) USING BTREE,
  CONSTRAINT `sys_task_ibfk_1` FOREIGN KEY (`task_template_header_id`) REFERENCES `sys_task_templateheader` (`id`) ON DELETE CASCADE,
  CONSTRAINT `sys_task_ibfk_2` FOREIGN KEY (`task_id`) REFERENCES `sys_task` (`id`) ON DELETE SET NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci ROW_FORMAT=DYNAMIC;

-- ----------------------------
-- Records of sys_task
-- ----------------------------

-- ----------------------------
-- Table structure for sys_taskgroup
-- ----------------------------
DROP TABLE IF EXISTS `sys_taskgroup`;
CREATE TABLE `sys_taskgroup` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `sys_org_id` bigint(20) DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci ROW_FORMAT=DYNAMIC;

-- ----------------------------
-- Records of sys_taskgroup
-- ----------------------------

-- ----------------------------
-- Table structure for sys_tasktemplate_customer_rel
-- ----------------------------
DROP TABLE IF EXISTS `sys_tasktemplate_customer_rel`;
CREATE TABLE `sys_tasktemplate_customer_rel` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `task_template_id` bigint(20) DEFAULT NULL,
  `customer_id` bigint(20) DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci ROW_FORMAT=DYNAMIC;

-- ----------------------------
-- Records of sys_tasktemplate_customer_rel
-- ----------------------------

-- ----------------------------
-- Table structure for sys_task_action
-- ----------------------------
DROP TABLE IF EXISTS `sys_task_action`;
CREATE TABLE `sys_task_action` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `action_name` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT NULL,
  `action_description` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT NULL,
  `created_date` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  `modi_date` timestamp NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `action_href` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT NULL,
  `function_name` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci ROW_FORMAT=DYNAMIC;

-- ----------------------------
-- Records of sys_task_action
-- ----------------------------

-- ----------------------------
-- Table structure for sys_task_action_rel
-- ----------------------------
DROP TABLE IF EXISTS `sys_task_action_rel`;
CREATE TABLE `sys_task_action_rel` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `action_id` bigint(20) DEFAULT NULL,
  `task_id` bigint(20) DEFAULT NULL,
  `create_date` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  `modi_date` timestamp NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci ROW_FORMAT=DYNAMIC;

-- ----------------------------
-- Records of sys_task_action_rel
-- ----------------------------

-- ----------------------------
-- Table structure for sys_task_comment
-- ----------------------------
DROP TABLE IF EXISTS `sys_task_comment`;
CREATE TABLE `sys_task_comment` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `comment_description` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT NULL,
  `user_id` bigint(20) DEFAULT NULL,
  `task_id` bigint(20) DEFAULT NULL,
  `created_date` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  `modi_date` timestamp NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`) USING BTREE,
  KEY `task_id` (`task_id`) USING BTREE,
  KEY `user_id` (`user_id`) USING BTREE,
  CONSTRAINT `sys_task_comment_ibfk_1` FOREIGN KEY (`task_id`) REFERENCES `sys_task` (`id`) ON DELETE CASCADE,
  CONSTRAINT `sys_task_comment_ibfk_2` FOREIGN KEY (`user_id`) REFERENCES `banqtechcore_user` (`id`) ON DELETE CASCADE
) ENGINE=InnoDB AUTO_INCREMENT=17 DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci ROW_FORMAT=DYNAMIC;

-- ----------------------------
-- Records of sys_task_comment
-- ----------------------------

-- ----------------------------
-- Table structure for sys_task_detail
-- ----------------------------
DROP TABLE IF EXISTS `sys_task_detail`;
CREATE TABLE `sys_task_detail` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `task_detail_name` varchar(1000) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT NULL,
  `is_done` int(11) DEFAULT '0',
  `task_id` bigint(20) DEFAULT NULL,
  `created_date` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  `modi_date` timestamp NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci ROW_FORMAT=DYNAMIC;

-- ----------------------------
-- Records of sys_task_detail
-- ----------------------------

-- ----------------------------
-- Table structure for sys_task_template
-- ----------------------------
DROP TABLE IF EXISTS `sys_task_template`;
CREATE TABLE `sys_task_template` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `task_template_name` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT NULL,
  `task_template_code` varchar(50) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT NULL,
  `istemplate` int(11) DEFAULT '0',
  `created_date` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  `modi_date` timestamp NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `copyed_code` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT NULL,
  `is_active` int(11) DEFAULT '1',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci ROW_FORMAT=DYNAMIC;

-- ----------------------------
-- Records of sys_task_template
-- ----------------------------

-- ----------------------------
-- Table structure for sys_task_templateheader
-- ----------------------------
DROP TABLE IF EXISTS `sys_task_templateheader`;
CREATE TABLE `sys_task_templateheader` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `task_header_name` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT NULL,
  `task_template_id` bigint(20) DEFAULT NULL,
  `created_date` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  `modi_date` timestamp NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  `order_id` int(11) DEFAULT '0',
  PRIMARY KEY (`id`) USING BTREE,
  KEY `template_key` (`task_template_id`) USING BTREE,
  CONSTRAINT `template_key` FOREIGN KEY (`task_template_id`) REFERENCES `sys_task_template` (`id`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci ROW_FORMAT=DYNAMIC;

-- ----------------------------
-- Records of sys_task_templateheader
-- ----------------------------

-- ----------------------------
-- Table structure for sys_temp_user
-- ----------------------------
DROP TABLE IF EXISTS `sys_temp_user`;
CREATE TABLE `sys_temp_user` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `user_name` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT '',
  `user_password` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT '',
  `user_phone` varchar(50) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT '',
  `user_first_name` varchar(50) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT '',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci ROW_FORMAT=DYNAMIC;

-- ----------------------------
-- Records of sys_temp_user
-- ----------------------------

-- ----------------------------
-- Table structure for sys_user_task_rel
-- ----------------------------
DROP TABLE IF EXISTS `sys_user_task_rel`;
CREATE TABLE `sys_user_task_rel` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `user_id` bigint(20) DEFAULT NULL,
  `task_id` bigint(20) DEFAULT NULL,
  `is_mail_sent` int(11) DEFAULT '0',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci ROW_FORMAT=DYNAMIC;

-- ----------------------------
-- Records of sys_user_task_rel
-- ----------------------------

-- ----------------------------
-- Table structure for sys_work_request
-- ----------------------------
DROP TABLE IF EXISTS `sys_work_request`;
CREATE TABLE `sys_work_request` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `org_id` bigint(20) DEFAULT NULL,
  `customer_id` bigint(20) DEFAULT NULL,
  `transport_type_id` bigint(20) DEFAULT NULL,
  `cat_id` bigint(20) DEFAULT NULL,
  `req_number` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT NULL,
  `name` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT NULL,
  `payment_type_id` bigint(20) DEFAULT NULL,
  `is_clearance` int(11) DEFAULT '0',
  `task_template_id` bigint(20) DEFAULT NULL,
  `payment_type` int(11) DEFAULT '1',
  `load_date` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  `created_date` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  `modi_date` timestamp NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`) USING BTREE,
  KEY `template_key_req` (`task_template_id`) USING BTREE,
  CONSTRAINT `template_key_req` FOREIGN KEY (`task_template_id`) REFERENCES `sys_task_template` (`id`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci ROW_FORMAT=DYNAMIC;

-- ----------------------------
-- Records of sys_work_request
-- ----------------------------

-- ----------------------------
-- Table structure for taskcontainer_cstation_rel
-- ----------------------------
DROP TABLE IF EXISTS `taskcontainer_cstation_rel`;
CREATE TABLE `taskcontainer_cstation_rel` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `taskcontainer_id` bigint(20) DEFAULT NULL,
  `dstation_id` bigint(20) DEFAULT NULL,
  `planned_date` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  `actual_date` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci ROW_FORMAT=DYNAMIC;

-- ----------------------------
-- Records of taskcontainer_cstation_rel
-- ----------------------------

-- ----------------------------
-- Table structure for testdto
-- ----------------------------
DROP TABLE IF EXISTS `testdto`;
CREATE TABLE `testdto` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `name` varchar(50) CHARACTER SET utf8 COLLATE utf8_unicode_ci DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci ROW_FORMAT=DYNAMIC;

-- ----------------------------
-- Records of testdto
-- ----------------------------

-- ----------------------------
-- Table structure for testt
-- ----------------------------
DROP TABLE IF EXISTS `testt`;
CREATE TABLE `testt` (
  `name` varchar(5) COLLATE utf8_unicode_ci DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci;

-- ----------------------------
-- Records of testt
-- ----------------------------
INSERT INTO `testt` VALUES ('Peter');

-- ----------------------------
-- Table structure for workrequest_dstation_rel
-- ----------------------------
DROP TABLE IF EXISTS `workrequest_dstation_rel`;
CREATE TABLE `workrequest_dstation_rel` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `work_request_id` bigint(20) DEFAULT NULL,
  `dstation_id` bigint(20) DEFAULT NULL,
  `planned_date` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  `actual_date` timestamp NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci ROW_FORMAT=DYNAMIC;

-- ----------------------------
-- Records of workrequest_dstation_rel
-- ----------------------------

-- ----------------------------
-- Table structure for workrequest_shipment_type_rel
-- ----------------------------
DROP TABLE IF EXISTS `workrequest_shipment_type_rel`;
CREATE TABLE `workrequest_shipment_type_rel` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `shipment_type_id` bigint(20) DEFAULT NULL,
  `work_request_id` bigint(20) DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE,
  KEY `shipment_type_id` (`shipment_type_id`) USING BTREE,
  KEY `work_request_id` (`work_request_id`) USING BTREE,
  CONSTRAINT `workrequest_shipment_type_rel_ibfk_1` FOREIGN KEY (`shipment_type_id`) REFERENCES `sys_shipment_type` (`id`) ON DELETE CASCADE,
  CONSTRAINT `workrequest_shipment_type_rel_ibfk_2` FOREIGN KEY (`work_request_id`) REFERENCES `sys_work_request` (`id`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8 COLLATE=utf8_unicode_ci ROW_FORMAT=DYNAMIC;

-- ----------------------------
-- Records of workrequest_shipment_type_rel
-- ----------------------------

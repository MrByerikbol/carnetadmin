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

 Date: 27/12/2019 14:32:52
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
  `datecreated` timestamp(0) NOT NULL DEFAULT CURRENT_TIMESTAMP,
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
  `datemodified` timestamp(0) NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP(0),
  `datecreated` timestamp(0) NOT NULL DEFAULT CURRENT_TIMESTAMP,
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
) ENGINE = InnoDB AUTO_INCREMENT = 26 CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Compact;

-- ----------------------------
-- Table structure for banqtechcore_userrolerel
-- ----------------------------
DROP TABLE IF EXISTS `banqtechcore_userrolerel`;
CREATE TABLE `banqtechcore_userrolerel`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `role_id` bigint(20) NULL DEFAULT NULL,
  `user_id` bigint(20) NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 71 CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Compact;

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
  `created_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP,
  `modi_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP(0),
  `user_id` bigint(20) NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `product_id`(`product_id`) USING BTREE,
  INDEX `rel_id`(`rel_id`) USING BTREE,
  CONSTRAINT `bay_delproduct_rel_detail_ibfk_1` FOREIGN KEY (`product_id`) REFERENCES `del_delivery_product` (`id`) ON DELETE CASCADE ON UPDATE RESTRICT,
  CONSTRAINT `bay_delproduct_rel_detail_ibfk_2` FOREIGN KEY (`rel_id`) REFERENCES `del_deliveryproduct_rel` (`id`) ON DELETE CASCADE ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 1 CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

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
  `created_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP,
  `modi_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP(0),
  `cat_name` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT '',
  `user_id` bigint(20) NULL DEFAULT NULL,
  `update_user_id` bigint(20) NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 10 CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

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
  `created_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP,
  `modi_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP(0),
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
  `created_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP,
  `modi_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP(0),
  `loan_accept_user_id` bigint(20) NULL DEFAULT NULL,
  `comp_date` timestamp(0) NULL DEFAULT NULL,
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `user_id`(`user_id`) USING BTREE,
  INDEX `del_id`(`del_id`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for bay_warehouse_product_out_rel
-- ----------------------------
DROP TABLE IF EXISTS `bay_warehouse_product_out_rel`;
CREATE TABLE `bay_warehouse_product_out_rel`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `created_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP,
  `modi_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP(0),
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
) ENGINE = InnoDB AUTO_INCREMENT = 14 CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for bay_warehouse_product_static_rel
-- ----------------------------
DROP TABLE IF EXISTS `bay_warehouse_product_static_rel`;
CREATE TABLE `bay_warehouse_product_static_rel`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `created_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP,
  `modi_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP(0),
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
) ENGINE = InnoDB AUTO_INCREMENT = 39 CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for del_delivery
-- ----------------------------
DROP TABLE IF EXISTS `del_delivery`;
CREATE TABLE `del_delivery`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `created_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP,
  `modi_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP(0),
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
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `user_id`(`user_id`) USING BTREE,
  INDEX `reg_user_id`(`reg_user_id`) USING BTREE,
  CONSTRAINT `del_delivery_ibfk_1` FOREIGN KEY (`user_id`) REFERENCES `banqtechcore_user` (`id`) ON DELETE SET NULL ON UPDATE RESTRICT,
  CONSTRAINT `del_delivery_ibfk_2` FOREIGN KEY (`reg_user_id`) REFERENCES `banqtechcore_user` (`id`) ON DELETE SET NULL ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 112 CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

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
  `created_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP,
  `modi_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP(0),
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
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `cat_id`(`cat_id`) USING BTREE,
  CONSTRAINT `del_delivery_product_ibfk_1` FOREIGN KEY (`cat_id`) REFERENCES `bay_product_category` (`id`) ON DELETE SET NULL ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 20 CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for del_delivery_shop
-- ----------------------------
DROP TABLE IF EXISTS `del_delivery_shop`;
CREATE TABLE `del_delivery_shop`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `address` varchar(500) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT '',
  `phone` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT '',
  `created_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP,
  `modi_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP(0),
  `name` varchar(250) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT '',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 10 CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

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
  `hasDetail` int(11) NULL DEFAULT 0,
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `del_deliveryproduct_rel_ibfk_1`(`delivery_id`) USING BTREE,
  CONSTRAINT `del_deliveryproduct_rel_ibfk_1` FOREIGN KEY (`delivery_id`) REFERENCES `del_delivery` (`id`) ON DELETE CASCADE ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 131 CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for del_user_product_rel
-- ----------------------------
DROP TABLE IF EXISTS `del_user_product_rel`;
CREATE TABLE `del_user_product_rel`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `product_id` bigint(20) NULL DEFAULT NULL,
  `user_id` bigint(20) NULL DEFAULT NULL,
  `product_count` int(11) NULL DEFAULT 0,
  `created_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP,
  `modi_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP(0),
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
) ENGINE = InnoDB AUTO_INCREMENT = 19 CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for del_warehouse_product_rel
-- ----------------------------
DROP TABLE IF EXISTS `del_warehouse_product_rel`;
CREATE TABLE `del_warehouse_product_rel`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `product_id` bigint(20) NULL DEFAULT NULL,
  `warehouse_id` bigint(20) NULL DEFAULT NULL,
  `product_count` int(11) NULL DEFAULT 0,
  `modi_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP(0),
  `created_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP,
  `pre_count` int(11) NULL DEFAULT 0,
  `product_price` double NULL DEFAULT 0,
  `charge_date` timestamp(0) NULL DEFAULT NULL,
  `is_new` int(11) NULL DEFAULT 1,
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `product_id`(`product_id`) USING BTREE,
  INDEX `warehouse_id`(`warehouse_id`) USING BTREE,
  CONSTRAINT `del_warehouse_product_rel_ibfk_1` FOREIGN KEY (`product_id`) REFERENCES `del_delivery_product` (`id`) ON DELETE CASCADE ON UPDATE RESTRICT,
  CONSTRAINT `del_warehouse_product_rel_ibfk_2` FOREIGN KEY (`warehouse_id`) REFERENCES `del_warehouse` (`id`) ON DELETE CASCADE ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 71 CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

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
  `datecreated` timestamp(0) NOT NULL DEFAULT CURRENT_TIMESTAMP,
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
  `date_created` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP,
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
  `load_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP,
  `begin_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP,
  `duration_day` int(11) NULL DEFAULT 0,
  `end_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP,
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
  `ddd` timestamp(0) NOT NULL DEFAULT CURRENT_TIMESTAMP,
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
  `created_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP,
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
) ENGINE = InnoDB AUTO_INCREMENT = 276 CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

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
  `begin_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP,
  `end_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP,
  `description` text CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL,
  `customer_id` bigint(20) NULL DEFAULT NULL,
  `taskcontainer_id` bigint(20) NULL DEFAULT NULL,
  `task_template_id` bigint(20) NULL DEFAULT NULL,
  `task_template_header_id` bigint(20) NULL DEFAULT NULL,
  `created_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP,
  `modi_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP(0),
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
  `created_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP,
  `modi_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP(0),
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
  `create_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP,
  `modi_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP(0),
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
  `created_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP,
  `modi_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP(0),
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `task_id`(`task_id`) USING BTREE,
  INDEX `user_id`(`user_id`) USING BTREE,
  CONSTRAINT `sys_task_comment_ibfk_1` FOREIGN KEY (`task_id`) REFERENCES `sys_task` (`id`) ON DELETE CASCADE ON UPDATE RESTRICT,
  CONSTRAINT `sys_task_comment_ibfk_2` FOREIGN KEY (`user_id`) REFERENCES `banqtechcore_user` (`id`) ON DELETE CASCADE ON UPDATE RESTRICT
) ENGINE = InnoDB AUTO_INCREMENT = 17 CHARACTER SET = utf8 COLLATE = utf8_unicode_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for sys_task_detail
-- ----------------------------
DROP TABLE IF EXISTS `sys_task_detail`;
CREATE TABLE `sys_task_detail`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `task_detail_name` varchar(1000) CHARACTER SET utf8 COLLATE utf8_unicode_ci NULL DEFAULT NULL,
  `is_done` int(11) NULL DEFAULT 0,
  `task_id` bigint(20) NULL DEFAULT NULL,
  `created_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP,
  `modi_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP(0),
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
  `created_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP,
  `modi_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP(0),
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
  `created_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP,
  `modi_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP(0),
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
  `load_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP,
  `created_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP,
  `modi_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP(0),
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
  `planned_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP,
  `actual_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP,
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
-- Table structure for workrequest_dstation_rel
-- ----------------------------
DROP TABLE IF EXISTS `workrequest_dstation_rel`;
CREATE TABLE `workrequest_dstation_rel`  (
  `id` bigint(20) NOT NULL AUTO_INCREMENT,
  `work_request_id` bigint(20) NULL DEFAULT NULL,
  `dstation_id` bigint(20) NULL DEFAULT NULL,
  `planned_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP,
  `actual_date` timestamp(0) NULL DEFAULT CURRENT_TIMESTAMP,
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

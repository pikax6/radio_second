/*
 Navicat Premium Data Transfer

 Source Server         : docker
 Source Server Type    : MySQL
 Source Server Version : 80045
 Source Host           : localhost:3306
 Source Schema         : my_project_db

 Target Server Type    : MySQL
 Target Server Version : 80045
 File Encoding         : 65001

 Date: 29/03/2026 16:19:05
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for reg_alloc
-- ----------------------------
DROP TABLE IF EXISTS `reg_alloc`;
CREATE TABLE `reg_alloc`  (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `version_id` bigint NOT NULL COMMENT '对应法规版本（关联reg_version.id）',
  `region_code` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '区域代码：CN_MAINLAND/ITU_R3/HK/MO',
  `freq_from_mhz` decimal(18, 6) NOT NULL COMMENT '起始频率（MHz）',
  `freq_to_mhz` decimal(18, 6) NOT NULL COMMENT '终止频率（MHz）',
  `services_text` text CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '业务列表原文（含主要/次要标识、括号等原始格式）',
  `is_primary_hint` tinyint NULL DEFAULT NULL COMMENT '0 是/1 否',
  `remark` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '备注',
  `created_at` datetime NOT NULL COMMENT '创建时间',
  `updated_at` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `is_deleted` tinyint NOT NULL COMMENT '0 默认/1 删除',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_alloc_v_region_freq`(`version_id`, `region_code`, `freq_from_mhz`, `freq_to_mhz`) USING BTREE COMMENT '按版本、区域、频率起止搜索',
  CONSTRAINT `reg_alloc_version_id_fk` FOREIGN KEY (`version_id`) REFERENCES `reg_version` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for reg_alloc_footnote
-- ----------------------------
DROP TABLE IF EXISTS `reg_alloc_footnote`;
CREATE TABLE `reg_alloc_footnote`  (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `alloc_id` bigint NOT NULL COMMENT '频率划分主表ID',
  `footnote_id` bigint NOT NULL,
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `reg_alloc_footnote_alloc_id_fk`(`alloc_id`) USING BTREE,
  INDEX `reg_alloc_footnote_footnote_id_fk`(`footnote_id`) USING BTREE,
  CONSTRAINT `reg_alloc_footnote_alloc_id_fk` FOREIGN KEY (`alloc_id`) REFERENCES `reg_alloc` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT,
  CONSTRAINT `reg_alloc_footnote_footnote_id_fk` FOREIGN KEY (`footnote_id`) REFERENCES `reg_footnote` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for reg_footnote
-- ----------------------------
DROP TABLE IF EXISTS `reg_footnote`;
CREATE TABLE `reg_footnote`  (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `version_id` bigint NOT NULL COMMENT '对应法规版本（关联reg_version.id）',
  `footnote_code` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '脚注号 如5.150/CHN18',
  `footnote_type` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '脚注类型 如ITU/CHN',
  `text` longtext CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '脚注全文',
  `effective_desc` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '适用描述',
  `create_at` datetime NOT NULL COMMENT '创建时间',
  `update_at` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `is_deleted` tinyint NOT NULL COMMENT '0 默认/1 删除',
  PRIMARY KEY (`id`) USING BTREE,
  INDEX `idx_reg_footnote_version`(`version_id`, `footnote_code`, `footnote_type`) USING BTREE COMMENT '按法规版本、脚注号、脚注类型搜索',
  CONSTRAINT `reg_footnote_version_id_fk` FOREIGN KEY (`version_id`) REFERENCES `reg_version` (`id`) ON DELETE RESTRICT ON UPDATE RESTRICT
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Table structure for reg_version
-- ----------------------------
DROP TABLE IF EXISTS `reg_version`;
CREATE TABLE `reg_version`  (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '版本ID',
  `version_code` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '版本号，如2018/2023',
  `title` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NOT NULL COMMENT '法规标题',
  `publish_date` date NOT NULL COMMENT '发布日期',
  `effective_date` date NOT NULL COMMENT '施行日期',
  `status` tinyint NOT NULL COMMENT '0 历史/1 现行有效/2 失效/3 草稿',
  `source_file` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '导入源文件标识',
  `checksum` varchar(255) CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci NULL DEFAULT NULL COMMENT '源文件校验值',
  `created_by` bigint NOT NULL COMMENT '创建人',
  `created_at` datetime NOT NULL COMMENT '创建时间',
  `updated_at` datetime NULL DEFAULT NULL COMMENT '更新时间',
  `is_deleted` tinyint NOT NULL COMMENT '0 默认/1 删除',
  PRIMARY KEY (`id`) USING BTREE,
  UNIQUE INDEX `uk_version_code`(`version_code`) USING BTREE
) ENGINE = InnoDB CHARACTER SET = utf8mb4 COLLATE = utf8mb4_0900_ai_ci ROW_FORMAT = Dynamic;

SET FOREIGN_KEY_CHECKS = 1;

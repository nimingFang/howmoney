-- ============================================================
-- 数字牧羊人（Digital Shepherd）数据库初始化脚本
-- 版本：v1.0
-- ============================================================

CREATE DATABASE IF NOT EXISTS howmoney
    DEFAULT CHARACTER SET utf8mb4
    DEFAULT COLLATE utf8mb4_unicode_ci;

USE howmoney;

-- ============================================================
-- 1. 分类表（category）
-- ============================================================
DROP TABLE IF EXISTS `bill`;
DROP TABLE IF EXISTS `subscription`;
DROP TABLE IF EXISTS `category`;

CREATE TABLE `category` (
    `id`          BIGINT       NOT NULL AUTO_INCREMENT  COMMENT '分类ID（主键）',
    `name`        VARCHAR(32)  NOT NULL                 COMMENT '分类名称',
    `icon`        VARCHAR(64)  DEFAULT NULL             COMMENT '分类图标标识（前端图标库名称）',
    `sort_order`  INT          NOT NULL DEFAULT 0       COMMENT '排序号（越小越靠前）',
    `create_time` DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '最近更新时间',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_name` (`name`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='订阅分类表';


-- ============================================================
-- 2. 订阅表（subscription）
-- ============================================================
CREATE TABLE `subscription` (
    `id`             BIGINT        NOT NULL AUTO_INCREMENT  COMMENT '订阅ID（主键）',
    `name`           VARCHAR(64)   NOT NULL                 COMMENT '订阅服务名称',
    `category_id`    BIGINT        NOT NULL                 COMMENT '关联分类ID',
    `amount`         DECIMAL(10,2) NOT NULL                 COMMENT '单次扣费金额（单位：元）',
    `billing_cycle`  VARCHAR(16)   NOT NULL DEFAULT 'MONTHLY' COMMENT '计费周期：MONTHLY-按月 / QUARTERLY-按季 / YEARLY-按年',
    `next_bill_date` DATE          NOT NULL                 COMMENT '下次扣费日期',
    `status`         TINYINT       NOT NULL DEFAULT 1       COMMENT '状态：0-暂停 / 1-正常',
    `icon`           VARCHAR(64)   DEFAULT NULL             COMMENT '服务图标标识',
    `url`            VARCHAR(255)  DEFAULT NULL             COMMENT '服务官网或管理页链接',
    `remark`         VARCHAR(255)  DEFAULT NULL             COMMENT '备注信息',
    `is_deleted`     TINYINT       NOT NULL DEFAULT 0       COMMENT '逻辑删除标志：0-未删除 / 1-已删除',
    `create_time`    DATETIME      NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time`    DATETIME      NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '最近更新时间',
    PRIMARY KEY (`id`),
    KEY `idx_category_id` (`category_id`),
    KEY `idx_next_bill_date` (`next_bill_date`),
    KEY `idx_is_deleted` (`is_deleted`),
    CONSTRAINT `fk_subscription_category` FOREIGN KEY (`category_id`) REFERENCES `category` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='订阅管理表';


-- ============================================================
-- 3. 扣费记录表（bill）
-- ============================================================
CREATE TABLE `bill` (
    `id`              BIGINT        NOT NULL AUTO_INCREMENT  COMMENT '扣费记录ID（主键）',
    `subscription_id` BIGINT        NOT NULL                 COMMENT '关联订阅ID',
    `amount`          DECIMAL(10,2) NOT NULL                 COMMENT '实际扣费金额（单位：元）',
    `billed_date`     DATE          NOT NULL                 COMMENT '扣费日期',
    `status`          TINYINT       NOT NULL DEFAULT 0       COMMENT '扣费状态：0-待处理 / 1-成功 / 2-失败',
    `remark`          VARCHAR(255)  DEFAULT NULL             COMMENT '备注（失败原因等）',
    `create_time`     DATETIME      NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time`     DATETIME      NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '最近更新时间',
    PRIMARY KEY (`id`),
    KEY `idx_subscription_id` (`subscription_id`),
    KEY `idx_billed_date` (`billed_date`),
    CONSTRAINT `fk_bill_subscription` FOREIGN KEY (`subscription_id`) REFERENCES `subscription` (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci COMMENT='扣费记录表';


-- ============================================================
-- 初始测试数据（DML）
-- ============================================================

-- -------------------------------------------------------
-- 分类数据（5 条）
-- -------------------------------------------------------
INSERT INTO `category` (`id`, `name`, `icon`, `sort_order`) VALUES
(1, '流媒体',     'icon-video',    1),
(2, '音乐',       'icon-music',    2),
(3, '生产力工具',  'icon-tool',     3),
(4, '云服务器',    'icon-cloud',    4),
(5, 'AI大模型API', 'icon-ai',       5);


-- -------------------------------------------------------
-- 订阅数据（7 条）
-- -------------------------------------------------------
INSERT INTO `subscription` (`id`, `name`, `category_id`, `amount`, `billing_cycle`, `next_bill_date`, `status`, `icon`, `url`, `remark`) VALUES
(1, 'Netflix 高级版',     1,  22.99, 'MONTHLY',  '2026-06-18', 1, 'icon-netflix',   'https://www.netflix.com/account',       '四人共享家庭方案'),
(2, 'Spotify Premium',    2,  15.99, 'MONTHLY',  '2026-06-22', 1, 'icon-spotify',   'https://www.spotify.com/account',       '个人订阅'),
(3, 'ChatGPT Plus',       5,  20.00, 'MONTHLY',  '2026-06-15', 1, 'icon-chatgpt',   'https://chat.openai.com/',              'GPT-4 使用权'),
(4, '阿里云 ECS 2核4G',   4,  68.00, 'MONTHLY',  '2026-07-01', 1, 'icon-aliyun',    'https://ecs.console.aliyun.com/',       '个人博客服务器'),
(5, 'GitHub Copilot',     3,  10.00, 'MONTHLY',  '2026-06-20', 1, 'icon-github',    'https://github.com/settings/billing',  '代码助手年付月摊'),
(6, 'YouTube Premium',    1,  19.99, 'MONTHLY',  '2026-06-25', 0, 'icon-youtube',   'https://www.youtube.com/premium',       '已暂停，下月考虑恢复'),
(7, 'Claude Pro',         5,  20.00, 'MONTHLY',  '2026-06-14', 1, 'icon-claude',    'https://claude.ai/upgrade',             'Anthropic 订阅');


-- -------------------------------------------------------
-- 扣费记录数据（为前 5 条订阅各生成 2 条历史记录）
-- -------------------------------------------------------
INSERT INTO `bill` (`id`, `subscription_id`, `amount`, `billed_date`, `status`, `remark`) VALUES
-- Netflix
(1,  1, 22.99, '2026-05-18', 1, '自动扣费成功'),
(2,  1, 22.99, '2026-04-18', 1, '自动扣费成功'),
-- Spotify
(3,  2, 15.99, '2026-05-22', 1, '自动扣费成功'),
(4,  2, 15.99, '2026-04-22', 1, '自动扣费成功'),
-- ChatGPT Plus
(5,  3, 20.00, '2026-05-15', 1, '自动扣费成功'),
(6,  3, 20.00, '2026-04-15', 2, '信用卡余额不足，扣费失败'),
-- 阿里云 ECS
(7,  4, 68.00, '2026-05-01', 1, '自动扣费成功'),
(8,  4, 68.00, '2026-04-01', 1, '自动扣费成功'),
-- GitHub Copilot
(9,  5, 10.00, '2026-05-20', 1, '自动扣费成功'),
(10, 5, 10.00, '2026-04-20', 1, '自动扣费成功'),
-- Claude Pro（仅一条，上月刚开通）
(11, 7, 20.00, '2026-05-14', 1, '首月扣费，自动扣费成功');

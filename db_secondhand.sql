-- 文件路径：db_secondhand.sql
-- 校园二手交易平台数据库脚本（MySQL 8.0，字符集 utf8mb4）
-- 使用方法：在 Navicat 或命令行中整体执行本文件

SET NAMES utf8mb4;

-- 1. 创建数据库
CREATE DATABASE IF NOT EXISTS db_secondhand DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci;
USE db_secondhand;

-- 2. 删除旧表（按依赖顺序删除，方便重复执行本脚本）
DROP TABLE IF EXISTS t_message;
DROP TABLE IF EXISTS t_favorite;
DROP TABLE IF EXISTS t_goods;
DROP TABLE IF EXISTS t_category;
DROP TABLE IF EXISTS t_user;

-- 3. 用户表
CREATE TABLE t_user (
  id INT NOT NULL AUTO_INCREMENT COMMENT '用户编号',
  username VARCHAR(50) NOT NULL COMMENT '登录账号',
  password CHAR(32) NOT NULL COMMENT '密码，MD5 32位小写',
  nickname VARCHAR(50) DEFAULT NULL COMMENT '昵称',
  avatar VARCHAR(255) DEFAULT NULL COMMENT '头像图片路径',
  phone VARCHAR(20) DEFAULT NULL COMMENT '手机号',
  role TINYINT NOT NULL DEFAULT 0 COMMENT '角色：0普通用户 1管理员',
  create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '注册时间',
  PRIMARY KEY (id),
  UNIQUE KEY uk_username (username)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci COMMENT='用户表';

-- 4. 分类表
CREATE TABLE t_category (
  id INT NOT NULL AUTO_INCREMENT COMMENT '分类编号',
  name VARCHAR(50) NOT NULL COMMENT '分类名称',
  sort INT NOT NULL DEFAULT 0 COMMENT '排序号，越小越靠前',
  PRIMARY KEY (id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci COMMENT='商品分类表';

-- 5. 商品表
CREATE TABLE t_goods (
  id INT NOT NULL AUTO_INCREMENT COMMENT '商品编号',
  user_id INT NOT NULL COMMENT '发布者用户编号',
  category_id INT NOT NULL COMMENT '分类编号',
  title VARCHAR(100) NOT NULL COMMENT '商品标题',
  price DECIMAL(10,2) NOT NULL DEFAULT 0.00 COMMENT '价格',
  cover VARCHAR(255) DEFAULT NULL COMMENT '封面图片路径',
  content TEXT COMMENT '商品描述',
  status TINYINT NOT NULL DEFAULT 0 COMMENT '状态：0上架 1已成交 2下架',
  create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '发布时间',
  PRIMARY KEY (id),
  KEY idx_user (user_id),
  KEY idx_category (category_id),
  KEY idx_status (status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci COMMENT='商品表';

-- 6. 收藏表（同一用户对同一商品只能收藏一次）
CREATE TABLE t_favorite (
  id INT NOT NULL AUTO_INCREMENT COMMENT '收藏编号',
  user_id INT NOT NULL COMMENT '用户编号',
  goods_id INT NOT NULL COMMENT '商品编号',
  create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '收藏时间',
  PRIMARY KEY (id),
  UNIQUE KEY uk_user_goods (user_id, goods_id),
  KEY idx_goods (goods_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci COMMENT='商品收藏表';

-- 7. 留言表
CREATE TABLE t_message (
  id INT NOT NULL AUTO_INCREMENT COMMENT '留言编号',
  goods_id INT NOT NULL COMMENT '商品编号',
  user_id INT NOT NULL COMMENT '留言用户编号',
  content VARCHAR(500) NOT NULL COMMENT '留言内容',
  create_time DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '留言时间',
  PRIMARY KEY (id),
  KEY idx_goods (goods_id),
  KEY idx_user (user_id)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci COMMENT='商品留言表';

-- 8. 初始分类数据
INSERT INTO t_category (name, sort) VALUES
('教材书籍', 1),
('电子数码', 2),
('生活用品', 3),
('运动户外', 4),
('服饰鞋包', 5),
('其他', 6);

-- 9. 初始管理员账号
-- 账号：admin    密码：admin123（已用 MD5 加密，32位小写）
INSERT INTO t_user (username, password, nickname, role) VALUES
('admin', '0192023a7bbd73250516f069df18b500', '管理员', 1);

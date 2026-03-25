CREATE DATABASE IF NOT EXISTS librarytest DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE librarytest;

DROP TABLE IF EXISTS `item`;
DROP TABLE IF EXISTS `orderinfo`;
DROP TABLE IF EXISTS `book`;
DROP TABLE IF EXISTS `userinfo`;

CREATE TABLE `userinfo` (
  `username` varchar(50) NOT NULL COMMENT '用户名',
  `password` varchar(50) NOT NULL COMMENT '密码',
  `email` varchar(100) DEFAULT NULL COMMENT '邮箱',
  PRIMARY KEY (`username`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户信息表';

CREATE TABLE `book` (
  `bookid` int(11) NOT NULL AUTO_INCREMENT COMMENT '图书ID',
  `bookname` varchar(100) NOT NULL COMMENT '图书名称',
  `price` decimal(10,2) NOT NULL DEFAULT '0.00' COMMENT '单价',
  `stock` int(11) NOT NULL DEFAULT '0' COMMENT '库存',
  `images` varchar(255) DEFAULT NULL COMMENT '图片路径',
  PRIMARY KEY (`bookid`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='图书信息表';

CREATE TABLE `orderinfo` (
  `orderid` int(11) NOT NULL AUTO_INCREMENT COMMENT '订单ID',
  `username` varchar(50) NOT NULL COMMENT '所属用户',
  PRIMARY KEY (`orderid`),
  KEY `fk_order_user` (`username`),
  CONSTRAINT `fk_order_user` FOREIGN KEY (`username`) REFERENCES `userinfo` (`username`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='订单主表';

CREATE TABLE `item` (
  `itemid` int(11) NOT NULL AUTO_INCREMENT COMMENT '订单项ID',
  `orderid` int(11) NOT NULL COMMENT '关联主订单ID',
  `bookid` int(11) NOT NULL COMMENT '关联图书ID',
  `createdate` datetime DEFAULT NULL COMMENT '创建时间',
  `count` int(11) NOT NULL DEFAULT '1' COMMENT '购买数量',
  `price` decimal(10,2) NOT NULL DEFAULT '0.00' COMMENT '购买时单价',
  `totalprice` decimal(10,2) NOT NULL DEFAULT '0.00' COMMENT '总金额',
  `statusinfo` varchar(50) DEFAULT '未完成' COMMENT '状态信息',
  PRIMARY KEY (`itemid`),
  KEY `fk_item_order` (`orderid`),
  KEY `fk_item_book` (`bookid`),
  CONSTRAINT `fk_item_book` FOREIGN KEY (`bookid`) REFERENCES `book` (`bookid`) ON DELETE CASCADE,
  CONSTRAINT `fk_item_order` FOREIGN KEY (`orderid`) REFERENCES `orderinfo` (`orderid`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='订单详情明细表';

-- 插入初始用户数据
INSERT INTO `userinfo` (`username`, `password`, `email`) VALUES 
('admin', 'admin', 'admin@example.com'),
('test', '123456', 'test@example.com');

-- 插入初始图书演示数据 (路径匹配 web/images/book/*)
INSERT INTO `book` (`bookname`, `price`, `stock`, `images`) VALUES 
('Java编程思想', 88.00, 100, 'images/book/book_01.gif'),
('Head First 设计模式', 68.00, 50, 'images/book/book_02.gif'),
('深入理解计算机系统', 128.00, 30, 'images/book/book_03.gif'),
('算法导论', 99.00, 40, 'images/book/book_04.gif'),
('MySQL必知必会', 45.00, 80, 'images/book/book_05.gif');

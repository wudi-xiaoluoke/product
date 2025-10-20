-- MySQL dump 10.13  Distrib 8.0.36, for Win64 (x86_64)
--
-- Host: 127.0.0.1    Database: product_db
-- ------------------------------------------------------
-- Server version	8.0.36

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!50503 SET NAMES utf8mb4 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Table structure for table `admin`
--

DROP TABLE IF EXISTS `admin`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `admin` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '用户ID，主键，自增',
  `name` varchar(32) NOT NULL COMMENT '用户的姓名',
  `username` varchar(32) NOT NULL COMMENT '用户名，用于登录，在系统中唯一',
  `password` varchar(64) NOT NULL COMMENT '用户密码，经过加密存储',
  `phone` varchar(11) NOT NULL COMMENT '用户的手机号码，用于验证和联系',
  `sex` int NOT NULL COMMENT '用户性别，0为男1为女',
  `id_number` varchar(18) DEFAULT NULL COMMENT '用户的身份证号码，用于身份验证，在系统中唯一',
  `role` varchar(10) NOT NULL COMMENT '身份',
  `create_time` datetime DEFAULT (now()) COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '修改时间',
  PRIMARY KEY (`id`),
  UNIQUE KEY `username` (`username`),
  UNIQUE KEY `id_number` (`id_number`)
) ENGINE=InnoDB AUTO_INCREMENT=13 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='存储用户信息的表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `admin`
--

LOCK TABLES `admin` WRITE;
/*!40000 ALTER TABLE `admin` DISABLE KEYS */;
INSERT INTO `admin` VALUES (1,'admin','admin','e10adc3949ba59abbe56e057f20f883e','13845678910',1,'230128200111244379','管理员',NULL,'2025-04-17 18:37:44'),(3,'无敌小洛克','wudi','e10adc3949ba59abbe56e057f20f883e','12345678910',1,NULL,'管理员',NULL,'2025-04-17 18:37:44'),(6,'血制签','xuezhiqian','e10adc3949ba59abbe56e057f20f883e','18345678910',1,NULL,'书记',NULL,'2025-04-17 18:37:44'),(7,'杠杠','杠杠','123456','18145678910',1,NULL,'书记',NULL,'2025-04-17 18:37:44');
/*!40000 ALTER TABLE `admin` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `business`
--

DROP TABLE IF EXISTS `business`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `business` (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '主键id',
  `username` varchar(50) NOT NULL COMMENT '用户名',
  `password` varchar(500) DEFAULT NULL COMMENT '密码',
  `image` varchar(500) DEFAULT NULL COMMENT '头像',
  `phone` varchar(11) DEFAULT NULL COMMENT '手机号',
  `gender` int DEFAULT NULL COMMENT '性别 默认0是女 1是男',
  `role` varchar(20) DEFAULT NULL COMMENT '身份信息 ',
  `authentication` int NOT NULL DEFAULT '0' COMMENT '认证的书记id  0是未认证  ',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '修改时间',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=10 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='商家表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `business`
--

LOCK TABLES `business` WRITE;
/*!40000 ALTER TABLE `business` DISABLE KEYS */;
INSERT INTO `business` VALUES (1,'zhangsan','e10adc3949ba59abbe56e057f20f883e','https://skyout-itheima.oss-cn-beijing.aliyuncs.com/e6d5d5a2-eb24-47c8-8ea5-3cc7bafe1744.jpg','12345678910',1,'扶贫商家',1,'2025-04-17 18:38:38','2025-04-17 18:39:04'),(9,'红红','e10adc3949ba59abbe56e057f20f883e','https://skyout-itheima.oss-cn-beijing.aliyuncs.com/12cb9a19-9ebe-4b36-9044-2db0b1d61b53.jpg','18345678910',0,'普通商家',0,'2025-04-17 21:12:21','2025-04-17 21:12:21');
/*!40000 ALTER TABLE `business` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `category`
--

DROP TABLE IF EXISTS `category`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `category` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键',
  `categoryname` varchar(32) COLLATE utf8mb3_bin NOT NULL COMMENT '分类名称',
  `sort` int NOT NULL DEFAULT '0' COMMENT '顺序',
  `status` int DEFAULT NULL COMMENT '分类状态 0:禁用，1:启用',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime DEFAULT NULL COMMENT '更新时间',
  `create_user` bigint DEFAULT NULL COMMENT '创建人',
  `update_user` bigint DEFAULT NULL COMMENT '修改人',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=23 DEFAULT CHARSET=utf8mb3 COLLATE=utf8mb3_bin COMMENT='分类表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `category`
--

LOCK TABLES `category` WRITE;
/*!40000 ALTER TABLE `category` DISABLE KEYS */;
INSERT INTO `category` VALUES (1,'水果',0,1,NULL,NULL,NULL,NULL),(2,'蔬菜',2,1,NULL,NULL,NULL,NULL),(3,'粮油',1,1,NULL,NULL,NULL,NULL),(4,'茶叶',0,NULL,NULL,NULL,NULL,NULL),(5,'干货',0,NULL,NULL,NULL,NULL,NULL),(6,'水产',0,NULL,NULL,NULL,NULL,NULL),(7,'禽蛋',0,NULL,NULL,NULL,NULL,NULL);
/*!40000 ALTER TABLE `category` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `merchant`
--

DROP TABLE IF EXISTS `merchant`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `merchant` (
  `id` bigint NOT NULL AUTO_INCREMENT,
  `name` varchar(32) DEFAULT NULL,
  `username` varchar(32) DEFAULT NULL,
  `password` varchar(64) DEFAULT NULL,
  `phone` varchar(11) DEFAULT NULL,
  `sex` varchar(2) DEFAULT NULL,
  `id_number` varchar(18) DEFAULT NULL,
  `status` int DEFAULT NULL,
  `creat_time` datetime DEFAULT NULL,
  `update_time` datetime DEFAULT NULL,
  `create_user` bigint DEFAULT NULL,
  `update_user` bigint DEFAULT NULL,
  PRIMARY KEY (`id`),
  UNIQUE KEY `username` (`username`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `merchant`
--

LOCK TABLES `merchant` WRITE;
/*!40000 ALTER TABLE `merchant` DISABLE KEYS */;
/*!40000 ALTER TABLE `merchant` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `orders`
--

DROP TABLE IF EXISTS `orders`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `orders` (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '主键，自增',
  `user_id` bigint DEFAULT NULL COMMENT '用户ID，外键关联到用户表',
  `consignee` varchar(50) DEFAULT NULL COMMENT '收货人姓名',
  `phone` varchar(11) DEFAULT NULL COMMENT '手机号',
  `detail` varchar(200) DEFAULT NULL COMMENT '详细地址信息，具体到门牌号',
  `label` varchar(100) DEFAULT NULL COMMENT '标签',
  `is_default` tinyint(1) DEFAULT NULL COMMENT '是否默认地址，1是0否',
  `price` int DEFAULT NULL COMMENT '金额',
  `status` int DEFAULT '0' COMMENT '订单状态  默认0 是未处理 1是已处理 2是发货  3退款 4已完成 5用户申请取消订单 6用户申请退款',
  `business_id` int DEFAULT NULL COMMENT '商家id',
  `product_id` int DEFAULT NULL COMMENT '商品id',
  `product_number` int DEFAULT NULL,
  `shipping_address` varchar(255) DEFAULT NULL COMMENT '发货地址',
  `note` varchar(255) DEFAULT NULL COMMENT '订单备注',
  `creat_time` datetime DEFAULT (now()) COMMENT '创建时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=77 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='订单表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `orders`
--

LOCK TABLES `orders` WRITE;
/*!40000 ALTER TABLE `orders` DISABLE KEYS */;
INSERT INTO `orders` VALUES (38,1,'鹅蛋与狮子','12345678910','12164946','',0,33,3,1,15,5,NULL,NULL,NULL,'2025-04-17 17:43:34'),(39,1,'狮子与狮子','12345678910','131646464','',0,39,6,1,14,6,NULL,NULL,NULL,'2025-04-17 17:43:34'),(40,1,'张三','12345678910','星星花园','',0,34,1,1,14,7,NULL,NULL,NULL,'2025-04-17 17:43:34'),(41,1,'张三','12345678910','滨海大道','',0,80,1,1,15,8,NULL,NULL,NULL,'2025-04-17 17:43:34'),(44,1,'李四','12345678910','翻斗花园','',0,24,1,1,14,2,NULL,NULL,NULL,'2025-04-17 17:43:34'),(45,1,'王五','12345678910','海河小区','',0,18,1,1,15,2,NULL,NULL,NULL,'2025-04-17 17:43:34'),(46,1,'王五','12345678910','海河小区','',0,15,1,1,14,5,NULL,NULL,NULL,'2025-04-17 17:43:34'),(47,1,'测试1','12345678910','海湖庄园','',0,27,1,1,15,3,NULL,NULL,NULL,'2025-04-17 17:43:34'),(48,1,'测试1','12345678910','海湖庄园','',0,6,3,1,14,2,'海湖庄园',NULL,NULL,'2025-04-17 17:43:34'),(49,1,'三个柿子','12345678910','呵呵呵呵','',0,27,3,1,15,3,'哈哈哈大厦',NULL,NULL,'2025-04-17 17:43:34'),(50,1,'两个柿子','12345678910','琼州大道','',0,18,3,1,15,2,'青青草原',NULL,NULL,'2025-04-17 17:43:34'),(69,1,'李四','18145162744',NULL,NULL,0,300,0,1,14,1,'海科大','海南科技职业大学三号楼','2025-04-25 18:04:16','2025-04-25 18:04:16'),(70,1,'张三','18145162744',NULL,NULL,0,1700,0,NULL,7,1,'海科大','海南科技职业大学','2025-04-25 18:10:47','2025-04-25 18:10:47'),(71,1,'zhangsan','18245162744',NULL,NULL,0,1200,0,NULL,3,2,'海科大','海南科技职业大学','2025-04-25 18:15:41','2025-04-25 18:15:41'),(72,1,'张三','18245162744',NULL,NULL,0,1800,0,1,15,2,'海科大','海南科技职业大学','2025-04-25 18:59:37','2025-04-25 18:59:37'),(73,1,'李四','18245162744',NULL,NULL,0,3600,0,1,15,4,'海科大','海南科技职业大学','2025-04-25 19:00:25','2025-04-25 19:00:25'),(74,1,'zhangsan','18245362766',NULL,NULL,0,1700,0,NULL,7,1,'123456','123456','2025-04-26 09:54:05','2025-04-26 09:54:05'),(75,1,'zhangsan','18245362766',NULL,NULL,0,600,0,NULL,3,1,'123456','123456','2025-04-26 09:54:05','2025-04-26 09:54:05'),(76,1,'zhangsan','18245362766',NULL,NULL,0,600,0,1,14,2,'123456','123456','2025-04-26 09:54:05','2025-04-26 09:54:05');
/*!40000 ALTER TABLE `orders` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `orders_product`
--

DROP TABLE IF EXISTS `orders_product`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `orders_product` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '主键，自增长',
  `order_id` int NOT NULL COMMENT '订单表id',
  `product_id` int NOT NULL COMMENT '商品表id',
  `order_number` int NOT NULL COMMENT '订单商品数量',
  `business_id` int DEFAULT NULL COMMENT '商家id',
  PRIMARY KEY (`id`),
  KEY `orders` (`order_id`),
  KEY `product` (`product_id`),
  KEY `orders_business` (`business_id`),
  CONSTRAINT `orders` FOREIGN KEY (`order_id`) REFERENCES `orders` (`id`),
  CONSTRAINT `orders_business` FOREIGN KEY (`business_id`) REFERENCES `business` (`id`),
  CONSTRAINT `product` FOREIGN KEY (`product_id`) REFERENCES `product` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=46 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `orders_product`
--

LOCK TABLES `orders_product` WRITE;
/*!40000 ALTER TABLE `orders_product` DISABLE KEYS */;
/*!40000 ALTER TABLE `orders_product` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `payorder`
--

DROP TABLE IF EXISTS `payorder`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `payorder` (
  `orderNO` varchar(200) DEFAULT NULL COMMENT '支付订单号',
  `userId` int DEFAULT NULL COMMENT '用户id',
  `amount` float DEFAULT NULL COMMENT '订单金额'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `payorder`
--

LOCK TABLES `payorder` WRITE;
/*!40000 ALTER TABLE `payorder` DISABLE KEYS */;
INSERT INTO `payorder` VALUES ('20250410103123918651637475482E9FF972347332CFF4',1,50),('202504101031349739C7FDCA5C41A89A8C0063EA721EA4',1,50),('20250410103150AFB9E992185844D3816A4D0885DAE9FB',1,30),('20250410103924117DEAE41F774108A4B9EAC8E904FF59',1,30),('202504101040191D5256FAB7634CCDA32882376918439A',1,50),('2025041010445057AFC818EA134BB69F15811B93BE9EB5',1,50),('202504101044549A63492A3FCF4FB5B2C8D7B7F0D65276',1,30),('20250410104746222C36170CE14853A964E95DAABD7929',1,50),('202504101049533F6EE6EC252B474ABC9A195799EBB62E',1,50),('202504101050403B65DAD263314329AE392C5F302B874C',1,50),('202504251900531E1D2E25C3164E9FAEC6D2C8C65EA7A7',1,100),('20250425190839C9AF690550214125B02DCBBFB2D08BDC',1,200),('202504251913401EFD7483662143BABC3E62EAFFE5D2B6',1,100),('20250425191557FFB3C3EB42DE4A0685061095AA4F5103',1,100),('20250425210502479FEB0367C747DD8F937A58F9565B4F',1,200);
/*!40000 ALTER TABLE `payorder` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `product`
--

DROP TABLE IF EXISTS `product`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `product` (
  `id` int NOT NULL AUTO_INCREMENT COMMENT '主键，自增',
  `name` varchar(32) DEFAULT NULL COMMENT '商品名称，唯一',
  `category_id` bigint DEFAULT NULL COMMENT '分类id，逻辑外键',
  `price` int DEFAULT NULL COMMENT '商品价格',
  `image` varchar(255) DEFAULT NULL COMMENT '图片路径',
  `description` varchar(255) DEFAULT NULL COMMENT '商品介绍',
  `status` int DEFAULT '0' COMMENT '售卖状态，1起售0停售2已删除',
  `create_time` datetime DEFAULT NULL COMMENT '创建时间',
  `update_time` datetime DEFAULT NULL COMMENT '最后修改时间',
  `create_user` bigint DEFAULT NULL COMMENT '创建人id',
  `update_user` bigint DEFAULT NULL COMMENT '最后修改人id',
  `business_id` int DEFAULT NULL COMMENT '商家id',
  `number` int DEFAULT NULL COMMENT '商品库存',
  `authentication` tinyint(1) DEFAULT '0' COMMENT '扶贫认证false 是未认证 true是认证',
  PRIMARY KEY (`id`),
  UNIQUE KEY `name` (`name`)
) ENGINE=InnoDB AUTO_INCREMENT=19 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='商品表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `product`
--

LOCK TABLES `product` WRITE;
/*!40000 ALTER TABLE `product` DISABLE KEYS */;
INSERT INTO `product` VALUES (3,'大玉米',1,600,'https://pic.52112.com/180327/180327_49/vo9I8xM0Tb_small.jpg','一个大玉米',1,NULL,NULL,NULL,NULL,NULL,99,0),(7,'绿茶',4,1700,'https://ts1.cn.mm.bing.net/th/id/R-C.d67b242c56b3c6ca9890f86237399784?rik=1g7GweZvsxbMlQ&riu=http%3a%2f%2fseopic.699pic.com%2fphoto%2f50129%2f0445.jpg_wh1200.jpg&ehk=UwgldkxHXitPPf9z9Fp0AXxzYeqvRJTIFvzoNWxs4Gk%3d&risl=&pid=ImgRaw&r=0','清新绿茶',1,NULL,NULL,NULL,NULL,NULL,56,0),(8,'大榴莲',NULL,300,NULL,'一个大榴莲',0,NULL,NULL,NULL,NULL,NULL,78,0),(9,'大批怕',NULL,6000,NULL,'一个大批怕',0,NULL,NULL,NULL,NULL,NULL,99,0),(10,'究极好吃鸭蛋',NULL,8000,NULL,'好吃的鸭蛋',0,NULL,NULL,NULL,NULL,NULL,100,0),(14,'大鹅蛋',7,300,'https://skyout-itheima.oss-cn-beijing.aliyuncs.com/24c0f29a-31b6-44c2-abec-a7c53f9cb96b.jpg','黑天鹅蛋',1,NULL,NULL,NULL,NULL,1,76,0),(15,'大小柿子',1,900,'https://skyout-itheima.oss-cn-beijing.aliyuncs.com/8a0cfd0c-b910-44cc-aa8f-8ebe8d371aae.jpg','巨大的小柿子',0,NULL,NULL,NULL,NULL,1,783,0);
/*!40000 ALTER TABLE `product` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `shoppingcart`
--

DROP TABLE IF EXISTS `shoppingcart`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `shoppingcart` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '购物车记录的唯一标识符，自增长',
  `product_name` varchar(255) NOT NULL COMMENT '商品名称，不能为空',
  `product_image_url` varchar(255) DEFAULT NULL COMMENT '商品图片的URL地址',
  `user_id` bigint NOT NULL COMMENT '用户的唯一标识符，外键关联到用户表',
  `product_id` bigint NOT NULL COMMENT '商品的唯一标识符，外键关联到商品表',
  `quantity` int NOT NULL COMMENT '购买数量，不能为空',
  `price` decimal(10,2) NOT NULL COMMENT '商品单价，单位元，不能为空',
  `created_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP COMMENT '记录创建时间，默认为当前时间',
  `updated_at` timestamp NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '记录更新时间，默认为当前时间，并在记录更新时自动更新',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='购物车表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `shoppingcart`
--

LOCK TABLES `shoppingcart` WRITE;
/*!40000 ALTER TABLE `shoppingcart` DISABLE KEYS */;
/*!40000 ALTER TABLE `shoppingcart` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `users`
--

DROP TABLE IF EXISTS `users`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `users` (
  `id` bigint NOT NULL AUTO_INCREMENT COMMENT '用户ID，主键，自动递增',
  `username` varchar(32) NOT NULL COMMENT '用户姓名，非空',
  `password` varchar(64) DEFAULT NULL COMMENT '密码',
  `phone` varchar(11) DEFAULT NULL COMMENT '手机号码，唯一',
  `gender` int DEFAULT NULL COMMENT '性别，可选，一般使用0为"男"或1为"女"表示',
  `id_number` varchar(18) DEFAULT NULL COMMENT '身份证号码，唯一',
  `image` varchar(500) DEFAULT NULL COMMENT '头像路径，可选',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '注册时间，默认为当前时间',
  `update_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '修改时间',
  `balance` int NOT NULL DEFAULT '0' COMMENT '余额',
  PRIMARY KEY (`id`),
  UNIQUE KEY `phone` (`phone`),
  UNIQUE KEY `id_number` (`id_number`)
) ENGINE=InnoDB AUTO_INCREMENT=9 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci COMMENT='用户表';
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `users`
--

LOCK TABLES `users` WRITE;
/*!40000 ALTER TABLE `users` DISABLE KEYS */;
INSERT INTO `users` VALUES (1,'zhangsan','e10adc3949ba59abbe56e057f20f883e','18145162743',0,'230128200211244577','https://skyout-itheima.oss-cn-beijing.aliyuncs.com/e4966010-ab9a-4cd8-9b5c-47c2c109e7e4.jpg','2025-02-09 10:25:20','2025-02-16 16:20:30',399839),(3,'lisi','123456','18145163744',1,'230128200211344576',NULL,'2025-02-20 10:34:33','2025-02-20 10:34:33',7462),(4,'wangwu','e10adc3949ba59abbe56e057f20f883e','18145163844',1,'230328200211344576',NULL,'2025-02-20 10:38:51','2025-02-20 10:38:51',7462),(8,'李四','e10adc3949ba59abbe56e057f20f883e',NULL,NULL,NULL,NULL,'2025-04-17 18:05:34','2025-04-17 18:05:34',0);
/*!40000 ALTER TABLE `users` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2025-05-08 12:00:07

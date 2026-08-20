/*
Navicat MySQL Data Transfer

Source Server         : localhost
Source Server Version : 50717
Source Host           : 127.0.0.1:3306
Source Database       : amazon

Target Server Type    : MYSQL
Target Server Version : 50717
File Encoding         : 65001

Date: 2018-09-03 00:00:14
*/

SET FOREIGN_KEY_CHECKS=0;

-- ----------------------------
-- Table structure for `hwua_cart`
-- ----------------------------
DROP TABLE IF EXISTS `hwua_cart`;
CREATE TABLE `hwua_cart` (
  `ID` varchar(50) NOT NULL,
  `PID` varchar(10) DEFAULT NULL,
  `QUANTITY` varchar(10) DEFAULT NULL,
  `USERID` varchar(10) DEFAULT NULL,
  PRIMARY KEY (`ID`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

-- ----------------------------
-- Records of hwua_cart
-- ----------------------------
INSERT INTO `hwua_cart` VALUES ('041bbbe243fe432fbf5275f46e12fa44', '1', '1', '5');
INSERT INTO `hwua_cart` VALUES ('285ba8bc0b2041879baff5c1c90bc271', '1', '1', '5');
INSERT INTO `hwua_cart` VALUES ('48ffb04714fe48b2828d00ac5ecd3bca', '1', '1', '5');
INSERT INTO `hwua_cart` VALUES ('828e68c70dfb4ce0baf50e58f3f9b777', '11', '1', '5');
INSERT INTO `hwua_cart` VALUES ('89582e24991d47b49ce6c160d01eb40f', '1', '1', '5');
INSERT INTO `hwua_cart` VALUES ('9eea2f7158fe4bfc9c8b990cabd10d2e', '1', '1', '5');
INSERT INTO `hwua_cart` VALUES ('cb950f7de39f4b2caddaa830487434b8', '1', '1', '5');
INSERT INTO `hwua_cart` VALUES ('e13fcad62b6c41e9b9bb1d9df23fa203', '1', '1', '5');

-- ----------------------------
-- Table structure for `hwua_comment`
-- ----------------------------
DROP TABLE IF EXISTS `hwua_comment`;
CREATE TABLE `hwua_comment` (
  `HC_ID` varchar(50) NOT NULL,
  `HC_REPLY` varchar(200) DEFAULT NULL,
  `HC_CONTENT` varchar(200) DEFAULT NULL,
  `HC_CREATE_TIME` timestamp NULL DEFAULT NULL,
  `HC_REPLY_TIME` timestamp NULL DEFAULT NULL,
  `HC_NICK_NAME` varchar(50) DEFAULT NULL,
  `HC_STATE` varchar(20) DEFAULT NULL,
  PRIMARY KEY (`HC_ID`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

-- ----------------------------
-- Records of hwua_comment
-- ----------------------------
INSERT INTO `hwua_comment` VALUES ('1', '最新酷睿笔记本', 'i7超强配置，赶快下手啦!', '2018-05-20 04:35:49', '2018-05-20 04:35:49', '天天', null);
INSERT INTO `hwua_comment` VALUES ('10', '方便', '阿什顿', '2018-05-20 04:35:49', '2018-05-20 04:35:49', '飞飞', null);
INSERT INTO `hwua_comment` VALUES ('2', '团购无忧', '团购上拉手拉手上团购', '2018-05-20 04:35:49', '2018-05-20 04:35:49', '拉手', null);
INSERT INTO `hwua_comment` VALUES ('3', '会员特惠月开始', '积分大返利，机不可失失不再来!', '2018-05-20 04:35:49', '2018-05-20 04:35:49', '会员', null);
INSERT INTO `hwua_comment` VALUES ('4', '加入会员，赢千万大礼包', '我是会员我快乐啦啦啦啦啦', '2018-05-20 04:35:49', '2018-05-20 04:35:49', '我是神', null);
INSERT INTO `hwua_comment` VALUES ('4d9f42e841c346feb17a549c1d763a06', null, '测试留言', '2018-09-02 00:00:00', null, 'admin', null);
INSERT INTO `hwua_comment` VALUES ('5', '赢双旦促销大酬宾', '元旦圣诞超级大礼包等你拿啦', '2018-05-20 04:35:49', '2018-05-20 04:35:49', '双蛋', null);
INSERT INTO `hwua_comment` VALUES ('6', '新年不夜夏，通宵也是开张啦', '新年不夜夏，通宵也是开张啦', '2018-05-20 04:35:49', '2018-05-20 04:35:49', '新年', null);
INSERT INTO `hwua_comment` VALUES ('7', '积分兑换开始了', '积分兑换开始了积分兑换开始了积分兑换开始了', '2018-05-20 04:35:49', '2018-05-20 04:35:49', '兑换', null);
INSERT INTO `hwua_comment` VALUES ('8', '配货通知', '开始配货开始配货开始配货开始配货!', '2018-05-20 04:35:49', '2018-05-20 04:35:49', '配货', '配送在途中');
INSERT INTO `hwua_comment` VALUES ('9', '团购阿迪1折起', '团购阿迪1折起团购阿迪1折起团购阿迪1折起！', '2018-05-20 04:35:49', '2018-05-20 04:35:49', '团购', null);
INSERT INTO `hwua_comment` VALUES ('cc7296276c8142ef867b2828ab192b2e', null, '测试留言', '2018-09-02 00:00:00', null, 'admin', null);

-- ----------------------------
-- Table structure for `hwua_news`
-- ----------------------------
DROP TABLE IF EXISTS `hwua_news`;
CREATE TABLE `hwua_news` (
  `HN_ID` varchar(10) NOT NULL,
  `HN_TITLE` varchar(80) DEFAULT NULL,
  `HN_CONTENT` varchar(1000) DEFAULT NULL,
  `HN_CREATE_TIME` timestamp NULL DEFAULT NULL,
  PRIMARY KEY (`HN_ID`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

-- ----------------------------
-- Records of hwua_news
-- ----------------------------
INSERT INTO `hwua_news` VALUES ('1', '会员特惠月开始', '积分大返利，机不可失失不再来!', '2018-05-20 04:35:49');
INSERT INTO `hwua_news` VALUES ('2', '加入会员，赢千万大礼包', '我是会员我快乐啦啦啦啦啦', '2018-05-20 04:35:49');
INSERT INTO `hwua_news` VALUES ('3', '积分兑换开始了', '积分兑换开始了积分兑换开始了积分兑换开始了', '2018-05-20 04:35:49');
INSERT INTO `hwua_news` VALUES ('4', '配货通知', '开始配货开始配货开始配货开始配货!', '2018-05-20 04:35:49');
INSERT INTO `hwua_news` VALUES ('5', '团购阿迪1折起', '团购阿迪1折起团购阿迪1折起团购阿迪1折起！', '2018-05-20 04:35:49');
INSERT INTO `hwua_news` VALUES ('6', '汇源果汁大甩卖', '甩卖甩卖甩卖甩卖甩卖甩卖', '2018-05-20 04:35:49');
INSERT INTO `hwua_news` VALUES ('7', '苹果手机不要钱', '不要不要钱不要钱不要钱不要钱', '2018-05-20 04:35:49');

-- ----------------------------
-- Table structure for `hwua_order`
-- ----------------------------
DROP TABLE IF EXISTS `hwua_order`;
CREATE TABLE `hwua_order` (
  `HO_ID` varchar(10) NOT NULL,
  `HO_USER_ID` varchar(10) DEFAULT NULL,
  `HO_USER_NAME` varchar(50) DEFAULT NULL,
  `HO_USER_ADDRESS` varchar(200) DEFAULT NULL,
  `HO_CREATE_TIME` date DEFAULT NULL,
  `HO_COST` varchar(10) DEFAULT NULL,
  `HO_STATUS` varchar(6) DEFAULT NULL,
  `HO_TYPE` varchar(6) DEFAULT NULL,
  PRIMARY KEY (`HO_ID`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

-- ----------------------------
-- Records of hwua_order
-- ----------------------------
INSERT INTO `hwua_order` VALUES ('1', '1000', '234', '123', '2018-05-20', '100', '1', '1');
INSERT INTO `hwua_order` VALUES ('10', '1000', '234', '123', '2018-05-20', '100', '1', '1');
INSERT INTO `hwua_order` VALUES ('2', '1001', '朱琦', '重庆', '2018-05-20', '22191', '1', '1');
INSERT INTO `hwua_order` VALUES ('3', '1000', '234', '123', '2018-05-20', '100', '1', '1');
INSERT INTO `hwua_order` VALUES ('4', '1000', '234', '123', '2018-05-20', '100', '1', '1');
INSERT INTO `hwua_order` VALUES ('5', '1000', '234', '123', '2018-05-20', '100', '1', '1');
INSERT INTO `hwua_order` VALUES ('6', '1000', '234', '123', '2018-05-20', '100', '1', '1');
INSERT INTO `hwua_order` VALUES ('7', '1000', '234', '123', '2018-05-20', '100', '1', '1');
INSERT INTO `hwua_order` VALUES ('8', '1000', '234', '123', '2018-05-20', '100', '1', '1');
INSERT INTO `hwua_order` VALUES ('9', '1000', '234', '123', '2018-05-20', '100', '1', '1');

-- ----------------------------
-- Table structure for `hwua_order_detail`
-- ----------------------------
DROP TABLE IF EXISTS `hwua_order_detail`;
CREATE TABLE `hwua_order_detail` (
  `HOD_ID` varchar(10) NOT NULL,
  `HO_ID` varchar(10) DEFAULT NULL,
  `HP_ID` varchar(10) DEFAULT NULL,
  `HOD_QUANTITY` varchar(10) DEFAULT NULL,
  `HOD_COST` varchar(10) DEFAULT NULL,
  PRIMARY KEY (`HOD_ID`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

-- ----------------------------
-- Records of hwua_order_detail
-- ----------------------------

-- ----------------------------
-- Table structure for `hwua_product`
-- ----------------------------
DROP TABLE IF EXISTS `hwua_product`;
CREATE TABLE `hwua_product` (
  `HP_ID` varchar(10) NOT NULL,
  `HP_NAME` varchar(50) DEFAULT NULL,
  `HP_DESCRIPTION` varchar(100) DEFAULT NULL,
  `HP_PRICE` varchar(10) DEFAULT NULL,
  `HP_STOCK` varchar(10) DEFAULT NULL,
  `HPC_ID` varchar(10) DEFAULT NULL,
  `HPC_CHILD_ID` varchar(10) DEFAULT NULL,
  `HP_FILE_NAME` varchar(200) DEFAULT NULL,
  PRIMARY KEY (`HP_ID`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

-- ----------------------------
-- Records of hwua_product
-- ----------------------------
INSERT INTO `hwua_product` VALUES ('1', '乐扣普通型保鲜盒圣诞7件套', '圣诞7件套', '69', '2000', '12', '7', 'images/product/2.jpg');
INSERT INTO `hwua_product` VALUES ('10', '德菲丝巧克力', '巧克力500g/盒', '108', '100', '10', '10', 'images/product/1.jpg');
INSERT INTO `hwua_product` VALUES ('11', '乐扣普通型保鲜盒圣诞7件套', '圣诞7件套', '69', '2000', '12', '7', 'images/product/2.jpg');
INSERT INTO `hwua_product` VALUES ('12', '欧珀莱均衡保湿四件套', '均衡保湿四件套', '279', '50', '3', '8', 'images/product/3.jpg');
INSERT INTO `hwua_product` VALUES ('13', '联想笔记本电脑 高速独立显存', '高速独立显存 I7处理器', '4199', '50', '16', '16', 'images/product/4.jpg');
INSERT INTO `hwua_product` VALUES ('14', '上衣', '红色上衣', '199', '100', '6', '19', 'images/product/clothes2.jpg');
INSERT INTO `hwua_product` VALUES ('15', 'Genius925纯银施华洛世奇水晶吊坠', '华洛世奇水晶吊坠', '69', '50', '13', '12', 'images/product/6.jpg');
INSERT INTO `hwua_product` VALUES ('16', '利仁2018M福满堂电饼铛 好用实惠', '福满堂电饼铛 好用实惠', '268', '50', '30', '15', 'images/product/7.jpg');
INSERT INTO `hwua_product` VALUES ('17', '达派高档拉杆箱20寸 经典款式', '高档拉杆箱20寸 经典款式', '198', '50', '14', '14', 'images/product/8.jpg');
INSERT INTO `hwua_product` VALUES ('18', '爱国者MP4 全屏触摸多格式播放 4G', '全屏触摸多格式播放 4G', '289', '50', '11', '11', 'images/product/0.jpg');
INSERT INTO `hwua_product` VALUES ('19', '多美滋金装金盾3阶段幼儿配方奶粉', '金盾3阶段幼儿配方奶粉', '186', '50', '31', '10', 'images/product/10.jpg');
INSERT INTO `hwua_product` VALUES ('2', '欧珀莱均衡保湿四件套', '均衡保湿四件套', '279', '50', '3', '8', 'images/product/3.jpg');
INSERT INTO `hwua_product` VALUES ('20', '上衣', '夹克', '99', '100', '6', '19', 'images/product/clothes3.jpg');
INSERT INTO `hwua_product` VALUES ('21', '上衣', '粉色上衣', '96', '100', '6', '19', 'images/product/clothes5.jpg');
INSERT INTO `hwua_product` VALUES ('22', '上衣', '灰色上衣', '299', '100', '6', '19', 'images/product/clothes6.jpg');
INSERT INTO `hwua_product` VALUES ('23', '上衣', '红色上衣', '199', '100', '6', '19', 'images/product/clothes7.jpg');
INSERT INTO `hwua_product` VALUES ('24', '上衣', '银色上衣', '599', '100', '6', '19', 'images/product/clothes8.jpg');
INSERT INTO `hwua_product` VALUES ('25', '上衣', '蓝色上衣', '399', '100', '6', '19', 'images/product/clothes9.jpg');
INSERT INTO `hwua_product` VALUES ('26', '上衣', '浅蓝色上衣', '499', '100', '6', '19', 'images/product/clothes10.jpg');
INSERT INTO `hwua_product` VALUES ('27', '上衣', '白色上衣', '68', '100', '6', '19', 'images/product/clothes4.jpg');
INSERT INTO `hwua_product` VALUES ('28', '皮鞋', '黑色皮鞋', '299', '100', '14', '14', 'images/product/shoes1.jpg');
INSERT INTO `hwua_product` VALUES ('29', '皮鞋', '灰色皮鞋', '299', '100', '14', '14', 'images/product/shoes2.jpg');
INSERT INTO `hwua_product` VALUES ('3', '联想笔记本电脑 高速独立显存', '高速独立显存 I7处理器', '4199', '50', '15', '16', 'images/product/4.jpg');
INSERT INTO `hwua_product` VALUES ('30', '皮鞋', '蓝色皮鞋', '299', '100', '14', '14', 'images/product/shoes3.jpg');
INSERT INTO `hwua_product` VALUES ('31', '皮鞋', '灰色皮鞋', '299', '100', '14', '14', 'images/product/shoes4.jpg');
INSERT INTO `hwua_product` VALUES ('32', '皮鞋', '棕色皮鞋', '299', '100', '14', '14', 'images/product/shoes5.jpg');
INSERT INTO `hwua_product` VALUES ('33', '皮鞋', '黑色皮鞋', '299', '100', '14', '14', 'images/product/shoes6.jpg');
INSERT INTO `hwua_product` VALUES ('34', '皮鞋', '黑色皮鞋', '299', '100', '14', '14', 'images/product/shoes7.jpg');
INSERT INTO `hwua_product` VALUES ('35', '皮鞋', '黑色皮鞋', '299', '100', '14', '14', 'images/product/shoes8.jpg');
INSERT INTO `hwua_product` VALUES ('36', '皮鞋', '黑色皮鞋', '299', '100', '14', '14', 'images/product/shoes9.jpg');
INSERT INTO `hwua_product` VALUES ('37', '皮鞋', '黑色皮鞋', '299', '100', '14', '14', 'images/product/shoes10.jpg');
INSERT INTO `hwua_product` VALUES ('38', '眼镜', '太阳镜', '299', '100', '14', '12', 'images/product/sunglass1.jpg');
INSERT INTO `hwua_product` VALUES ('39', '眼镜', '太阳镜', '299', '100', '14', '12', 'images/product/sunglass2.jpg');
INSERT INTO `hwua_product` VALUES ('4', '德菲丝巧克力', '108.00', '100', '111', '10', '4', 'images/product/1.jpg');
INSERT INTO `hwua_product` VALUES ('40', '眼镜', '太阳镜', '299', '100', '13', '12', 'images/product/sunglass3.jpg');
INSERT INTO `hwua_product` VALUES ('41', '眼镜', '太阳镜', '299', '100', '13', '12', 'images/product/sunglass4.jpg');
INSERT INTO `hwua_product` VALUES ('42', '眼镜', '太阳镜', '299', '100', '13', '12', 'images/product/sunglass5.jpg');
INSERT INTO `hwua_product` VALUES ('43', '眼镜', '太阳镜', '299', '100', '13', '12', 'images/product/sunglass6.jpg');
INSERT INTO `hwua_product` VALUES ('44', '眼镜', '太阳镜', '299', '100', '13', '12', 'images/product/sunglass7.jpg');
INSERT INTO `hwua_product` VALUES ('45', '眼镜', '太阳镜', '299', '100', '13', '12', 'images/product/sunglass8.jpg');
INSERT INTO `hwua_product` VALUES ('46', '眼镜', '太阳镜', '299', '100', '13', '12', 'images/product/sunglass9.jpg');
INSERT INTO `hwua_product` VALUES ('47', '眼镜', '太阳镜', '299', '100', '13', '12', 'images/product/sunglass10.jpg');
INSERT INTO `hwua_product` VALUES ('48', '电视', '彩电', '1299', '100', '11', '15', 'images/product/television1.jpg');
INSERT INTO `hwua_product` VALUES ('49', '电视', '彩电', '1299', '100', '11', '15', 'images/product/television2.jpg');
INSERT INTO `hwua_product` VALUES ('5', 'Genius925纯银施华洛世奇水晶吊坠', '华洛世奇水晶吊坠', '69', '50', '13', '12', 'images/product/6.jpg');
INSERT INTO `hwua_product` VALUES ('50', '电视', '彩电', '2299', '100', '11', '15', 'images/product/television2.jpg');
INSERT INTO `hwua_product` VALUES ('51', '电视', '彩电', '2299', '100', '11', '15', 'images/product/television4.jpg');
INSERT INTO `hwua_product` VALUES ('52', '电视', '彩电', '3299', '100', '11', '15', 'images/product/television5.jpg');
INSERT INTO `hwua_product` VALUES ('53', '电视', '彩电', '2299', '100', '11', '15', 'images/product/television6.jpg');
INSERT INTO `hwua_product` VALUES ('54', '电视', '彩电', '4299', '100', '11', '15', 'images/product/television7.jpg');
INSERT INTO `hwua_product` VALUES ('55', '电视', '彩电', '5299', '100', '11', '15', 'images/product/television8.jpg');
INSERT INTO `hwua_product` VALUES ('56', '电视', '彩电', '2299', '100', '11', '15', 'images/product/television9.jpg');
INSERT INTO `hwua_product` VALUES ('57', '电视', '彩电', '6299', '100', '11', '15', 'images/product/television10.jpg');
INSERT INTO `hwua_product` VALUES ('58', '卡地亚', '见证你的爱情', '22122', '100', '13', '13', 'images/product/20.jpg');
INSERT INTO `hwua_product` VALUES ('59', '卡地亚', '见证你的爱情', '22122', '100', '13', '22', 'images/product/20.jpg');
INSERT INTO `hwua_product` VALUES ('6', '利仁2018M福满堂电饼铛 好用实惠', '福满堂电饼铛 好用实惠', '268', '50', '30', '15', 'images/product/7.jpg');
INSERT INTO `hwua_product` VALUES ('60', '双色球', '来吧', '2', '1000', '20', '20', 'images/product/21.jpg');
INSERT INTO `hwua_product` VALUES ('61', '变形金刚', '大黄蜂', '222', '1000', '32', '17', 'images/product/23.jpg');
INSERT INTO `hwua_product` VALUES ('62', 'GPS', '导航仪', '2222', '1000', '11', '18', 'images/product/24.jpg');
INSERT INTO `hwua_product` VALUES ('7', '达派高档拉杆箱20寸 经典款式', '高档拉杆箱20寸 经典款式', '198', '50', '14', '14', 'images/product/8.jpg');
INSERT INTO `hwua_product` VALUES ('8', '爱国者MP4 全屏触摸多格式播放 4G', '全屏触摸多格式播放 4G', '289', '50', '11', '11', 'images/product/0.jpg');
INSERT INTO `hwua_product` VALUES ('9', '多美滋金装金盾3阶段幼儿配方奶粉', '金盾3阶段幼儿配方奶粉', '186', '50', '31', '10', 'images/product/10.jpg');

-- ----------------------------
-- Table structure for `hwua_product_category`
-- ----------------------------
DROP TABLE IF EXISTS `hwua_product_category`;
CREATE TABLE `hwua_product_category` (
  `HPC_ID` varchar(10) NOT NULL,
  `HPC_NAME` varchar(50) DEFAULT NULL,
  `HPC_PARENT_ID` varchar(10) DEFAULT NULL,
  PRIMARY KEY (`HPC_ID`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

-- ----------------------------
-- Records of hwua_product_category
-- ----------------------------
INSERT INTO `hwua_product_category` VALUES ('1', '图音', '');
INSERT INTO `hwua_product_category` VALUES ('10', '食品', '2');
INSERT INTO `hwua_product_category` VALUES ('11', '手机数码', '2');
INSERT INTO `hwua_product_category` VALUES ('12', '家居首饰', '7');
INSERT INTO `hwua_product_category` VALUES ('13', '手表饰品', '19');
INSERT INTO `hwua_product_category` VALUES ('14', '鞋包', '19');
INSERT INTO `hwua_product_category` VALUES ('15', '家电', '');
INSERT INTO `hwua_product_category` VALUES ('16', '电脑办公', '15');
INSERT INTO `hwua_product_category` VALUES ('17', '玩具文具', '21');
INSERT INTO `hwua_product_category` VALUES ('18', '汽车用品', '2');
INSERT INTO `hwua_product_category` VALUES ('19', '服饰', '');
INSERT INTO `hwua_product_category` VALUES ('2', '百货', '');
INSERT INTO `hwua_product_category` VALUES ('20', '彩票充值', '25');
INSERT INTO `hwua_product_category` VALUES ('21', '品牌', '21');
INSERT INTO `hwua_product_category` VALUES ('22', '团购', '');
INSERT INTO `hwua_product_category` VALUES ('23', '易买社区', '23');
INSERT INTO `hwua_product_category` VALUES ('25', '网络', null);
INSERT INTO `hwua_product_category` VALUES ('28', 'qq', '25');
INSERT INTO `hwua_product_category` VALUES ('3', '化妆品', '8');
INSERT INTO `hwua_product_category` VALUES ('30', '厨房用具', '15');
INSERT INTO `hwua_product_category` VALUES ('31', '婴儿', '9');
INSERT INTO `hwua_product_category` VALUES ('32', '电影', '22');
INSERT INTO `hwua_product_category` VALUES ('4', '音乐', '25');
INSERT INTO `hwua_product_category` VALUES ('5', '运动健康', '7');
INSERT INTO `hwua_product_category` VALUES ('6', '服装', '19');
INSERT INTO `hwua_product_category` VALUES ('7', '家居', '');
INSERT INTO `hwua_product_category` VALUES ('8', '美妆', '');
INSERT INTO `hwua_product_category` VALUES ('9', '母婴', '');

-- ----------------------------
-- Table structure for `hwua_user`
-- ----------------------------
DROP TABLE IF EXISTS `hwua_user`;
CREATE TABLE `hwua_user` (
  `HU_USER_ID` varchar(50) NOT NULL,
  `HU_USER_NAME` varchar(20) DEFAULT NULL,
  `HU_PASSWORD` varchar(20) DEFAULT NULL,
  `HU_SEX` char(2) DEFAULT NULL,
  `HU_BIRTHDAY` date DEFAULT NULL,
  `HU_IDENTITY_CODE` varchar(60) DEFAULT NULL,
  `HU_EMAIL` varchar(80) DEFAULT NULL,
  `HU_MOBILE` varchar(11) DEFAULT NULL,
  `HU_ADDRESS` varchar(200) DEFAULT NULL,
  `HU_STATUS` varchar(6) DEFAULT NULL,
  PRIMARY KEY (`HU_USER_ID`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

-- ----------------------------
-- Records of hwua_user
-- ----------------------------
INSERT INTO `hwua_user` VALUES ('1', '朱琦', '1234', '0', '2018-05-20', '110101199001010001', 'demo0001@example.com', '13800000001', '重庆', '1');
INSERT INTO `hwua_user` VALUES ('2', '朱琅', '1234', '1', '2018-05-20', '110101199001010001', 'demo0001@example.com', '13800000001', '重庆', '1');
INSERT INTO `hwua_user` VALUES ('3', '刁星辰', '1234', '1', '2018-05-20', '123123123123123', 'demo0002@example.com', '12312312312', '东北', '1');
INSERT INTO `hwua_user` VALUES ('4', '刘博', '1234', '0', '2018-05-20', '110101199001010001', 'demo0001@example.com', '13800000001', '北京', '1');
INSERT INTO `hwua_user` VALUES ('5', 'admin', '1234', '0', '2018-05-20', '110101199001010002', 'demo0001@example.com', '13800000001', '上海', '1');
INSERT INTO `hwua_user` VALUES ('5413a66d29fc43dca1c4cd3ee6ce5e4c', 'user', '1234', '0', '1996-04-19', '110101199001010003', 'demo0003@example.com', '13800000002', '天涯', '1');

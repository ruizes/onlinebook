CREATE TABLE `coupon` (
  `id` bigint(20) NOT NULL AUTO_INCREMENT COMMENT '主键',
  `name` varchar(255) NOT NULL COMMENT '优惠卷名称',
  `type` int(11) NOT NULL COMMENT '优惠卷类型 1:满减券 2:折扣券',
  `amount` float DEFAULT NULL COMMENT '优惠金额',
  `discount` float DEFAULT NULL COMMENT '折扣率',
  `min_amount` float DEFAULT NULL COMMENT '满减条件',
  `stock` int(11) NOT NULL COMMENT '库存数量',
  `limit_per_user` int(11) NOT NULL COMMENT '每人限领数量',
  `start_time` datetime NOT NULL COMMENT '开始时间',
  `end_time` datetime NOT NULL COMMENT '结束时间',
  `create_time` datetime DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  PRIMARY KEY (`id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='优惠卷';
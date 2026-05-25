package com.hmall.search.constant;

// 商品MQ常量
public interface ItemMqConstants {
    // 交换机
    String ITEM_EXCHANGE = "item.topic";

    // 队列
    String ITEM_SEARCH_QUEUE = "item.search.queue";

    // routingKey
    String ITEM_SEARCH_KEY = "item.search";
}
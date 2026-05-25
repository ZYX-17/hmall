package com.hmall.search.listener;




import com.hmall.api.client.ItemClient;
import com.hmall.api.dto.ItemDTO;
import com.hmall.search.constant.ItemMqConstants;
import lombok.RequiredArgsConstructor;
import org.elasticsearch.search.SearchService;
import org.springframework.amqp.rabbit.annotation.*;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ItemListener {

    private final ItemClient itemClient;

    // ✅ 在这里直接声明：交换机 + 队列 + 绑定
    @RabbitListener(
            bindings = @QueueBinding(
                    value = @Queue(name = ItemMqConstants.ITEM_SEARCH_QUEUE), // 队列
                    exchange = @Exchange(name = ItemMqConstants.ITEM_EXCHANGE, type = "topic"), // 交换机
                    key = ItemMqConstants.ITEM_SEARCH_KEY // routingKey
            )
    )
    public void listenItemSync(Long itemId) {
        if (itemId == null) return;

        try {
            // 查询商品
            ItemDTO item = itemClient.queryItemById(itemId);

            if (item == null) {
                

            } else {


            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
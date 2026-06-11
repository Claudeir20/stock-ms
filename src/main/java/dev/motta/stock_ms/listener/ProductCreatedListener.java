package dev.motta.stock_ms.listener;

import dev.motta.stock_ms.config.RabbitMQConfig;
import dev.motta.stock_ms.event.consumed.ProductCreatedEvent;
import dev.motta.stock_ms.service.StockService;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ProductCreatedListener {

    private final StockService stockService;

    @RabbitListener(queues = RabbitMQConfig.PRODUCT_CREATED_QUEUE)
    public void listen(ProductCreatedEvent event) {
        stockService.createStockFromProductCreated(event);
    }
}


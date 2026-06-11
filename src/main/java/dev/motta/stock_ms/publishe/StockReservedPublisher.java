package dev.motta.stock_ms.publishe;


import dev.motta.stock_ms.config.RabbitMQConfig;
import dev.motta.stock_ms.event.produced.StockReservedEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class StockReservedPublisher {
    private final RabbitTemplate rabbitTemplate;


    public void  publish(StockReservedEvent event){
        rabbitTemplate.convertAndSend(
                RabbitMQConfig.STOCK_EXCHANGE,
                RabbitMQConfig.STOCK_RESERVED_ROUTING_KEY,
                event
        );
    }
}

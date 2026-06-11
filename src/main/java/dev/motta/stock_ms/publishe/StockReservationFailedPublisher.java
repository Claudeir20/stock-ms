package dev.motta.stock_ms.publishe;

import dev.motta.stock_ms.config.RabbitMQConfig;
import dev.motta.stock_ms.event.produced.StockReservationFailedEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class StockReservationFailedPublisher {

    private final RabbitTemplate rabbitTemplate;

    public void publish(StockReservationFailedEvent event) {
        rabbitTemplate.convertAndSend(
                RabbitMQConfig.STOCK_EXCHANGE,
                RabbitMQConfig.STOCK_RESERVATION_FAILED_ROUTING_KEY,
                event
        );
    }
}

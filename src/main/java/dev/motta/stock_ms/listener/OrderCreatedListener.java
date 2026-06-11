package dev.motta.stock_ms.listener;

import dev.motta.stock_ms.config.RabbitMQConfig;
import dev.motta.stock_ms.event.consumed.OrderCreatedEvent;
import dev.motta.stock_ms.event.produced.StockReservationFailedEvent;
import dev.motta.stock_ms.publishe.StockReservationFailedPublisher;
import dev.motta.stock_ms.service.StockService;
import lombok.RequiredArgsConstructor;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;
@Component
@RequiredArgsConstructor
public class OrderCreatedListener {

    private final StockService stockService;
    private final StockReservationFailedPublisher stockReservationFailedPublisher;

    @RabbitListener(queues = RabbitMQConfig.ORDER_CREATED_QUEUE)
    public void listen(OrderCreatedEvent event) {
        try {
            stockService.reserveStockFromOrderCreated(event);
        } catch (IllegalArgumentException exception) {
            StockReservationFailedEvent failedEvent =
                    StockReservationFailedEvent.fromOrderCreated(
                            event,
                            exception.getMessage()
                    );

            stockReservationFailedPublisher.publish(failedEvent);
        }
    }
}

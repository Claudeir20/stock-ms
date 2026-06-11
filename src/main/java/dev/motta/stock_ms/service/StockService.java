package dev.motta.stock_ms.service;


import dev.motta.stock_ms.event.consumed.OrderCreatedEvent;
import dev.motta.stock_ms.event.consumed.ProductCreatedEvent;
import dev.motta.stock_ms.event.produced.StockReservedEvent;
import dev.motta.stock_ms.model.StockItem;
import dev.motta.stock_ms.model.StockReservation;
import dev.motta.stock_ms.publishe.StockReservedPublisher;
import dev.motta.stock_ms.repository.StockItemRepository;
import dev.motta.stock_ms.repository.StockReservationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StockService {

    private final StockReservationRepository reservationRepository;
    private final StockItemRepository itemRepository;
    private final StockReservedPublisher stockReservedPublisher;

    @Transactional
    public void createStockFromProductCreated(ProductCreatedEvent event) {
        if (itemRepository.existsByProductId(event.productId())) {
            return;
        }

        StockItem stockItem = StockItem.createFromProductCreated(
                event.productId(),
                event.quantity()
        );

        itemRepository.save(stockItem);
    }

    @Transactional
    public void reserveStockFromOrderCreated(OrderCreatedEvent event) {
        if (!reservationRepository.findByOrderId(event.orderId()).isEmpty()) {
            return;
        }

        List<StockReservation> reservations = event.items()
                .stream()
                .map(item -> {
                    StockItem stockItem = itemRepository.findByProductId(item.productId())
                            .orElseThrow(() -> new IllegalArgumentException("Stock item not found for product " + item.productId()));

                    return StockReservation.createFromOrderCreated(
                            stockItem,
                            event.orderId(),
                            item.quantity()
                    );

                })
                .toList();

        reservationRepository.saveAll(reservations);

        StockReservedEvent stockReservedEvent = StockReservedEvent.fromReservations(
                event.orderId(),
                reservations
        );

        stockReservedPublisher.publish(stockReservedEvent);
    }
}

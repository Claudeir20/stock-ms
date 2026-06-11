package dev.motta.stock_ms.repository;

import dev.motta.stock_ms.enums.StockItemStatus;
import dev.motta.stock_ms.model.StockReservation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface StockReservationRepository extends JpaRepository<StockReservation, UUID> {

    List<StockReservation> findByOrderId(UUID orderId);

    List<StockReservation> findByOrderIdAndStatus(UUID orderId, StockItemStatus status);

    Optional<StockReservation> findByOrderIdAndProductId(UUID orderId, UUID productId);

    boolean existsByOrderIdAndProductId(UUID orderId, UUID productId);
}


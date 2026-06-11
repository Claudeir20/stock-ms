package dev.motta.stock_ms.config;


import org.springframework.amqp.core.*;
import org.springframework.amqp.support.converter.JacksonJsonMessageConverter;
import org.springframework.amqp.support.converter.MessageConverter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    public static final String PRODUCT_EXCHANGE = "product.exchange";
    public static final String PRODUCT_CREATED_QUEUE = "stock.product-created.queue";
    public static final String PRODUCT_CREATED_ROUTING_KEY = "product.created";

    public static final String ORDER_EXCHANGE = "order.exchange";
    public static final String ORDER_CREATED_QUEUE = "stock.order-created.queue";
    public static final String ORDER_CREATED_ROUTING_KEY = "order.created";

    public static final String STOCK_EXCHANGE = "stock.exchange";


    public static final String STOCK_RESERVED_QUEUE = "stock.reserved.queue";


    public static final String STOCK_RESERVED_ROUTING_KEY = "stock.reserved";
    public static final String STOCK_RESERVATION_FAILED_QUEUE = "stock.reservation-failed.queue";
    public static final String STOCK_RESERVATION_FAILED_ROUTING_KEY = "stock.reservation.failed";



    @Bean
    public TopicExchange stockExchange() {
        return new TopicExchange(STOCK_EXCHANGE);
    }

    @Bean
    public TopicExchange productExchange() {
        return new TopicExchange(PRODUCT_EXCHANGE);
    }

    @Bean
    public TopicExchange orderExchange() {
        return new TopicExchange(ORDER_EXCHANGE);
    }

    @Bean
    public Queue productCreatedQueue() {
        return QueueBuilder.durable(PRODUCT_CREATED_QUEUE).build();
    }

    @Bean
    public Queue orderCreatedQueue() {
        return QueueBuilder.durable(ORDER_CREATED_QUEUE).build();
    }

    @Bean
    public Queue stockReservedQueue(){
        return QueueBuilder.durable(STOCK_RESERVED_QUEUE).build();
    }

    @Bean
    public Queue stockReservationFailedQueue() {
        return QueueBuilder.durable(STOCK_RESERVATION_FAILED_QUEUE).build();
    }

    @Bean
    public Binding stockReservedBinding(
            Queue stockReservedQueue,
            TopicExchange stockExchange
    ){
        return BindingBuilder
                .bind(stockReservedQueue)
                .to(stockExchange)
                .with(STOCK_RESERVED_ROUTING_KEY);
    }

    @Bean
    public Binding stockReservationFailedBinding(
            Queue stockReservationFailedQueue,
            TopicExchange stockExchange
    ) {
        return BindingBuilder
                .bind(stockReservationFailedQueue)
                .to(stockExchange)
                .with(STOCK_RESERVATION_FAILED_ROUTING_KEY);
    }

    @Bean
    public Binding productCreatedBinding(
            Queue productCreatedQueue,
            TopicExchange productExchange
    ) {
        return BindingBuilder
                .bind(productCreatedQueue)
                .to(productExchange)
                .with(PRODUCT_CREATED_ROUTING_KEY);
    }

    @Bean
    public Binding orderCreatedBinding(
            Queue orderCreatedQueue,
            TopicExchange orderExchange
    ) {
        return BindingBuilder
                .bind(orderCreatedQueue)
                .to(orderExchange)
                .with(ORDER_CREATED_ROUTING_KEY);
    }

    @Bean
    public MessageConverter messageConverter() {
        return new JacksonJsonMessageConverter();
    }
}

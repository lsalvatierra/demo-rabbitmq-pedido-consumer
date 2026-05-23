package pe.edu.cibertec.demorabbitmqpedidoconsumer.config;

import org.springframework.amqp.core.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQConfig {

    public static final String EXCHANGE = "pedidos.exchange";
    public static final String QUEUE = "pedidos.creados.queue";
    public static final String ROUTING_KEY = "pedidos.creados";

    @Bean
    public DirectExchange pedidosExchange() {
        return new DirectExchange(EXCHANGE);
    }

    @Bean
    public Queue pedidosQueue() {
        return new Queue(QUEUE, true);
    }

    @Bean
    public Binding pedidosBinding() {
        return BindingBuilder
                .bind(pedidosQueue())
                .to(pedidosExchange())
                .with(ROUTING_KEY);
    }
}

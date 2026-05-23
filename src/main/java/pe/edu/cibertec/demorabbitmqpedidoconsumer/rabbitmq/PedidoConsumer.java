package pe.edu.cibertec.demorabbitmqpedidoconsumer.rabbitmq;


import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;
import pe.edu.cibertec.demorabbitmqpedidoconsumer.config.RabbitMQConfig;
import pe.edu.cibertec.demorabbitmqpedidoconsumer.dto.PedidoCreadoEvent;

import java.time.LocalDateTime;

@Component
public class PedidoConsumer {

    @RabbitListener(queues = RabbitMQConfig.QUEUE)
    public void consumir(PedidoCreadoEvent event) throws InterruptedException {
        System.out.println("====================================");
        System.out.println("Evento recibido desde RabbitMQ");
        System.out.println("Pedido ID: " + event.pedidoId());
        Thread.sleep(5000);
        System.out.println("Cliente: " + event.cliente());
        System.out.println("Total: " + event.total());
        System.out.println("Fecha: " + event.fechaCreacion());
        System.out.println("Fecha de Atención: " + LocalDateTime.now());
        System.out.println("Acción: Preparando despacho del pedido");
        System.out.println("====================================");
    }
}

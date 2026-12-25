package com.nouha.app;
import org.springframework.stereotype.Component;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.slf4j.*;
@Component public class Consumer {
private static final Logger log=LoggerFactory.getLogger(Consumer.class);

@RabbitListener(queues=MQConfig.QUEUE) public void receive(CustomMessage body){log.info("Message reçu {}",body);}
}

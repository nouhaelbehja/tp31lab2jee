package com.nouha.app;
import org.springframework.stereotype.Component;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.slf4j.*;
@Component public class Consumer {
private static final Logger log=LoggerFactory.getLogger(Consumer.class);
private final UserRepository repository;
public Consumer(UserRepository repository){this.repository=repository;}
@RabbitListener(queues=MQConfig.QUEUE) public void receive(User body){log.info("persisted {}",repository.save(body));}
}

package com.nouha.app;
import org.springframework.web.bind.annotation.*;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
@RestController public class Publisher {
private final RabbitTemplate template;
public Publisher(RabbitTemplate template){this.template=template;}
@PostMapping("/publish") public String publish(@RequestBody CustomMessage body){body.messageId=java.util.UUID.randomUUID().toString();body.messageDate=java.time.Instant.now().toString();template.convertAndSend(MQConfig.EXCHANGE,MQConfig.KEY,body);return "Message Published";}
}

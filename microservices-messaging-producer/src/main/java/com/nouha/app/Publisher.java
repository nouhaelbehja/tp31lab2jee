package com.nouha.app;
import org.springframework.web.bind.annotation.*;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
@RestController public class Publisher {
private final RabbitTemplate template;
public Publisher(RabbitTemplate template){this.template=template;}
@PostMapping("/api/produce") public String publish(@RequestBody User body){template.convertAndSend(MQConfig.EXCHANGE,MQConfig.KEY,body);return "user sent";}
}

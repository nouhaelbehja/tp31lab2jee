package com.nouha.app;
import org.springframework.amqp.core.*;
import org.springframework.amqp.support.converter.*;
import org.springframework.context.annotation.*;
@Configuration public class MQConfig {
public static final String QUEUE="user.queue",EXCHANGE="user.exchange",KEY="user.routingkey";
@Bean public Queue queue(){return new Queue(QUEUE,true);}
@Bean public DirectExchange exchange(){return new DirectExchange(EXCHANGE,true,false);}
@Bean public Binding binding(){return BindingBuilder.bind(queue()).to(exchange()).with(KEY);}
@Bean public MessageConverter converter(){return new Jackson2JsonMessageConverter();}
}

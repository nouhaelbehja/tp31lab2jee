package com.nouha.app;
import org.springframework.amqp.core.*;
import org.springframework.amqp.support.converter.*;
import org.springframework.context.annotation.*;
@Configuration public class MQConfig {
public static final String QUEUE="2ite_micro_message_queue",EXCHANGE="2ite_micro_message_exchange",KEY="message_routingKey";
@Bean public Queue queue(){return new Queue(QUEUE,true);}
@Bean public TopicExchange exchange(){return new TopicExchange(EXCHANGE,true,false);}
@Bean public Binding binding(){return BindingBuilder.bind(queue()).to(exchange()).with(KEY);}
@Bean public MessageConverter converter(){return new Jackson2JsonMessageConverter();}
}

package br.com.cmdev.ibmmq.demo.service;

import br.com.cmdev.ibmmq.demo.domain.Order;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jms.core.JmsClient;
import org.springframework.stereotype.Service;

@Service
public class OrderPublisherService {

    private static final Logger log = LoggerFactory.getLogger(OrderPublisherService.class);

    private final JmsClient jmsClient;
    private final String queueName;

    public OrderPublisherService(JmsClient jmsClient, @Value("${ibm.mq.queue-name}") String queueName) {
        this.jmsClient = jmsClient;
        this.queueName = queueName;
    }

    public void publish(Order order) {
        log.info("Publishing order {} to queue {}", order, queueName);
        this.jmsClient.destination(queueName).send(order);
    }
}

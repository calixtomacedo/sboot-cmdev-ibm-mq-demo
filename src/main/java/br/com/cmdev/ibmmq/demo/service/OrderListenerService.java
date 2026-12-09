package br.com.cmdev.ibmmq.demo.service;

import br.com.cmdev.ibmmq.demo.domain.Order;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jms.annotation.JmsListener;
import org.springframework.stereotype.Service;

@Service
public class OrderListenerService {

    private static final Logger log = LoggerFactory.getLogger(OrderListenerService.class);

    //@JmsListener(destination = "${ibm.mq.queue-name}")
    public void receive(Order order) {
        log.info("Received order from IBM MQ: {}", order);
    }
}
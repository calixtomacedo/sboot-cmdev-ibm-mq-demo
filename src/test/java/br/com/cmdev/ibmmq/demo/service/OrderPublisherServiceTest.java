package br.com.cmdev.ibmmq.demo.service;

import br.com.cmdev.ibmmq.demo.domain.Order;
import br.com.cmdev.ibmmq.demo.domain.Product;
import org.junit.jupiter.api.Test;
import org.springframework.jms.core.JmsClient;

import static org.mockito.Answers.RETURNS_DEEP_STUBS;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verify;

class OrderPublisherServiceTest {

    @Test
    void shouldSendOrderToConfiguredQueue() {
        JmsClient jmsClient = mock(JmsClient.class, RETURNS_DEEP_STUBS);
        var service = new OrderPublisherService(jmsClient, "DEV.QUEUE.1");
        var order = new Order("order-123", new Product(1, "Notebook", "Dev machine", 8500.0));

        service.publish(order);

        verify(jmsClient.destination("DEV.QUEUE.1")).send(order);
    }
}

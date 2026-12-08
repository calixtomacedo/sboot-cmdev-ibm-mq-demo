package br.com.cmdev.ibmmq.demo.rest;

import br.com.cmdev.ibmmq.demo.domain.Order;
import br.com.cmdev.ibmmq.demo.service.OrderPublisherService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(OrderController.class)
class OrderControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private OrderPublisherService orderPublisherService;

    @Test
    void shouldCreateAndPublishOrder() throws Exception {
        String payload = """
                {
                  "id": 1,
                  "name": "Notebook",
                  "description": "Dev machine",
                  "price": 8500.0
                }
                """;

        mockMvc.perform(post("/v1/api/order")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(payload))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").isNotEmpty())
                .andExpect(jsonPath("$.product.id").value(1))
                .andExpect(jsonPath("$.product.name").value("Notebook"))
                .andExpect(jsonPath("$.product.description").value("Dev machine"))
                .andExpect(jsonPath("$.product.price").value(8500.0));

        verify(orderPublisherService).publish(any(Order.class));
    }
}

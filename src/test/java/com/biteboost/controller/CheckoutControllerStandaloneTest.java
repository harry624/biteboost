package com.biteboost.controller;

import com.biteboost.model.PaymentRequest;
import com.biteboost.service.PaymentService;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.Map;

import static org.hamcrest.Matchers.is;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class CheckoutControllerStandaloneTest {

    private static class PaymentServiceStub extends PaymentService {
        private final boolean shouldFail;

        PaymentServiceStub(boolean shouldFail) {
            this.shouldFail = shouldFail;
        }

        @Override
        public Map<String, Object> createPayment(PaymentRequest request) throws Exception {
            if (shouldFail) {
                throw new RuntimeException("Payment failed");
            }
            return Map.of("status", "success", "paymentId", "p123", "receiptUrl", "https://example");
        }
    }

    @Test
    void createPayment_success() throws Exception {
        CheckoutController controller = new CheckoutController(new PaymentServiceStub(false));
        MockMvc mockMvc = MockMvcBuilders.standaloneSetup(controller).build();

        mockMvc.perform(post("/api/checkout")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"sourceId\":\"tok\",\"amount\":500,\"currency\":\"USD\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status", is("success")))
                .andExpect(jsonPath("$.paymentId", is("p123")));
    }

    @Test
    void createPayment_error() throws Exception {
        CheckoutController controller = new CheckoutController(new PaymentServiceStub(true));
        MockMvc mockMvc = MockMvcBuilders.standaloneSetup(controller).build();

        mockMvc.perform(post("/api/checkout")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"sourceId\":\"tok\",\"amount\":500}"))
                .andExpect(status().isInternalServerError())
                .andExpect(jsonPath("$.status", is("error")))
                .andExpect(jsonPath("$.message", is("Payment failed")));
    }
}

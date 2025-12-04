package com.biteboost.service;

import com.biteboost.model.PaymentRequest;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

@Service
public class PaymentService {

    private final String accessToken;
    private final String locationId;
    private final boolean sandbox;
    private final ObjectMapper mapper = new ObjectMapper();
    private final HttpClient client = HttpClient.newHttpClient();

    public PaymentService() {
        this.accessToken = System.getenv().getOrDefault("SQUARE_ACCESS_TOKEN", "EAAAl9PE6wgJ5L_s8tNpiZXrdcfTUd_Wrk7czAutIiV8rswrY0EUkSkV_5geKczs");
        this.locationId = System.getenv().getOrDefault("SQUARE_LOCATION_ID", "LXS9FNJNVXDNA");
        this.sandbox = true;
    }

    public Map<String, Object> createPayment(PaymentRequest request) throws Exception {
        String url = sandbox ? "https://connect.squareupsandbox.com/v2/payments" : "https://connect.squareup.com/v2/payments";

        Map<String, Object> body = new HashMap<>();
        body.put("source_id", request.getSourceId());
        body.put("idempotency_key", UUID.randomUUID().toString());
        body.put("location_id", locationId);
        body.put("note", request.getNote());

        Map<String, Object> amountMoney = new HashMap<>();
        amountMoney.put("amount", request.getAmount());
        amountMoney.put("currency", request.getCurrency() != null ? request.getCurrency() : "USD");
        body.put("amount_money", amountMoney);

        String json = mapper.writeValueAsString(body);
        HttpRequest httpRequest = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .header("Authorization", "Bearer " + accessToken)
                .header("Content-Type", "application/json")
                .header("Accept", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(json, StandardCharsets.UTF_8))
                .build();

        HttpResponse<String> response = client.send(httpRequest, HttpResponse.BodyHandlers.ofString());

        if (response.statusCode() >= 200 && response.statusCode() < 300) {
            JsonNode node = mapper.readTree(response.body());
            String paymentId = node.path("payment").path("id").asText();
            String receipt = node.path("payment").path("receipt_url").asText();
            return Map.of("status", "success", "paymentId", paymentId, "receiptUrl", receipt);
        } else {
            JsonNode node = mapper.readTree(response.body());
            String message = node.path("errors").isArray() && node.path("errors").size() > 0
                    ? node.path("errors").get(0).path("detail").asText()
                    : "Payment failed";
            throw new RuntimeException(message);
        }
    }
}

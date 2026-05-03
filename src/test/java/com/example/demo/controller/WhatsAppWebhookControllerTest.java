package com.example.demo.controller;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.reactive.WebFluxTest;
import org.springframework.test.web.reactive.server.WebTestClient;

import java.util.HashMap;
import java.util.Map;

@WebFluxTest(WhatsAppWebhookController.class)
class WhatsAppWebhookControllerTest {

    @Autowired
    private WebTestClient webTestClient;

    @Test
    void testHealthCheck() {
        webTestClient.get()
                .uri("/api/webhook/whatsapp/health")
                .exchange()
                .expectStatus().isOk()
                .expectBody(String.class).isEqualTo("Service is up and running");
    }

    @Test
    void testVerifyWebhook_Success() {
        String mode = "subscribe";
        String token = "any_token";
        String challenge = "123456789";

        webTestClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/api/webhook/whatsapp")
                        .queryParam("hub.mode", mode)
                        .queryParam("hub.verify_token", token)
                        .queryParam("hub.challenge", challenge)
                        .build())
                .exchange()
                .expectStatus().isOk()
                .expectBody(String.class).isEqualTo(challenge);
    }

    @Test
    void testVerifyWebhook_Failure() {
        webTestClient.get()
                .uri("/api/webhook/whatsapp")
                .exchange()
                .expectStatus().isBadRequest()
                .expectBody(String.class).isEqualTo("Verification failed");
    }

    @Test
    void testHandleWhatsAppEvent_Success() {
        Map<String, Object> payload = new HashMap<>();
        payload.put("object", "whatsapp_business_account");

        webTestClient.post()
                .uri("/api/webhook/whatsapp")
                .bodyValue(payload)
                .exchange()
                .expectStatus().isOk()
                .expectBody(String.class).isEqualTo("EVENT_RECEIVED");
    }
}

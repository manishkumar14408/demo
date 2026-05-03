package com.example.demo.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Mono;

import java.util.Map;

@RestController
@RequestMapping("/api/webhook/whatsapp")
public class WhatsAppWebhookController {

    /**
     * Dummy health check endpoint (GET).
     * Used for local check if application is working or not.
     */
    @GetMapping("/health")
    public Mono<ResponseEntity<String>> healthCheck() {
        return Mono.just(ResponseEntity.ok("Service is up and running"));
    }

    /**
     * WhatsApp Webhook Verification Endpoint (GET).
     * WhatsApp Cloud API sends a GET request to verify the webhook URL.
     */
    @GetMapping
    public Mono<ResponseEntity<String>> verifyWebhook(
            @RequestParam(value = "hub.mode", required = false) String mode,
            @RequestParam(value = "hub.verify_token", required = false) String token,
            @RequestParam(value = "hub.challenge", required = false) String challenge) {

        // For now, returning the challenge directly for verification.
        // In a real scenario, you should verify the token.
        if ("subscribe".equals(mode) && token != null) {
            return Mono.just(ResponseEntity.ok(challenge));
        }
        return Mono.just(ResponseEntity.badRequest().body("Verification failed"));
    }

    /**
     * WhatsApp Webhook Event Handler (POST).
     * This receives incoming messages and other events from WhatsApp.
     */
    @PostMapping
    public Mono<ResponseEntity<String>> handleWhatsAppEvent(@RequestBody Map<String, Object> payload) {
        // Logging the payload (you might want to use a logger in production)
        System.out.println("Received WhatsApp Event: " + payload);

        // Return a 200 OK to acknowledge receipt of the event
        return Mono.just(ResponseEntity.ok("EVENT_RECEIVED"));
    }
}

package com.saurabh.aibot.controller;

import com.saurabh.aibot.model.Review;
import com.saurabh.aibot.service.WebhookService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/webhook")
public class WebhookController {

    private final WebhookService webhookService;

    public WebhookController(WebhookService webhookService) {
        this.webhookService = webhookService;
    }

    @PostMapping
    public ResponseEntity<String> handleWebhook(
            @RequestHeader(value = "X-Hub-Signature-256", required = false) String signature,
            @RequestBody String payload) {

        System.out.println("Signature: " + signature);
        System.out.println("Payload: " + payload);

        boolean processed = webhookService.processWebhook(signature, payload);
        return processed ? ResponseEntity.ok("Processed") : ResponseEntity.badRequest().body("Invalid Signature");
    }


    @GetMapping("/reviews")
    public ResponseEntity<List<Review>> getAllReviews() {
        return ResponseEntity.ok(webhookService.getReviews());
    }

}

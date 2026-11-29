
package soa.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

import soa.dto.SubscriptionRequest;
import soa.dto.SubscriptionResponse;
import soa.service.SubscriptionService;

@RestController
@RequestMapping("/api/subscriptions")
public class SubscriptionController {

    private final SubscriptionService subscriptionService;

    public SubscriptionController(
            SubscriptionService subscriptionService) {

        this.subscriptionService = subscriptionService;
    }

    // Create Subscription
    @PostMapping
    public ResponseEntity<SubscriptionResponse> createSubscription(
            @Valid @RequestBody SubscriptionRequest request) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(subscriptionService.createSubscription(request));
    }

    // Get All Subscriptions
    @GetMapping
    public ResponseEntity<List<SubscriptionResponse>> getAllSubscriptions() {

        return ResponseEntity.ok(
                subscriptionService.getAllSubscriptions());
    }

    // Get Subscription By ID
    @GetMapping("/{id}")
    public ResponseEntity<SubscriptionResponse> getSubscriptionById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                subscriptionService.getSubscriptionById(id));
    }

    // Get Subscriptions By Member ID
    @GetMapping("/member/{memberId}")
    public ResponseEntity<List<SubscriptionResponse>> getSubscriptionsByMemberId(
            @PathVariable Long memberId) {

        return ResponseEntity.ok(
                subscriptionService.getSubscriptionsByMemberId(memberId));
    }

    // Cancel Subscription
    @PutMapping("/{id}/cancel")
    public ResponseEntity<SubscriptionResponse> cancelSubscription(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                subscriptionService.cancelSubscription(id));
    }

    // Renew Subscription
    @PutMapping("/{id}/renew")
    public ResponseEntity<SubscriptionResponse> renewSubscription(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                subscriptionService.renewSubscription(id));
    }
}

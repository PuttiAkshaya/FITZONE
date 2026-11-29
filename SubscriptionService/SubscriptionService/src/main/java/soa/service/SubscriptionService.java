
package soa.service;

import java.time.LocalDate;
import java.util.List;

import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.HttpStatusCodeException;
import org.springframework.web.client.RestTemplate;

import soa.dto.SubscriptionRequest;
import soa.dto.SubscriptionResponse;
import soa.entity.MembershipPlan;
import soa.entity.Subscription;
import soa.exception.MembershipPlanNotFoundException;
import soa.exception.SubscriptionNotFoundException;
import soa.repo.MembershipPlanRepo;
import soa.repo.SubscriptionRepo;

@Service
@Transactional
public class SubscriptionService {

    private final SubscriptionRepo subscriptionRepo;
    private final MembershipPlanRepo planRepo;
    private final RestTemplate restTemplate;

    public SubscriptionService(
            SubscriptionRepo subscriptionRepo,
            MembershipPlanRepo planRepo) {

        this.subscriptionRepo = subscriptionRepo;
        this.planRepo = planRepo;
        this.restTemplate = new RestTemplate();
    }

    // Verify Member Through Member Service
    private void validateMember(Long memberId) {

        String memberServiceUrl =
                "http://localhost:8082/api/members/" + memberId;

        try {

            ResponseEntity<String> response =
                    restTemplate.exchange(
                            memberServiceUrl,
                            HttpMethod.GET,
                            null,
                            String.class
                    );

            if (!response.getStatusCode().is2xxSuccessful()) {
                throw new IllegalArgumentException(
                        "Member not found with ID: " + memberId);
            }

        } catch (HttpStatusCodeException ex) {

            if (ex.getStatusCode().value() == 404) {
                throw new IllegalArgumentException(
                        "Member not found with ID: " + memberId);
            }

            throw new IllegalStateException(
                    "Unable to verify member. Member Service returned: "
                    + ex.getStatusCode());
        }
    }

    // Create Subscription
    public SubscriptionResponse createSubscription(
            SubscriptionRequest request) {

        // First verify member
        validateMember(request.getMemberId());

        // Then verify membership plan
        MembershipPlan plan = planRepo.findById(request.getPlanId())
                .orElseThrow(() ->
                    new MembershipPlanNotFoundException(
                        "Membership plan not found with ID: "
                        + request.getPlanId()));

        if (!plan.isActive()) {
            throw new IllegalArgumentException(
                    "Membership plan is inactive");
        }

        Subscription subscription = new Subscription();

        subscription.setMemberId(request.getMemberId());
        subscription.setPlanId(request.getPlanId());
        subscription.setStartDate(request.getStartDate());

        subscription.setEndDate(
                request.getStartDate().plusMonths(
                        plan.getDurationInMonths()));

        subscription.setStatus("ACTIVE");

        return convertToResponse(
                subscriptionRepo.save(subscription));
    }

    // Get All Subscriptions
    @Transactional(readOnly = true)
    public List<SubscriptionResponse> getAllSubscriptions() {

        return subscriptionRepo.findAll()
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    // Get Subscription By ID
    @Transactional(readOnly = true)
    public SubscriptionResponse getSubscriptionById(Long id) {

        Subscription subscription =
                subscriptionRepo.findById(id)
                .orElseThrow(() ->
                    new SubscriptionNotFoundException(
                        "Subscription not found with ID: " + id));

        return convertToResponse(subscription);
    }

    // Get Subscriptions By Member ID
    @Transactional(readOnly = true)
    public List<SubscriptionResponse> getSubscriptionsByMemberId(
            Long memberId) {

        return subscriptionRepo.findByMemberId(memberId)
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    // Cancel Subscription
    public SubscriptionResponse cancelSubscription(Long id) {

        Subscription subscription =
                subscriptionRepo.findById(id)
                .orElseThrow(() ->
                    new SubscriptionNotFoundException(
                        "Subscription not found with ID: " + id));

        subscription.setStatus("CANCELLED");

        return convertToResponse(
                subscriptionRepo.save(subscription));
    }

    // Renew Subscription
    public SubscriptionResponse renewSubscription(Long id) {

        Subscription subscription =
                subscriptionRepo.findById(id)
                .orElseThrow(() ->
                    new SubscriptionNotFoundException(
                        "Subscription not found with ID: " + id));

        MembershipPlan plan =
                planRepo.findById(subscription.getPlanId())
                .orElseThrow(() ->
                    new MembershipPlanNotFoundException(
                        "Membership plan not found with ID: "
                        + subscription.getPlanId()));

        if (!plan.isActive()) {
            throw new IllegalArgumentException(
                    "Membership plan is inactive");
        }

        LocalDate renewalStartDate = subscription.getEndDate();

        if (renewalStartDate.isBefore(LocalDate.now())) {
            renewalStartDate = LocalDate.now();
        }

        subscription.setStartDate(renewalStartDate);

        subscription.setEndDate(
                renewalStartDate.plusMonths(
                        plan.getDurationInMonths()));

        subscription.setStatus("ACTIVE");

        return convertToResponse(
                subscriptionRepo.save(subscription));
    }

    // Convert Entity To Response DTO
    private SubscriptionResponse convertToResponse(
            Subscription subscription) {

        SubscriptionResponse response =
                new SubscriptionResponse();

        response.setId(subscription.getId());
        response.setMemberId(subscription.getMemberId());
        response.setPlanId(subscription.getPlanId());
        response.setStartDate(subscription.getStartDate());
        response.setEndDate(subscription.getEndDate());
        response.setStatus(subscription.getStatus());
        response.setCreatedAt(subscription.getCreatedAt());

        return response;
    }
}

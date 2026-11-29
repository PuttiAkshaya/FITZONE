
package soa.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import soa.dto.MembershipPlanRequest;
import soa.dto.MembershipPlanResponse;
import soa.service.MembershipPlanService;

@RestController
@RequestMapping("/api/plans")
public class MembershipPlanController {

    private final MembershipPlanService planService;

    public MembershipPlanController(
            MembershipPlanService planService) {
        this.planService = planService;
    }

    // Create Membership Plan
    @PostMapping
    public ResponseEntity<MembershipPlanResponse> createPlan(
            @Valid @RequestBody MembershipPlanRequest request) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(planService.createPlan(request));
    }

    // Get All Plans
    @GetMapping
    public ResponseEntity<List<MembershipPlanResponse>> getAllPlans() {

        return ResponseEntity.ok(planService.getAllPlans());
    }

    // Get Plan By ID
    @GetMapping("/{id}")
    public ResponseEntity<MembershipPlanResponse> getPlanById(
            @PathVariable Long id) {

        return ResponseEntity.ok(planService.getPlanById(id));
    }

    // Update Plan
    @PutMapping("/{id}")
    public ResponseEntity<MembershipPlanResponse> updatePlan(
            @PathVariable Long id,
            @Valid @RequestBody MembershipPlanRequest request) {

        return ResponseEntity.ok(
                planService.updatePlan(id, request));
    }

    // Delete Plan
    @DeleteMapping("/{id}")
    public ResponseEntity<String> deletePlan(
            @PathVariable Long id) {

        planService.deletePlan(id);

        return ResponseEntity.ok(
                "Membership plan deleted successfully");
    }
}


package soa.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import soa.dto.MembershipPlanRequest;
import soa.dto.MembershipPlanResponse;
import soa.entity.MembershipPlan;
import soa.exception.MembershipPlanNotFoundException;
import soa.repo.MembershipPlanRepo;

@Service
@Transactional
public class MembershipPlanService {

    private final MembershipPlanRepo planRepo;

    public MembershipPlanService(MembershipPlanRepo planRepo) {
        this.planRepo = planRepo;
    }

    // Create Membership Plan
    public MembershipPlanResponse createPlan(
            MembershipPlanRequest request) {

        MembershipPlan plan = new MembershipPlan();

        plan.setPlanName(request.getPlanName());
        plan.setDescription(request.getDescription());
        plan.setPrice(request.getPrice());
        plan.setDurationInMonths(request.getDurationInMonths());
        plan.setActive(true);

        return convertToResponse(planRepo.save(plan));
    }

    // Get All Membership Plans
    @Transactional(readOnly = true)
    public List<MembershipPlanResponse> getAllPlans() {

        return planRepo.findAll()
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    // Get Membership Plan By ID
    @Transactional(readOnly = true)
    public MembershipPlanResponse getPlanById(Long id) {

        MembershipPlan plan = planRepo.findById(id)
                .orElseThrow(() ->
                    new MembershipPlanNotFoundException(
                        "Membership plan not found with ID: " + id));

        return convertToResponse(plan);
    }

    // Update Membership Plan
    public MembershipPlanResponse updatePlan(
            Long id, MembershipPlanRequest request) {

        MembershipPlan plan = planRepo.findById(id)
                .orElseThrow(() ->
                    new MembershipPlanNotFoundException(
                        "Membership plan not found with ID: " + id));

        plan.setPlanName(request.getPlanName());
        plan.setDescription(request.getDescription());
        plan.setPrice(request.getPrice());
        plan.setDurationInMonths(request.getDurationInMonths());

        return convertToResponse(planRepo.save(plan));
    }

    // Delete Membership Plan
    public void deletePlan(Long id) {

        MembershipPlan plan = planRepo.findById(id)
                .orElseThrow(() ->
                    new MembershipPlanNotFoundException(
                        "Membership plan not found with ID: " + id));

        planRepo.delete(plan);
    }

    // Convert Entity To Response DTO
    private MembershipPlanResponse convertToResponse(
            MembershipPlan plan) {

        MembershipPlanResponse response =
                new MembershipPlanResponse();

        response.setId(plan.getId());
        response.setPlanName(plan.getPlanName());
        response.setDescription(plan.getDescription());
        response.setPrice(plan.getPrice());
        response.setDurationInMonths(plan.getDurationInMonths());
        response.setActive(plan.isActive());
        response.setCreatedAt(plan.getCreatedAt());

        return response;
    }
}

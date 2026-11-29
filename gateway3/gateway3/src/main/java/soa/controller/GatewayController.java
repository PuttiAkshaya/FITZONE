
package soa.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import soa.service.GatewayService;

@RestController
@RequestMapping("/gateway")
public class GatewayController {

    private final GatewayService GS;

    public GatewayController(GatewayService GS) {
        this.GS = GS;
    }

    // AUTH SERVICE APIs

    @PostMapping("/auth/register")
    public ResponseEntity<String> registerUser(
            @RequestBody String user) {
        return GS.registerUser(user);
    }

    @PostMapping("/auth/login")
    public ResponseEntity<String> loginUser(
            @RequestBody String user) {
        return GS.loginUser(user);
    }

    @GetMapping("/auth/profile")
    public ResponseEntity<String> getAuthProfile(
            @RequestHeader(value = "Authorization", required = false)
            String authorization) {
        return GS.getAuthProfile(authorization);
    }

    // MEMBER APIs

    @PostMapping("/members")
    public ResponseEntity<String> addMember(@RequestBody String member) {
        return GS.addMember(member);
    }

    @GetMapping("/members")
    public ResponseEntity<String> getAllMembers() {
        return GS.getAllMembers();
    }

    @GetMapping("/members/{id}")
    public ResponseEntity<String> getMemberById(@PathVariable Long id) {
        return GS.getMemberById(id);
    }

    @PutMapping("/members/{id}")
    public ResponseEntity<String> updateMember(
            @PathVariable Long id, @RequestBody String member) {
        return GS.updateMember(id, member);
    }

    @DeleteMapping("/members/{id}")
    public ResponseEntity<String> deleteMember(@PathVariable Long id) {
        return GS.deleteMember(id);
    }

    // MEMBERSHIP PLAN APIs

    @PostMapping("/plans")
    public ResponseEntity<String> addPlan(@RequestBody String plan) {
        return GS.addPlan(plan);
    }

    @GetMapping("/plans")
    public ResponseEntity<String> getAllPlans() {
        return GS.getAllPlans();
    }

    @GetMapping("/plans/{id}")
    public ResponseEntity<String> getPlanById(@PathVariable Long id) {
        return GS.getPlanById(id);
    }

    @PutMapping("/plans/{id}")
    public ResponseEntity<String> updatePlan(
            @PathVariable Long id, @RequestBody String plan) {
        return GS.updatePlan(id, plan);
    }

    @DeleteMapping("/plans/{id}")
    public ResponseEntity<String> deletePlan(@PathVariable Long id) {
        return GS.deletePlan(id);
    }

    // SUBSCRIPTION APIs

    @PostMapping("/subscriptions")
    public ResponseEntity<String> addSubscription(
            @RequestBody String subscription) {
        return GS.addSubscription(subscription);
    }

    @GetMapping("/subscriptions")
    public ResponseEntity<String> getAllSubscriptions() {
        return GS.getAllSubscriptions();
    }

    @GetMapping("/subscriptions/{id}")
    public ResponseEntity<String> getSubscriptionById(
            @PathVariable Long id) {
        return GS.getSubscriptionById(id);
    }

    @GetMapping("/subscriptions/member/{memberId}")
    public ResponseEntity<String> getSubscriptionsByMemberId(
            @PathVariable Long memberId) {
        return GS.getSubscriptionsByMemberId(memberId);
    }

    @PutMapping("/subscriptions/{id}/cancel")
    public ResponseEntity<String> cancelSubscription(
            @PathVariable Long id) {
        return GS.cancelSubscription(id);
    }

    @PutMapping("/subscriptions/{id}/renew")
    public ResponseEntity<String> renewSubscription(
            @PathVariable Long id) {
        return GS.renewSubscription(id);
    }

    // ATTENDANCE APIs

    @PostMapping("/attendance/check-in")
    public ResponseEntity<String> checkIn(
            @RequestBody String attendance) {
        return GS.checkIn(attendance);
    }

    @PutMapping("/attendance/{id}/check-out")
    public ResponseEntity<String> checkOut(@PathVariable Long id) {
        return GS.checkOut(id);
    }

    @GetMapping("/attendance")
    public ResponseEntity<String> getAllAttendance() {
        return GS.getAllAttendance();
    }

    @GetMapping("/attendance/{id}")
    public ResponseEntity<String> getAttendanceById(
            @PathVariable Long id) {
        return GS.getAttendanceById(id);
    }

    @GetMapping("/attendance/member/{memberId}")
    public ResponseEntity<String> getAttendanceByMemberId(
            @PathVariable Long memberId) {
        return GS.getAttendanceByMemberId(memberId);
    }

    @GetMapping("/attendance/member/{memberId}/date/{date}")
    public ResponseEntity<String> getAttendanceByMemberAndDate(
            @PathVariable Long memberId,
            @PathVariable String date) {
        return GS.getAttendanceByMemberAndDate(memberId, date);
    }
}

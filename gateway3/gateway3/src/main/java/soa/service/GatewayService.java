
package soa.service;

import java.util.List;

import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpStatusCodeException;
import org.springframework.web.client.RestTemplate;

@Service
public class GatewayService {

    private final DiscoveryClient DC;
    private final RestTemplate RT;

    public GatewayService(DiscoveryClient DC) {
        this.DC = DC;
        this.RT = new RestTemplate();
    }

    private String getServiceUrl(String serviceName) {

        List<ServiceInstance> instances =
                DC.getInstances(serviceName);

        if (instances == null || instances.isEmpty()) {
            throw new RuntimeException(
                    serviceName + " is not available");
        }

        return instances.get(0).getUri().toString();
    }

    // COMMON FORWARD REQUEST WITH ERROR HANDLING
    private ResponseEntity<String> forwardRequest(
            String serviceName,
            String endpoint,
            HttpMethod method,
            String body) {

        String baseUrl = getServiceUrl(serviceName);
        String url = baseUrl + endpoint;

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<String> entity =
                new HttpEntity<>(body, headers);

        try {
            return RT.exchange(
                    url,
                    method,
                    entity,
                    String.class
            );

        } catch (HttpStatusCodeException ex) {

            return ResponseEntity
                    .status(ex.getStatusCode())
                    .body(ex.getResponseBodyAsString());
        }
    }

    // AUTH SERVICE
    private ResponseEntity<String> forwardAuthRequest(
            String endpoint,
            HttpMethod method,
            String body,
            String authorization) {

        String baseUrl = getServiceUrl("AuthService");
        String url = baseUrl + endpoint;

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        if (authorization != null && !authorization.isBlank()) {
            headers.set("Authorization", authorization);
        }

        HttpEntity<String> entity =
                new HttpEntity<>(body, headers);

        try {
            return RT.exchange(
                    url,
                    method,
                    entity,
                    String.class
            );

        } catch (HttpStatusCodeException ex) {

            return ResponseEntity
                    .status(ex.getStatusCode())
                    .body(ex.getResponseBodyAsString());
        }
    }

    public ResponseEntity<String> registerUser(String user) {
        return forwardAuthRequest(
                "/auth/register",
                HttpMethod.POST,
                user,
                null
        );
    }

    public ResponseEntity<String> loginUser(String user) {
        return forwardAuthRequest(
                "/auth/login",
                HttpMethod.POST,
                user,
                null
        );
    }

    public ResponseEntity<String> getAuthProfile(String authorization) {
        return forwardAuthRequest(
                "/auth/profile",
                HttpMethod.GET,
                null,
                authorization
        );
    }

    // MEMBER SERVICE
    public ResponseEntity<String> addMember(String member) {
        return forwardRequest("MemberService",
                "/api/members", HttpMethod.POST, member);
    }

    public ResponseEntity<String> getAllMembers() {
        return forwardRequest("MemberService",
                "/api/members", HttpMethod.GET, null);
    }

    public ResponseEntity<String> getMemberById(Long id) {
        return forwardRequest("MemberService",
                "/api/members/" + id, HttpMethod.GET, null);
    }

    public ResponseEntity<String> updateMember(Long id, String member) {
        return forwardRequest("MemberService",
                "/api/members/" + id, HttpMethod.PUT, member);
    }

    public ResponseEntity<String> deleteMember(Long id) {
        return forwardRequest("MemberService",
                "/api/members/" + id, HttpMethod.DELETE, null);
    }

    // SUBSCRIPTION SERVICE - MEMBERSHIP PLANS
    public ResponseEntity<String> addPlan(String plan) {
        return forwardRequest("SubscriptionService",
                "/api/plans", HttpMethod.POST, plan);
    }

    public ResponseEntity<String> getAllPlans() {
        return forwardRequest("SubscriptionService",
                "/api/plans", HttpMethod.GET, null);
    }

    public ResponseEntity<String> getPlanById(Long id) {
        return forwardRequest("SubscriptionService",
                "/api/plans/" + id, HttpMethod.GET, null);
    }

    public ResponseEntity<String> updatePlan(Long id, String plan) {
        return forwardRequest("SubscriptionService",
                "/api/plans/" + id, HttpMethod.PUT, plan);
    }

    public ResponseEntity<String> deletePlan(Long id) {
        return forwardRequest("SubscriptionService",
                "/api/plans/" + id, HttpMethod.DELETE, null);
    }

    // SUBSCRIPTION SERVICE - SUBSCRIPTIONS
    public ResponseEntity<String> addSubscription(String subscription) {
        return forwardRequest("SubscriptionService",
                "/api/subscriptions", HttpMethod.POST, subscription);
    }

    public ResponseEntity<String> getAllSubscriptions() {
        return forwardRequest("SubscriptionService",
                "/api/subscriptions", HttpMethod.GET, null);
    }

    public ResponseEntity<String> getSubscriptionById(Long id) {
        return forwardRequest("SubscriptionService",
                "/api/subscriptions/" + id, HttpMethod.GET, null);
    }

    public ResponseEntity<String> getSubscriptionsByMemberId(Long memberId) {
        return forwardRequest("SubscriptionService",
                "/api/subscriptions/member/" + memberId,
                HttpMethod.GET, null);
    }

    public ResponseEntity<String> cancelSubscription(Long id) {
        return forwardRequest("SubscriptionService",
                "/api/subscriptions/" + id + "/cancel",
                HttpMethod.PUT, null);
    }

    public ResponseEntity<String> renewSubscription(Long id) {
        return forwardRequest("SubscriptionService",
                "/api/subscriptions/" + id + "/renew",
                HttpMethod.PUT, null);
    }

    // ATTENDANCE SERVICE
    public ResponseEntity<String> checkIn(String attendance) {
        return forwardRequest("AttendanceService",
                "/api/attendance/check-in",
                HttpMethod.POST, attendance);
    }

    public ResponseEntity<String> checkOut(Long id) {
        return forwardRequest("AttendanceService",
                "/api/attendance/" + id + "/check-out",
                HttpMethod.PUT, null);
    }

    public ResponseEntity<String> getAllAttendance() {
        return forwardRequest("AttendanceService",
                "/api/attendance", HttpMethod.GET, null);
    }

    public ResponseEntity<String> getAttendanceById(Long id) {
        return forwardRequest("AttendanceService",
                "/api/attendance/" + id, HttpMethod.GET, null);
    }

    public ResponseEntity<String> getAttendanceByMemberId(Long memberId) {
        return forwardRequest("AttendanceService",
                "/api/attendance/member/" + memberId,
                HttpMethod.GET, null);
    }

    public ResponseEntity<String> getAttendanceByMemberAndDate(
            Long memberId, String date) {

        return forwardRequest("AttendanceService",
                "/api/attendance/member/" + memberId + "/date/" + date,
                HttpMethod.GET, null);
    }
}


package soa.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

import soa.dto.AttendanceRequest;
import soa.dto.AttendanceResponse;
import soa.service.AttendanceService;

@RestController
@RequestMapping("/api/attendance")
public class AttendanceController {

    private final AttendanceService attendanceService;

    public AttendanceController(AttendanceService attendanceService) {
        this.attendanceService = attendanceService;
    }

    // Check In
    @PostMapping("/check-in")
    public ResponseEntity<AttendanceResponse> checkIn(
            @Valid @RequestBody AttendanceRequest request) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(attendanceService.checkIn(request));
    }

    // Check Out
    @PutMapping("/{id}/check-out")
    public ResponseEntity<AttendanceResponse> checkOut(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                attendanceService.checkOut(id));
    }

    // Get All Attendance
    @GetMapping
    public ResponseEntity<List<AttendanceResponse>> getAllAttendance() {

        return ResponseEntity.ok(
                attendanceService.getAllAttendance());
    }

    // Get Attendance By ID
    @GetMapping("/{id}")
    public ResponseEntity<AttendanceResponse> getAttendanceById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                attendanceService.getAttendanceById(id));
    }

    // Get Attendance By Member ID
    @GetMapping("/member/{memberId}")
    public ResponseEntity<List<AttendanceResponse>> getAttendanceByMemberId(
            @PathVariable Long memberId) {

        return ResponseEntity.ok(
                attendanceService.getAttendanceByMemberId(memberId));
    }

    // Get Attendance By Member ID And Date
    @GetMapping("/member/{memberId}/date/{date}")
    public ResponseEntity<AttendanceResponse> getAttendanceByMemberAndDate(
            @PathVariable Long memberId,
            @PathVariable LocalDate date) {

        return ResponseEntity.ok(
                attendanceService.getAttendanceByMemberAndDate(
                        memberId, date));
    }
}

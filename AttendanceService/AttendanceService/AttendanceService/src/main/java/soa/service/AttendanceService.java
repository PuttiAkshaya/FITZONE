
package soa.service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import soa.dto.AttendanceRequest;
import soa.dto.AttendanceResponse;
import soa.entity.Attendance;
import soa.exception.AttendanceNotFoundException;
import soa.repo.AttendanceRepo;

@Service
@Transactional
public class AttendanceService {

    private final AttendanceRepo attendanceRepo;

    public AttendanceService(AttendanceRepo attendanceRepo) {
        this.attendanceRepo = attendanceRepo;
    }

    // Check In
    public AttendanceResponse checkIn(AttendanceRequest request) {

        attendanceRepo.findByMemberIdAndAttendanceDate(
                request.getMemberId(), request.getAttendanceDate())
                .ifPresent(existing -> {
                    throw new IllegalArgumentException(
                            "Attendance already marked for this date");
                });

        Attendance attendance = new Attendance();

        attendance.setMemberId(request.getMemberId());
        attendance.setAttendanceDate(request.getAttendanceDate());
        attendance.setCheckInTime(LocalDateTime.now());
        attendance.setStatus("PRESENT");

        return convertToResponse(attendanceRepo.save(attendance));
    }

    // Check Out
    public AttendanceResponse checkOut(Long id) {

        Attendance attendance = attendanceRepo.findById(id)
                .orElseThrow(() ->
                        new AttendanceNotFoundException(
                                "Attendance not found with ID: " + id));

        if (attendance.getCheckOutTime() != null) {
            throw new IllegalArgumentException(
                    "Member has already checked out");
        }

        attendance.setCheckOutTime(LocalDateTime.now());

        return convertToResponse(attendanceRepo.save(attendance));
    }

    // Get All Attendance
    @Transactional(readOnly = true)
    public List<AttendanceResponse> getAllAttendance() {

        return attendanceRepo.findAll()
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    // Get Attendance By ID
    @Transactional(readOnly = true)
    public AttendanceResponse getAttendanceById(Long id) {

        Attendance attendance = attendanceRepo.findById(id)
                .orElseThrow(() ->
                        new AttendanceNotFoundException(
                                "Attendance not found with ID: " + id));

        return convertToResponse(attendance);
    }

    // Get Attendance By Member ID
    @Transactional(readOnly = true)
    public List<AttendanceResponse> getAttendanceByMemberId(Long memberId) {

        return attendanceRepo.findByMemberId(memberId)
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    // Get Attendance By Member ID And Date
    @Transactional(readOnly = true)
    public AttendanceResponse getAttendanceByMemberAndDate(
            Long memberId, LocalDate date) {

        Attendance attendance =
                attendanceRepo.findByMemberIdAndAttendanceDate(
                        memberId, date)
                .orElseThrow(() ->
                        new AttendanceNotFoundException(
                                "Attendance not found for member ID: "
                                + memberId + " on date: " + date));

        return convertToResponse(attendance);
    }

    // Convert Entity To Response DTO
    private AttendanceResponse convertToResponse(Attendance attendance) {

        AttendanceResponse response = new AttendanceResponse();

        response.setId(attendance.getId());
        response.setMemberId(attendance.getMemberId());
        response.setAttendanceDate(attendance.getAttendanceDate());
        response.setCheckInTime(attendance.getCheckInTime());
        response.setCheckOutTime(attendance.getCheckOutTime());
        response.setStatus(attendance.getStatus());
        response.setCreatedAt(attendance.getCreatedAt());

        return response;
    }
}

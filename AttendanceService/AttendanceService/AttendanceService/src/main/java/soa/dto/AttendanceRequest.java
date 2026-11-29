
package soa.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.NotNull;

public class AttendanceRequest {

    @NotNull(message = "Member ID is required")
    private Long memberId;

    @NotNull(message = "Attendance date is required")
    private LocalDate attendanceDate;

    public AttendanceRequest() {
    }

    public Long getMemberId() {
        return memberId;
    }

    public void setMemberId(Long memberId) {
        this.memberId = memberId;
    }

    public LocalDate getAttendanceDate() {
        return attendanceDate;
    }

    public void setAttendanceDate(LocalDate attendanceDate) {
        this.attendanceDate = attendanceDate;
    }
}

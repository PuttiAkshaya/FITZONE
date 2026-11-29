
package soa.repo;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import soa.entity.Attendance;

@Repository
public interface AttendanceRepo extends JpaRepository<Attendance, Long> {

    List<Attendance> findByMemberId(Long memberId);

    Optional<Attendance> findByMemberIdAndAttendanceDate(
            Long memberId, java.time.LocalDate attendanceDate);
}

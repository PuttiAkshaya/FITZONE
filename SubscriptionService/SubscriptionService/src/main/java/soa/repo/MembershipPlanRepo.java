
package soa.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import soa.entity.MembershipPlan;

@Repository
public interface MembershipPlanRepo extends JpaRepository<MembershipPlan, Long> {

}

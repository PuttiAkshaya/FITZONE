package soa.repo;



import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import soa.entity.Member;

@Repository
public interface MemberRepo extends JpaRepository<Member, Long> {

    Optional<Member> findByEmail(String email);

}
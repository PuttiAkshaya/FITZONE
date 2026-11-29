package soa.repo;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import soa.model.AuthUser;

public interface AuthUserRepo extends JpaRepository<AuthUser, Long> {

    Optional<AuthUser> findByEmail(String email);
}
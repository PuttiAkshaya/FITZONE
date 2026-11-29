package soa.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import soa.model.AuthUser;
import soa.repo.AuthUserRepo;

@Service
public class AuthService {

    private final AuthUserRepo authUserRepo;
    private final PasswordEncoder passwordEncoder;

    public AuthService(AuthUserRepo authUserRepo,
                       PasswordEncoder passwordEncoder) {
        this.authUserRepo = authUserRepo;
        this.passwordEncoder = passwordEncoder;
    }

    public boolean registerUser(String email, String password) {

        if (authUserRepo.findByEmail(email).isPresent()) {
            return false;
        }

        AuthUser user = new AuthUser();
        user.setEmail(email);
        user.setPassword(passwordEncoder.encode(password));

        authUserRepo.save(user);

        return true;
    }

    public boolean validateUser(String email, String password) {

        return authUserRepo.findByEmail(email)
                .map(user -> passwordEncoder.matches(
                        password, user.getPassword()))
                .orElse(false);
    }
}
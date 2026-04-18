package com.predin.service;
import com.predin.model.User;
import com.predin.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
@Service
public class UserService {
    @Autowired private UserRepository repo;
    @Autowired private PasswordEncoder encoder;
    public User register(User u) {
        if (repo.existsByEmail(u.getEmail())) throw new RuntimeException("Email already registered");
        u.setPassword(encoder.encode(u.getPassword()));
        u.setIsActive(1);
        return repo.save(u);
    }
    public User findByEmail(String email) { return repo.findByEmail(email).orElseThrow(()->new RuntimeException("User not found")); }
    public boolean emailExists(String email) { return repo.existsByEmail(email); }
}

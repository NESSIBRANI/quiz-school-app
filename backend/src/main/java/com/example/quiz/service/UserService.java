package com.example.quiz.service;

import com.example.quiz.entity.User;
import com.example.quiz.repository.UserRepository;

import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService implements UserDetailsService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository,
                       PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // REGISTER
   // REGISTER
public User register(String name, String email, String password) {

    // Vérifier si email existe déjà
    if (userRepository.findByEmail(email).isPresent()) {
        throw new RuntimeException("Email déjà utilisé");
    }

    // encoder password
    String encodedPassword = passwordEncoder.encode(password);

    // créer utilisateur
    User user = new User();
    user.setName(name);
    user.setEmail(email);
    user.setPassword(encodedPassword);
    user.setRole(User.Role.STUDENT);

    return userRepository.save(user);
}

    // LOGIN
    public Optional<User> login(String email, String password) {

        Optional<User> user = userRepository.findByEmail(email);

        if (user.isPresent() &&
            passwordEncoder.matches(password, user.get().getPassword())) {
            return user;
        }

        return Optional.empty();
    }

    // SPRING SECURITY LOGIN
   @Override
public UserDetails loadUserByUsername(String email)
        throws UsernameNotFoundException {

    User user = userRepository.findByEmail(email)
            .orElseThrow(() -> new UsernameNotFoundException("User not found"));

    return org.springframework.security.core.userdetails.User
            .withUsername(user.getEmail())
            .password(user.getPassword())
            .authorities("USER")   // ⭐⭐⭐ IMPORTANT
            .build();
}
}

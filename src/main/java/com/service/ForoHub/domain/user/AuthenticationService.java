package com.service.ForoHub.domain.user;

import com.service.ForoHub.domain.profile.ProfileRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.*;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Set;

/**
 * Handles:
 * - User registration (hashing raw passwords with BCrypt)
 * - Loading user details for Spring Security authentication
 */

@Service
@RequiredArgsConstructor
public class AuthenticationService implements UserDetailsService {
    private final UserRepository userRepository;
    private final ProfileRepository profileRepository;
    private final PasswordEncoder passwordEncoder;

    /**
     * Spring Security calls this method during authentication.
     * We use email as the username.
     */

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return userRepository.findByEmail(username)
                .orElseThrow(() -> new UsernameNotFoundException("User not found with username: " + username));
    }

    /**
     * Registers a new user and stores a BCrypt-hashed password in the database.
     */
    public void registerUser(UserRegistrationRequest data) {
        if(userRepository.existsByEmail(data.email())) {
            throw new UsernameNotFoundException("Email already exists!");
        }

        var roleUser = profileRepository.findByName("ROLE_USER")
                .orElseThrow(() -> new UsernameNotFoundException("Role User not found!"));

        //BCrypt hashing (one-way transformation)
        String hashedPassword = passwordEncoder.encode(data.password());
        var newUser = new User(
                null,
                data.name(),
                data.email(),
                hashedPassword,
                Set.of(roleUser)

        );
        userRepository.save(newUser);
    }


}

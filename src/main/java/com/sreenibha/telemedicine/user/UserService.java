package com.sreenibha.telemedicine.user;

import com.sreenibha.telemedicine.auth.dto.RegisterRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public User register(RegisterRequest request) {

        /*User user = new User();

        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(request.getPassword());
        user.setRole(request.getRole());

        return userRepository.save(user);
        */

            User user = new User();

            user.setName(request.getName());
            user.setEmail(request.getEmail());
        user.setPassword(
                passwordEncoder.encode(request.getPassword())
        );
            user.setRole(request.getRole());

            User savedUser = userRepository.save(user);

            System.out.println("Saved user ID: " + savedUser.getId());

            return savedUser;
        }
    }



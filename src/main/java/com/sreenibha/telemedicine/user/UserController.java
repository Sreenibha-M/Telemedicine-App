package com.sreenibha.telemedicine.user;

import com.sreenibha.telemedicine.auth.dto.RegisterRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping("/register")
    public User register(@RequestBody RegisterRequest request) {
        return userService.register(request);
    }
    @GetMapping("/test")
    public String test() {
        return "Controller Working";
    }
}

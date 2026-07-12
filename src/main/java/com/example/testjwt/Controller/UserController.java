package com.example.testjwt.Controller;

import com.example.testjwt.Repository.UserRepository;
import com.example.testjwt.model.Users;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestAttribute;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;

    @GetMapping("/user")
    public void saveUaer(@RequestParam String username ,@RequestParam String userpassword){
        Users user = new Users();
        user.setUsername(username);
        user.setPassword(passwordEncoder.encode(userpassword));
        user.setIsActive(true);
        userRepository.save(user);
    }
}

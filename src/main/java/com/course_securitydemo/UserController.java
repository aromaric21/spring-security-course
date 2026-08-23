package com.course_securitydemo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.JdbcUserDetailsManager;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.sql.DataSource;

@RestController
@RequestMapping("/api")
public class UserController {

    @Autowired
    PasswordEncoder passwordEncoder;
    @Autowired
    DataSource datasource;

    @PostMapping("users")
    public String createUser(@RequestBody String username,
                             @RequestBody String password,
                             @RequestBody String role) {

        JdbcUserDetailsManager userDetailsManager = new JdbcUserDetailsManager(datasource);

        if (userDetailsManager.userExists(username)) {
            return "user already exists";
        }
        UserDetails user = User.withUsername(username).password(passwordEncoder.encode(password)).roles(role).build();
        userDetailsManager.createUser(user);
        return "User created !";
    }
}

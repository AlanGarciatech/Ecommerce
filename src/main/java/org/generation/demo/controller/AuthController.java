package org.generation.demo.controller;

import lombok.AllArgsConstructor;
import org.generation.demo.model.Users;
import org.generation.demo.service.UsersServiceImpl;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path="/api/auth")
@AllArgsConstructor
public class AuthController {
//inyectar el Servicio
    private final UsersServiceImpl usersService;

    @PostMapping(path = "/register") // http://localhost:8080/api/auth/register
    public Users registerUser(@RequestBody Users user) {
        return usersService.addUser(user);
    }

    @PostMapping(path = "/login")
    public boolean loginUser(@RequestBody Users user) {
        return usersService.validateUser(user);
    }
}

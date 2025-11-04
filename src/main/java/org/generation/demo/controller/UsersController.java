package org.generation.demo.controller;

import lombok.AllArgsConstructor;
import org.generation.demo.model.Users;
import org.generation.demo.service.UsersService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/api/users") // http://localhost:8080/api/users
@AllArgsConstructor
public class UsersController {

    private final UsersService usersService;

    /*
     1. getAllUsers
     2. getUserById
     3. updateUserById
     4. deleteUserById
    */

    @GetMapping // http://localhost:8080/api/users
    public List<Users> getAllUsers() {
        return usersService.getAllUsers();
    }

    @GetMapping(path = "/{userId}") // http://localhost:8080/api/users/{id}
    public Users getUserById(@PathVariable("userId") Long id) {
        return usersService.getUserById(id);
    }

    @PutMapping(path = "/{userId}") // http://localhost:8080/api/users/{id}
    public Users updateUserById(@PathVariable("userId") Long id, @RequestBody Users user) {
        return usersService.updateUserById(id, user);
    }

    @DeleteMapping(path = "/{userId}") // http://localhost:8080/api/users/{id}
    public Users deleteUserById(@PathVariable("userId") Long id) {
        return usersService.deleteUserById(id);
    }
}

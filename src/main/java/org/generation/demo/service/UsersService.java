package org.generation.demo.service;

import org.generation.demo.model.Users;
import java.util.List;

public interface UsersService {
//Firma del metodo
    List<Users> getAllUsers();
//firma del metodo
    Users getUserById(Long id);

    Users addUser(Users user);

    Users deleteUserById(Long id);

    Users updateUserById(Long id, Users updatedUser);

    boolean validateUser(Users user);
}
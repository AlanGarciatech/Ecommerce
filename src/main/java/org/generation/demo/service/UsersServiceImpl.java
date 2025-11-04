package org.generation.demo.service;

import lombok.AllArgsConstructor;
import org.generation.demo.model.Users;
import org.generation.demo.repository.UsersRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class UsersServiceImpl implements UsersService {

    public UsersRepository usersRepository;
    public PasswordEncoder passwordEncoder;

    @Override
    public List<Users> getAllUsers() {
        return usersRepository.findAll();
    }

    @Override
    public Users getUserById(Long id) {
        return usersRepository.findById(id).orElseThrow(
                () -> new IllegalArgumentException("No existe el usuario con el id " + id)
        );
    }

    @Override
    public Users addUser(Users user) {
        //1.encriptar la contraseña que viene del usuario
        String encriptedPassword = passwordEncoder.encode(user.getPassword());
        //2.fijar la contraseña encriptada al objeto del usuario.
        user.setPassword(encriptedPassword);
        return usersRepository.save(user);
    }

    @Override
    public Users deleteUserById(Long id) {
        Optional<Users> optionalUser = usersRepository.findById(id);
        if(optionalUser.isEmpty()) throw new IllegalArgumentException("No existe el usuario con el id " + id);
        usersRepository.deleteById(id);
        return optionalUser.get();
    }

    @Override
    public Users updateUserById(Long id, Users updatedUser) {
        Optional<Users> optionalUser = usersRepository.findById(id);
        if(optionalUser.isEmpty()) throw new IllegalArgumentException("No existe el usuario con el id " + id);
        //info guardada en la BD
        Users originalInfo = optionalUser.get();
        if(updatedUser.getName() != null) originalInfo.setName(updatedUser.getName());
        if(updatedUser.getLastName() != null) originalInfo.setLastName(updatedUser.getLastName());
        if(updatedUser.getEmail() != null) originalInfo.setEmail(updatedUser.getEmail());
        if(updatedUser.getPassword() != null) originalInfo.setPassword(passwordEncoder.encode(updatedUser.getPassword()));
        return usersRepository.save(originalInfo);
    }

    @Override
    public boolean validateUser(Users user) {
        Optional<Users> optionalUser = usersRepository.findByEmail(user.getEmail());
        if (optionalUser.isEmpty()) throw new IllegalArgumentException("El correo o la contraseña son incorrectos");
        //Comparamos las contraseñas, primero la contraseña sin encriptar que la petición, y luego la contraseña que tenemos almacenada
        // en la bd, este metodo matches retorna true si coninciden o false si no coinciden
        return passwordEncoder.matches(user.getPassword(), optionalUser.get().getPassword());
    }
}

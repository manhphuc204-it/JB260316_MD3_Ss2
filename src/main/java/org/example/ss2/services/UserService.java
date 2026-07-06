package org.example.ss2.services;

import org.example.ss2.models.User;
import org.example.ss2.respositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    private final UserRepository userRepository;
    @Autowired
    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }
    public List<User> findAllUsers(){
        return userRepository.findAll();
    }
    public User findUserById(Long id){
        return userRepository.findById(id);
    }
}

package com.example.resumeRoast.service;

import com.example.resumeRoast.model.User;
import com.example.resumeRoast.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {
    @Autowired
    private UserRepository userRepo;
    public boolean isUserPresent(String username)
    {
        System.out.println("Find By User Name");
        return userRepo.findByUsername(username).isPresent();
    }
    public void save(User user)
    {
        userRepo.save(user);
    }

    public boolean findByPassword(String encode) {
        System.out.print( userRepo.findByPassword(encode).isPresent());
       return  userRepo.findByPassword(encode).isPresent();
    }

    public Optional<User> getUser(String username)
    {
        return userRepo.findByUsername(username);
    }
}

package com.first.service;


import com.first.entity.User;
import com.first.repository.UserRepository;
import org.bson.types.ObjectId;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class UserService {
    private static final Logger log = LoggerFactory.getLogger(UserService.class);
    @Autowired
    private UserRepository userRepository;

    public void saveEntry(User user) {


        userRepository.save(user);


    }

    public List<User> getAll() {
        return userRepository.findAll();
    }

    //get by id
    public User findByUserName(String userName) {
        return userRepository.findByUserName(userName);
    }

    //delete by id
    public void deleteById(ObjectId myid) {

        userRepository.deleteById(myid);
    }
    //update data

}
//controller-->service-->repository
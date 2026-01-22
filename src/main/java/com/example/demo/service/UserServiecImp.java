package com.example.demo.service;

import com.example.demo.dto.UserRequestDTO;
import com.example.demo.entity.User;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserServiecImp implements UserService{

    private final UserRepository repository;

    public UserServiecImp(UserRepository repository){
        this.repository = repository;
    }


    @Override
    public User createUser(UserRequestDTO dto){

        User user = new User();
        user.setName(dto.getName());
        user.setEmail(dto.getEmail());

        return repository.save(user);
    }

    public List<User> getAllUser(){
        return repository.findAll();
    }

    @Override
    public User getUserById(Long id) {
        return repository.findById(id).orElseThrow(()-> new ResourceNotFoundException("User Not Found"));
    }

    @Override
    public User updateUser(Long id, UserRequestDTO dto){

        User user = new User();
        user.setName(dto.getName());
        user.setEmail(dto.getEmail());

        return repository.save(user);
    }

    public void deleteUser(Long id){

        User user = getUserById(id);
        repository.delete(user);
    }

}

package com.example.jobseekingsystem.Service;

import com.example.jobseekingsystem.Model.User;
import com.example.jobseekingsystem.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public List<User> getUsers(){
        return userRepository.findAll();
    }
    public Boolean deleteUserById(Integer id){
        User olduser=userRepository.getById(id);
        if (olduser==null)
            return false;
        userRepository.deleteById(id);
        return true;
    }
    public void addUser(User user){
        userRepository.save(user);
    }
    public Boolean updateUser(Integer id,User user){
        User olduser=userRepository.getById(id);
        if (olduser==null)
            return false;
        olduser.setName(user.getName());
        olduser.setEmail(user.getEmail());
        olduser.setPassword(user.getPassword());
        olduser.setAge(user.getAge());
        olduser.setRole(user.getRole());
        userRepository.save(olduser);
        return true;
    }
}

package com.example.demo.user.controller;

import com.example.demo.user.db.UserRepository;
import com.example.demo.user.model.UserEntity;
import com.example.demo.user.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/user")
@RequiredArgsConstructor //생성자 메서드로 채워줘
public class UserApiController {

    private final UserService userService;

    // create, update
    @PutMapping("")
    public UserEntity create(@RequestBody UserEntity userEntity){

        return userService.save(userEntity);
    }

    @GetMapping("/all")
    public List<UserEntity> findAll() {
        return userService.findAll();
    }

    // delete
    @DeleteMapping("/id/{id}")
    public void delete(@PathVariable Long id) {
        userService.delete(id);
    }

    // findById id -> path variable
    @GetMapping("/id/{id}")
    public UserEntity findOne(@PathVariable Long id) {
        var response = userService.findById(id);
        return response.get();
    }

    @GetMapping("/score")
    public List<UserEntity> filterScore(@RequestParam int score){
        return userService.filterScore(score);
    }
}

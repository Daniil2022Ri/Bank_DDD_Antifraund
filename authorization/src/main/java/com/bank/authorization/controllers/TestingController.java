package com.bank.authorization.controllers;

import com.bank.authorization.dtos.events.UserCreatedEvent;
import com.bank.authorization.dtos.events.UserDeleteEvent;
import com.bank.authorization.dtos.events.UserGetEvent;
import com.bank.authorization.dtos.events.UserUpdateEvent;
import com.bank.authorization.dtos.user.UserDto;
import com.bank.authorization.mappers.UserMapper;
import com.bank.authorization.producers.UserProducer;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequiredArgsConstructor
public class TestingController {
    private final UserMapper userMapper;
    private final UserProducer userProducer;

    @PostMapping("/add")
    public ResponseEntity<HttpStatus> addUser(@RequestBody UserDto userDto) {
        UserCreatedEvent userCreatedEvent = new UserCreatedEvent();
        userCreatedEvent.setData(userDto);
        userProducer.sendCreate(userCreatedEvent);
        return ResponseEntity.ok(HttpStatus.OK);
    }

    @PostMapping("/delete/{id}")
    public ResponseEntity<HttpStatus> deleteUser(@PathVariable long id) {
        UserDeleteEvent userDeleteEvent = new UserDeleteEvent();
        userDeleteEvent.setUserIdForDelete(id);
        userProducer.sendDelete(userDeleteEvent);
        return ResponseEntity.ok(HttpStatus.OK);
    }

    @PostMapping("/update/{id}")
    public ResponseEntity<HttpStatus> updateUser(@RequestBody UserDto userDto,
                                                 @PathVariable long id) {
        UserUpdateEvent userUpdateEvent = new UserUpdateEvent();
        userUpdateEvent.setData(userDto);
        userUpdateEvent.setUserIdForUpdate(id);
        userProducer.sendUpdate(userUpdateEvent);
        return ResponseEntity.ok(HttpStatus.OK);
    }

    @GetMapping("/")
    public ResponseEntity<HttpStatus> getAll() {
        userProducer.sendGet(new UserGetEvent());

        return ResponseEntity.ok(HttpStatus.OK);
    }


}

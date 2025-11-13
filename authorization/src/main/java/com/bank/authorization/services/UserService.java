package com.bank.authorization.services;

import com.bank.authorization.entities.User;

import java.util.List;

public interface UserService {
    List<User> getAllUsers();
    User getUserById(long id);
    User update(User updatedUser, long id);
    void delete(long id);
    void createNewUser(User user);
}

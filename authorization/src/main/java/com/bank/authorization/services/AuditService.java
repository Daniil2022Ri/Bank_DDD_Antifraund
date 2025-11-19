package com.bank.authorization.services;

import com.bank.authorization.entities.User;

public interface AuditService {
    void addCreate(User user);
    void addUpdate(User oldUser, User newUser);
}

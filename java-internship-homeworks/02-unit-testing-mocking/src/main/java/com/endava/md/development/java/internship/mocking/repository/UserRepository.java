package com.endava.md.development.java.internship.mocking.repository;

import com.endava.md.development.java.internship.mocking.model.User;

import java.util.Optional;

public interface UserRepository {
    Optional<User> findById(Integer userId);
}

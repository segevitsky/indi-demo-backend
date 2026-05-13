package com.indi.demo.service;

import com.indi.demo.model.User;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class UserService {

    private final ConcurrentHashMap<String, User> users = new ConcurrentHashMap<>();

    public UserService() {
        users.put("1", new User("1", "John Doe", "john.doe@company.com", "+1-555-0101"));
        users.put("2", new User("2", "Jane Smith", "jane.smith@company.com", "+1-555-0102"));
        users.put("3", new User("3", "Bob Wilson", "bob.wilson@company.com", "+1-555-0103"));
        users.put("4", new User("4", "Alice Johnson", "alice.johnson@company.com", "+1-555-0104"));
        users.put("5", new User("5", "Charlie Brown", "charlie.brown@company.com", "+1-555-0105"));
    }

    public List<User> getAllUsers() {
        return new ArrayList<>(users.values());
    }

    public Optional<User> getUserById(String id) {
        return Optional.ofNullable(users.get(id));
    }

    public User createUser(User user) {
        String id = UUID.randomUUID().toString();
        user.setId(id);
        users.put(id, user);
        return user;
    }

    public Optional<User> updateUser(String id, User user) {
        if (!users.containsKey(id)) {
            return Optional.empty();
        }
        user.setId(id);
        users.put(id, user);
        return Optional.of(user);
    }

    public boolean deleteUser(String id) {
        return users.remove(id) != null;
    }
}

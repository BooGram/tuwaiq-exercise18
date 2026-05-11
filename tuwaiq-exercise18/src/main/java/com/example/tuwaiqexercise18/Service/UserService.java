package com.example.tuwaiqexercise18.Service;

import com.example.tuwaiqexercise18.Api.ApiException;
import com.example.tuwaiqexercise18.Model.User;
import com.example.tuwaiqexercise18.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public void addUser(User user) {
        if (userRepository.existsByUsername(user.getUsername())) {
            throw new ApiException("Username already exists");
        }
        if (userRepository.existsByEmail(user.getEmail())) {
            throw new ApiException("Email already exists");
        }
        userRepository.save(user);
    }

    public void updateUser(Integer id, User user) {
        User oldUser = userRepository.findUserById(id);
        if (oldUser == null) {
            throw new ApiException("User not found");
        }

        if (!oldUser.getUsername().equals(user.getUsername())
                && userRepository.existsByUsername(user.getUsername())) {
            throw new ApiException("Username already exists");
        }

        if (!oldUser.getEmail().equals(user.getEmail())
                && userRepository.existsByEmail(user.getEmail())) {
            throw new ApiException("Email already exists");
        }

        oldUser.setName(user.getName());
        oldUser.setUsername(user.getUsername());
        oldUser.setEmail(user.getEmail());
        oldUser.setPassword(user.getPassword());
        oldUser.setRole(user.getRole());
        oldUser.setAge(user.getAge());

        userRepository.save(oldUser);
    }

    public void deleteUser(Integer id) {
        User selectedUser = userRepository.findUserById(id);

        if (selectedUser == null) {
            throw new ApiException("User not found");
        }
        userRepository.delete(selectedUser);
    }

    public List<User> getUsersByAge(Integer age) {
        List<User> users = userRepository.getUsersByAgeOrAbove(age);
        if (users.isEmpty()) {
            throw new ApiException("No users found");
        }
        return users;
    }

    public User getUserByEmail(String email) {
        User user = userRepository.findUserByEmail(email);
        if (user == null) {
            throw new ApiException("User not found");
        }
        return user;
    }

    public List<User> getUsersByRole(String role) {
        List<User> users = userRepository.findUsersByRole(role);
        if (users.isEmpty()) {
            throw new ApiException("User not found");
        }
        return users;
    }

    public User login(String username, String password) {
        User user = userRepository.login(username, password);
        if (user == null) {
            throw new ApiException("Invalid username or password");
        }
        return user;
    }


}

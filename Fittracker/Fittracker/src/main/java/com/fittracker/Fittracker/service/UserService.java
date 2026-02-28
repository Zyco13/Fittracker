package com.fittracker.Fittracker.service;


import com.fittracker.Fittracker.model.User;
import com.fittracker.Fittracker.repository.UserRepository;
import com.fittracker.Fittracker.dto.UserDTO;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public UserDTO login(String userName, String password) {
        return userRepository.findAll().stream()
                .filter(u -> u.getUserName().equals(userName) && u.getPassword().equals(password))
                .findFirst()
                .map(u -> new UserDTO(u.getId(), u.getUserName(), u.getEmail(), u.getDateCreated()))
                .orElse(null);
    }

    public List<UserDTO> getAllUsers() {
        return userRepository.findAll()
                .stream()
                .map(user -> new UserDTO(user.getId(), user.getUserName(), user.getEmail(), user.getDateCreated()))
                .collect(Collectors.toList());
    }

    public User createUser(User user) {
        user.setDateCreated(LocalDate.now());
        return userRepository.save(user);
    }

    public UserDTO findById(Long id) {
        return userRepository.findById(id)
                .map(user -> new UserDTO(user.getId(), user.getUserName(), user.getEmail(), user.getDateCreated()))
                .orElse(null);
    }

    public User updateUser(Long id, User userDetails) {
        User oldUser = userRepository.findById(id).orElse(null);

        if (oldUser != null) {
            oldUser.setUserName(userDetails.getUserName());
            oldUser.setEmail(userDetails.getEmail());
            oldUser.setPassword(userDetails.getPassword());

            return userRepository.save(oldUser);
        }
        else return null;
    }

    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }
}

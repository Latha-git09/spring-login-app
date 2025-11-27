package com.techxyte.service;

import com.techxyte.dto.RegisterDTO;
import com.techxyte.dto.LoginDTO;
import com.techxyte.dto.UserDTO;
import com.techxyte.entity.User;
import com.techxyte.exception.UserAlreadyExistsException;
import com.techxyte.exception.UserNotFoundException;
import com.techxyte.exception.InvalidLoginException;
import com.techxyte.exception.InvalidPasswordException;
import com.techxyte.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;

    public UserServiceImpl(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Override
    public boolean emailExists(String email) {
        return userRepository.existsByEmail(email);
    }

    @Override
    public void registerUser(RegisterDTO dto) {
        if (!dto.getPassword().equals(dto.getConfirmPassword())) {
            throw new InvalidPasswordException("Passwords do not match");
        }

        if (emailExists(dto.getEmail())) {
            throw new UserAlreadyExistsException("Email is already registered.");
        }

        User user = new User();
        user.setFirstName(dto.getFirstName());
        user.setLastName(dto.getLastName());
        user.setEmail(dto.getEmail());
        user.setPassword(dto.getPassword());
        user.setPhoneNumber(dto.getPhoneNumber());
        userRepository.save(user);
    }



    private UserDTO convertToDTO(User user) {
        return new UserDTO(
            user.getId(),
            user.getFirstName(),
            user.getLastName(),
            user.getEmail(),
            user.getPhoneNumber()
        );
    }


    @Override
    public UserDTO loginUser(LoginDTO loginDTO) {
        User user = userRepository.findByEmail(loginDTO.getEmail());
        if (user == null) {
            throw new UserNotFoundException("Email not found. Please register first.");
        }

        if (!user.getPassword().equals(loginDTO.getPassword())) {
            throw new InvalidPasswordException("Invalid password. Please try again.");
        }

        return convertToDTO(user);
    }



    @Override
    public UserDTO getUserDTOByEmail(String email) {
        User user = userRepository.findByEmail(email);
        if (user == null) {
            return null;
        }
        return new UserDTO(user.getId(), user.getFirstName(), user.getLastName(), user.getEmail(), user.getPhoneNumber());
    }

    @Override
    public List<UserDTO> getAllUserDTOs() {
        List<User> users = userRepository.findAll();
        List<UserDTO> dtos = new ArrayList<>();
        if (users != null && !users.isEmpty()) {
            for (User u : users) {
                dtos.add(new UserDTO(u.getId(), u.getFirstName(), u.getLastName(), u.getEmail(), u.getPhoneNumber()));
            }
        }
        return dtos;
    }

}

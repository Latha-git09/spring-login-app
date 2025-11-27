package com.techxyte.service;

import com.techxyte.dto.RegisterDTO;
import com.techxyte.dto.LoginDTO;
import com.techxyte.dto.UserDTO;
import java.util.List;

public interface UserService {
    void registerUser(RegisterDTO registerDTO);
    boolean emailExists(String email);
    UserDTO loginUser(LoginDTO loginDTO);
    UserDTO getUserDTOByEmail(String email);
    List<UserDTO> getAllUserDTOs();
}

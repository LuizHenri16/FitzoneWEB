package com.mycompany.fitzoneweb.Entity.User;

import com.mycompany.fitzoneweb.DTO.LoginDTO;
import com.mycompany.fitzoneweb.DTO.UserDTO;

import java.util.List;

public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }


    public User login(LoginDTO loginDTO) {
       return userService.login(loginDTO);
    }

    public void post(UserDTO userDTO) {
            userService.post(userDTO);
    }

    public List<User> getUsers() {
        return userService.getUsers();
    }

    public void deleteUser(Long id) {
        userService.deleteUser(id);
    }

}

package com.mycompany.fitzoneweb.Entity.User;

import com.mycompany.fitzoneweb.DTO.LoginDTO;
import com.mycompany.fitzoneweb.DTO.UserDTO;
import com.mycompany.fitzoneweb.Repository.UserRepository;
import java.util.List;
import static com.mycompany.fitzoneweb.Security.Criptography.SHA256.toSHA256;
import static com.mycompany.fitzoneweb.Entity.User.UserBuilder.*;

public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User login(LoginDTO loginDTO) {
        if(loginDTO.getUsername().isBlank() || loginDTO.getUsername() == null) {
            throw new IllegalArgumentException("Usuário vazio ou inválido!");
        }

        if(loginDTO.getPassword().isBlank() || loginDTO.getPassword() == null) {
            throw new IllegalArgumentException("Usuário vazio ou inválido!");
        }

            return userRepository.login(
                    loginDTO.getUsername(),
                    toSHA256(loginDTO.getPassword())
            );
    }

    public void post(UserDTO userDTO) {
        userRepository.post(buildFromDTO(userDTO));
    }

    public List<User> getUsers() {
        return userRepository.getUsers();
    }

    public void deleteUser(Long id) {
        userRepository.deleteUser(id);
    }

}

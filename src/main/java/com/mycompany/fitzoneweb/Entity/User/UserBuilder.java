package com.mycompany.fitzoneweb.Entity.User;

import com.mycompany.fitzoneweb.DTO.UserDTO;
import com.mycompany.fitzoneweb.Enums.Access;
import static com.mycompany.fitzoneweb.Security.Criptography.SHA256.toSHA256;

public class UserBuilder {

    public static User buildFromDTO(UserDTO userDTO) {
        validate(userDTO);

        return new User(
                userDTO.getUsername(),
                toSHA256(userDTO.getPassword()),
                userDTO.getAccess().equals("Total") ? Access.TOTAL : Access.PARCIAL
        );
    }

    private static void validate(UserDTO userDTO) {
        if (userDTO.getUsername() == null || userDTO.getUsername().isBlank()) {
            throw new IllegalArgumentException("Nome de usuário vazio ou inválido!");
        }

        if (userDTO.getPassword() == null || userDTO.getPassword().isBlank()) {
            throw new IllegalArgumentException("Senha de usuário vazio ou inválido!");
        }

        if (userDTO.getAccess() == null || userDTO.getAccess().isBlank()) {
            throw new IllegalArgumentException("Tipo de acesso inválido!");
        }
    }
}

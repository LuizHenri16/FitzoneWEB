import com.mycompany.fitzoneweb.DTO.UserDTO;
import com.mycompany.fitzoneweb.Entity.User.User;
import com.mycompany.fitzoneweb.Entity.User.UserBuilder;
import com.mycompany.fitzoneweb.Security.Criptography.AES;
import com.mycompany.fitzoneweb.Types.CPF;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class Tests {

    @Test
    public void criarCPFdeFormaConsistente() {
        String rawCPF = "267.490.770-30";
        String expectedEncrypted = AES.criptograForAES(rawCPF);

        CPF cpf = new CPF(rawCPF);
        // getCustomer retorna já sem criptografia, então é adicionado novamente para realizar o teste
        String actualEncrypted = AES.criptograForAES(cpf.getCustomerCPF());

        assertEquals(expectedEncrypted, actualEncrypted);
        System.out.println("Teste com valor de cpf válido passou!");
    }

    @Test
    public void criarCPFComDadoInvalido() {
        assertThrows(IllegalArgumentException.class, () -> {
            String rawCPF = "267.490.770-3"; // CPF inválido
            CPF cpf = new CPF(rawCPF); // Aqui já é ocorre o Exception
        });
        System.out.println("Teste com valor de cpf inválido passou!");
    }

    @Test
    public void criarEntidadeUsuarioValido() {
        UserDTO userDTO = new UserDTO("ADM@Total", "123456", "Total");
        User userTest = UserBuilder.buildFromDTO(userDTO);

        assertNotNull(userTest);
        System.out.println("Teste com dado de usuário válido passou!");
    }

    @Test
    public void criarEntidadeComUsuarioInvalido() {
        UserDTO userDTO = new UserDTO("", "123456", "Total");

        assertThrows(IllegalArgumentException.class, () -> { // Lança exception de argumento ilegal
            UserBuilder.buildFromDTO(userDTO);
        });
        System.out.println("Teste com dado de usuário inválido passou!");
    }


}

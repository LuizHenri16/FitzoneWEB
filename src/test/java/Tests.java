import com.mycompany.fitzoneweb.DTO.CustomerDTO;
import com.mycompany.fitzoneweb.DTO.UserDTO;
import com.mycompany.fitzoneweb.Entity.Customer.Customer;
import com.mycompany.fitzoneweb.Entity.Customer.CustomerBuilder;
import com.mycompany.fitzoneweb.Entity.User.User;
import com.mycompany.fitzoneweb.Entity.User.UserBuilder;
import com.mycompany.fitzoneweb.Security.Criptography.AES;
import com.mycompany.fitzoneweb.Types.CPF;
import com.mycompany.fitzoneweb.Types.Email;
import org.hibernate.service.spi.ServiceException;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import static org.junit.jupiter.api.Assertions.*;

public class Tests {

    @Test
    public void criarCPFcomDadoValido() {
        String cpfFornecido = "267.490.770-30";
        String expectedEncrypted = AES.criptograForAES(cpfFornecido);

        CPF cpf = new CPF(cpfFornecido);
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
    public void criarEmailComDadoValido() {
        String emailFornecido = "email@gmail.com";

        assertDoesNotThrow(() -> {
            Email email = new Email(emailFornecido);
        });
        System.out.println("Teste com email válido passou!");
    }

    @Test
    public void criarEmailComDadoInvalido() {
        String emailFornecido = "emailgmail.com";

        assertThrows(IllegalArgumentException.class, ()-> {
            Email email = new Email(emailFornecido);
        });
        System.out.println("Teste com email inválido passou!");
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

    @Test
    public void criarEntidadeClienteCorretosComNecessidadeDeAcessarOBanco() {
        CustomerDTO customerDTO = new CustomerDTO("Mario Carlos Santana", "911.546.210-22",
                LocalDate.parse("10/01/2013", DateTimeFormatter.ofPattern("dd/MM/yyyy")),
                "maria@gmail.com",
                "Mensal",
                "(71) 93232-3232",
                "(71) 93232-3132",
                "endereço ",
                80.22,
                1.70,
                "tudo de ruim");


        assertThrows(ServiceException.class, () -> {
            Customer cliente = CustomerBuilder.buildCustomerFromDTO(customerDTO);
        }); //
        System.out.println("Teste de criação do cliente realizado com sucesso, para a criação precisa do banco de dados");
    }
}

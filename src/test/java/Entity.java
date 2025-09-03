import com.mycompany.fitzoneweb.Security.Criptography.AES;
import com.mycompany.fitzoneweb.Types.CPF;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class Entity {

    @Test
    public void criarCPFdeFormaConsistente() {
        String rawCPF = "267.490.770-30";
        String expectedEncrypted = AES.criptograForAES(rawCPF);

        CPF cpf = new CPF(rawCPF);
        // getCustomer retorna já sem criptografia, então é adicionado novamente para realizar o teste
        String actualEncrypted = AES.criptograForAES(cpf.getCustomerCPF());

        assertEquals(expectedEncrypted, actualEncrypted);
    }

    @Test
    public void criarCPFComDadoInvalido() {
        assertThrows(IllegalArgumentException.class, () -> {
            String rawCPF = "267.490.770-3"; // CPF inválido
            CPF cpf = new CPF(rawCPF);
        });
    }
}

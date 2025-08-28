package com.mycompany.fitzoneweb.Security.Criptography;

import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import java.util.Base64;

public class AES {

    private static final String ALGORITHM = "AES";
    private static final String SECRET_KEY = "9PkRMFF5DqeqONLNTkF+Tg==";

    public static String criptograForAES(String valueToCript) {

        try {
            Cipher cipher = Cipher.getInstance(ALGORITHM);
            SecretKeySpec keySpec = new SecretKeySpec(SECRET_KEY.getBytes(), ALGORITHM);
            cipher.init(Cipher.ENCRYPT_MODE, keySpec);
            byte[] valueEncrypted = cipher.doFinal(valueToCript.getBytes());

            return Base64.getEncoder().encodeToString(valueEncrypted);
        } catch (Exception e) {
            throw new IllegalArgumentException("Erro ao criptografar os dados");
        }
    }

    public static String decryptAES(String encryptedData) {
        try {
            Cipher cipher = Cipher.getInstance(ALGORITHM);
            SecretKeySpec keySpec = new SecretKeySpec(SECRET_KEY.getBytes(), ALGORITHM);
            cipher.init(Cipher.DECRYPT_MODE, keySpec);
            byte[] decryptedBytes = cipher.doFinal(Base64.getDecoder().decode(encryptedData));

            return new String(decryptedBytes);
        } catch (Exception e) {
            throw new IllegalArgumentException("Erro ao retirar criptografia dos dados");
        }
    }
}

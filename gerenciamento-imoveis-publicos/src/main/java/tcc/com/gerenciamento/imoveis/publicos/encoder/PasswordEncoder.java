package tcc.com.gerenciamento.imoveis.publicos.encoder;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;

public class PasswordEncoder implements org.springframework.security.crypto.password.PasswordEncoder {

    private String encrypt(String value) {
        try {
            MessageDigest algorithm = MessageDigest.getInstance("MD5");
            byte[] messageDigest = algorithm.digest(value.getBytes(StandardCharsets.UTF_8));
            StringBuilder hexString = new StringBuilder();
            for (byte b : messageDigest) {
                hexString.append(String.format("%02X", 0xFF & b));
            }

            return hexString.toString();

        } catch (Exception e) {
            return null;
        }
    }

    @Override
    public String encode(CharSequence plainTextPassword) {
        return encrypt(plainTextPassword.toString());
    }

    @Override
    public boolean matches(CharSequence plainTextPassword, String passwordInDatabase) {
        return encrypt(plainTextPassword.toString()).equals(passwordInDatabase);
    }
}

package cheema.taha.dam.mp09.uf01.pr2.seguretat.model.service;

import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import java.util.Base64;

public class AESSecurityService {

    // Same style as teacher: 32 characters = AES-256
    private static final String ENCRYPT_KEY = "12345678901234567890123456789012";
    private static final String ENCRYPT_ALGORITHM = "AES";

    public String encripta(String valorOriginal) throws Exception {
        SecretKeySpec keySpec = new SecretKeySpec(ENCRYPT_KEY.getBytes(), ENCRYPT_ALGORITHM);
        Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");

        cipher.init(Cipher.ENCRYPT_MODE, keySpec);

        byte[] encrypted = cipher.doFinal(valorOriginal.getBytes());
        return Base64.getEncoder().encodeToString(encrypted);
    }

    public String desencripta(String encrypted) throws Exception {
        SecretKeySpec keySpec = new SecretKeySpec(ENCRYPT_KEY.getBytes(), ENCRYPT_ALGORITHM);
        Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");

        cipher.init(Cipher.DECRYPT_MODE, keySpec);

        byte[] original = cipher.doFinal(Base64.getDecoder().decode(encrypted));
        return new String(original);
    }
}

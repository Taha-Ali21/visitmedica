package cheema.taha.dam.mp09.uf01.pr2.seguretat.model.service;

import java.security.MessageDigest;
import java.util.Base64;

public class SHA256SecurityService {

    public String encripta(String valorOriginal) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] hash = md.digest(valorOriginal.getBytes("UTF-8"));
            return Base64.getEncoder().encodeToString(hash);
        } catch (Exception e) {
            throw new RuntimeException("Error SHA-256: " + e.getMessage());
        }
    }
}

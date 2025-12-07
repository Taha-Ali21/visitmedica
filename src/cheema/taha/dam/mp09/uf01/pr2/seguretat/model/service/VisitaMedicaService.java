package cheema.taha.dam.mp09.uf01.pr2.seguretat.model.service;

import cheema.taha.dam.mp09.uf01.pr2.seguretat.model.domain.VisitaMedica;
import cheema.taha.dam.mp09.uf01.pr2.seguretat.model.domain.VisitaMedicaLog;
import cheema.taha.dam.mp09.uf01.pr2.seguretat.model.repository.VisitaMedicaLogRepository;

import java.util.ArrayList;

public class VisitaMedicaService {

    private AESSecurityService aes = new AESSecurityService();
    private MD5SecurityService md5 = new MD5SecurityService();
    private SHA256SecurityService sha = new SHA256SecurityService();
    private VisitaMedicaLogRepository repo = new VisitaMedicaLogRepository();


    // VALIDATION
    private void validar(VisitaMedica v) {
        if (v.getNomPacient() == null || v.getNomPacient().isEmpty())
            throw new RuntimeException("Nom pacient obligatori");
        if (v.getNomMetge() == null || v.getNomMetge().isEmpty())
            throw new RuntimeException("Nom metge obligatori");
        if (v.getDiagnostic() == null || v.getDiagnostic().isEmpty())
            throw new RuntimeException("Diagnostic obligatori");
        if (v.getData() == null)
            throw new RuntimeException("Data obligatoria");
    }


    // MD5
    public String encriptaMD5(VisitaMedica v) {
        validar(v);
        String text = v.getNomPacient() + "|" + v.getDiagnostic();
        String resultat = md5.encripta(text);
        repo.addLog("MD5", "encriptat", v);
        return resultat;
    }

    // SHA256
    public String encriptaSHA256(VisitaMedica v) {
        validar(v);
        String text = v.getNomPacient() + "|" + v.getDiagnostic();
        String resultat = sha.encripta(text);
        repo.addLog("SHA256", "encriptat", v);
        return resultat;
    }

    // AES ENCRYPTION
    public String encriptaAES(VisitaMedica v) throws Exception {
        validar(v);
        String text = v.getNomPacient() + "|" + v.getDiagnostic();
        String resultat = aes.encripta(text);
        repo.addLog("AES", "encriptat", v);
        return resultat;
    }

    // AES DECRYPTION
    public String desencriptaAES(String encrypted, VisitaMedica v) throws Exception {
        String resultat = aes.desencripta(encrypted);
        repo.addLog("AES", "desencriptat", v);
        return resultat;
    }

    // GET LOGS
    public ArrayList<VisitaMedicaLog> getLogs() {
        return repo.getLogs();
    }
}

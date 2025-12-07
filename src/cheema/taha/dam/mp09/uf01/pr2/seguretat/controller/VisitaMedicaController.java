package cheema.taha.dam.mp09.uf01.pr2.seguretat.controller;

import cheema.taha.dam.mp09.uf01.pr2.seguretat.view.console.VisitaMedicaView;
import cheema.taha.dam.mp09.uf01.pr2.seguretat.model.service.VisitaMedicaService;
import cheema.taha.dam.mp09.uf01.pr2.seguretat.model.domain.VisitaMedica;

public class VisitaMedicaController {

    private VisitaMedicaView view = new VisitaMedicaView();
    private VisitaMedicaService service = new VisitaMedicaService();

    public void inici() {

        boolean continuar = true;

        while (continuar) {
            try {
                // Ask user for visit data
                VisitaMedica visita = view.getVisita();

                // MD5
                String md5 = service.encriptaMD5(visita);
                view.showMsg("MD5: " + md5);

                // SHA256
                String sha = service.encriptaSHA256(visita);
                view.showMsg("SHA256: " + sha);

                // AES ENCRYPT
                String aes = service.encriptaAES(visita);
                view.showMsg("AES Encriptat: " + aes);

                // AES DECRYPT
                String desen = service.desencriptaAES(aes, visita);
                view.showMsg("AES Desencriptat: " + desen);

                // SHOW LOGS
                view.showMsg("----- LOGS -----");
                view.showLogs(service.getLogs());

            } catch (Exception e) {
                view.showError("ERROR: " + e.getMessage());
            }

            // Ask user if they want another visit
            continuar = view.more();
        }

        view.showMsg("Programa finalitzat. Adéu!");
    }
}

package cheema.taha.dam.mp09.uf01.pr2.seguretat.model.repository;

import cheema.taha.dam.mp09.uf01.pr2.seguretat.model.domain.*;
import java.util.ArrayList;

public class VisitaMedicaLogRepository {
    private static ArrayList<VisitaMedicaLog> logs = new ArrayList<>();

    public void addLog(String algoritme, String accio, VisitaMedica visita) {
        VisitaMedicaLog log = new VisitaMedicaLog();
        log.setAlgoritme(algoritme);
        log.setAccio(accio);
        log.setVisita(visita);
        logs.add(log);
    }

    public ArrayList<VisitaMedicaLog> getLogs() {
        return logs;
    }
}

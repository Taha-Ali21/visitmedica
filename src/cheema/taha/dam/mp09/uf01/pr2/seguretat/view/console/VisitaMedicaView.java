package cheema.taha.dam.mp09.uf01.pr2.seguretat.view.console;

import cheema.taha.dam.mp09.uf01.pr2.seguretat.model.domain.VisitaMedica;
import cheema.taha.dam.mp09.uf01.pr2.seguretat.model.domain.VisitaMedicaLog;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

public class VisitaMedicaView {

    private Scanner sc = new Scanner(System.in);

    // ASK USER FOR VISIT DATA
    public VisitaMedica getVisita() {
        VisitaMedica v = new VisitaMedica();

        System.out.print("Id de la visita (enter number): ");
        v.setIdVisita(Integer.parseInt(sc.nextLine()));

        System.out.print("Nom del pacient: ");
        v.setNomPacient(sc.nextLine());

        System.out.print("Nom del metge: ");
        v.setNomMetge(sc.nextLine());

        System.out.print("Data (YYYY-MM-DD): ");
        v.setData(LocalDate.parse(sc.nextLine()));

        System.out.print("Diagnostic: ");
        v.setDiagnostic(sc.nextLine());

        return v;
    }

    // SHOW NORMAL MESSAGE
    public void showMsg(String msg) {
        System.out.println(msg);
    }

    // SHOW ERROR
    public void showError(String msg) {
        System.err.println(msg);
    }

    // SHOW ALL LOGS
    public void showLogs(ArrayList<VisitaMedicaLog> logs) {
        for (VisitaMedicaLog log : logs) {
            System.out.println(log);
        }
    }

    // ASK IF USER WANTS MORE DATA
    public boolean more() {
        System.out.print("Vols introduir una altra visita? (s/n): ");
        String r = sc.nextLine().trim().toLowerCase();
        return r.equals("s") || r.equals("y");
    }
}

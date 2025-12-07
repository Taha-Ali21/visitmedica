package cheema.taha.dam.mp09.uf01.pr2.seguretat.model.domain;

public class VisitaMedicaLog {
    private String algoritme;
    private String accio;
    private VisitaMedica visita;

    public String getAlgoritme() { return algoritme; }
    public void setAlgoritme(String algoritme) { this.algoritme = algoritme; }

    public String getAccio() { return accio; }
    public void setAccio(String accio) { this.accio = accio; }

    public VisitaMedica getVisita() { return visita; }
    public void setVisita(VisitaMedica visita) { this.visita = visita; }

    @Override
    public String toString() {
        return "Log{alg=" + algoritme +
                ", accio=" + accio +
                ", visita=" + visita +
                "}";
    }
}

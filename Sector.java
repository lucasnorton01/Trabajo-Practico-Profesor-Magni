import java.util.*;

public class Sector {
    private int numero;
    private String denominacion;
    private String tipo;
    private ArrayList<Sector> subsectores;

    public Sector(int numero, String denominacion, String tipo, ArrayList<Sector> subsectores) {
        this.numero = numero;
        this.denominacion = denominacion;
        this.tipo = tipo;
        this.subsectores = subsectores;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public String getDenominacion() {
        return denominacion;
    }

    public void setDenominacion(String denominacion) {
        this.denominacion = denominacion;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public ArrayList<Sector> getSubsectores() {
        return subsectores;
    }

    public void setSubsectores(ArrayList<Sector> subsectores) {
        this.subsectores = subsectores;
    }

    public ArrayList<Sector> obtenerTotalSubsectores() {
        ArrayList<Sector> subsectores = new ArrayList<>();
        subsectores.addAll(this.subsectores);

        for(Sector subsector : this.subsectores) {
            subsectores.addAll(subsector.obtenerTotalSubsectores());
        }
        return subsectores;
    }
}

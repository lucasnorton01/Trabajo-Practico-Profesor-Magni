import java.util.ArrayList;
import java.util.*;
public class Persona {
    private String nombre;
    private String tipoDocumento;
    private long nroDocumento;
    private int telefono;
    private String email;
    private String celular;
    private ArrayList<Actividad>actividades;


    public Persona(String nombre, String tipoDocumento, long nroDocumento, int telefono, String email, String celular) {
        this.nombre = nombre;
        this.tipoDocumento = tipoDocumento;
        this.nroDocumento = nroDocumento;
        this.telefono = telefono;
        this.email = email;
        this.celular = celular;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTipoDocumento() {
        return tipoDocumento;
    }

    public void setTipoDocumento(String tipoDocumento) {
        this.tipoDocumento = tipoDocumento;
    }

    public long getNroDocumento() {
        return nroDocumento;
    }

    public void setNroDocumento(long nroDocumento) {
        this.nroDocumento = nroDocumento;
    }

    public int getTelefono() {
        return telefono;
    }

    public void setTelefono(int telefono) {
        this.telefono = telefono;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCelular() {
        return celular;
    }

    public void setCelular(String celular) {
        this.celular = celular;
    }

    public double totalPuntosAsignados() {
        double totalPuntos = 0.0;
        for (Actividad actividad : this.actividades) {
            totalPuntos += actividad.getTipoActividad().getPuntosAsignados();
        }
        return totalPuntos;
    }


    public double totalPuntosAsignados(int codigo) {
        double totalPuntos = 0.0;
        for (Actividad actividad : this.actividades) {
            if (actividad.getTipoActividad().getCodigo() == codigo) {
                totalPuntos += actividad.getTipoActividad().getPuntosAsignados();
            }
        }
        return totalPuntos;
    }


    public double totalPuntosAsignados(int codigo, int anio) {
        double totalPuntos = 0.0;

        for (Actividad actividad : this.actividades) {
            int anioActividad = actividad.getFechaInicio().getYear();

            if (actividad.getTipoActividad().getCodigo() == codigo && anioActividad == anio) {
                totalPuntos += actividad.getTipoActividad().getPuntosAsignados();
            }
        }
        return totalPuntos;
    }
}
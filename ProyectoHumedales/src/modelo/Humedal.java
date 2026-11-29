package modelo;

import java.util.ArrayList;

public class Humedal {
    private String nombre;
    private String direccion;
    private String estadoConservacion;
    private ArrayList<Especie> especies;

    public Humedal(String nombre, String direccion, String estadoConservacion) {
        this.nombre = nombre;
        this.direccion = direccion;
        this.estadoConservacion = estadoConservacion;
        this.especies = new ArrayList<Especie>();
    }

    public void agregarEspecie(Especie nueva) {
        Especie encontrada = buscarEspecie(nueva.getNombreEspecie());
        if (encontrada != null) {
            int total = encontrada.getNumeroEjemplares() + nueva.getNumeroEjemplares();
            encontrada.setNumeroEjemplares(total);
        } else {
            especies.add(nueva);
        }
    }

    public void modificarEspecie(String nombreEspecie, int nuevaCantidad, String nuevaAmenaza) throws HumedalException {
        Especie e = buscarEspecie(nombreEspecie);
        if (e == null) {
            throw new HumedalException("No se encontró esa especie en el humedal.");
        }
        e.setNumeroEjemplares(nuevaCantidad);
        e.actualizarAmenaza(nuevaAmenaza);
    }

    public Especie buscarEspecie(String nombreEspecie) {
        for (int i = 0; i < especies.size(); i++) {
            Especie e = especies.get(i);
            if (e.getNombreEspecie().equalsIgnoreCase(nombreEspecie)) {
                return e;
            }
        }
        return null;
    }

    public int contarEjemplaresDeEspecie(String nombreEspecie) {
        Especie e = buscarEspecie(nombreEspecie);
        if (e != null) {
            return e.getNumeroEjemplares();
        }
        return 0;
    }

    public void actualizarEstado(String nuevoEstado) {
        this.estadoConservacion = nuevoEstado;
    }

    public String obtenerResumen() {
        String texto = "Humedal: " + nombre + " | Dirección: " + direccion + " | Estado: " + estadoConservacion + "\n";
        for (int i = 0; i < especies.size(); i++) {
            texto = texto + "   - " + especies.get(i).obtenerResumen() + "\n";
        }
        return texto;
    }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getDireccion() { return direccion; }
    public void setDireccion(String direccion) { this.direccion = direccion; }
    public String getEstadoConservacion() { return estadoConservacion; }
    public void setEstadoConservacion(String estadoConservacion) { this.estadoConservacion = estadoConservacion; }
    public ArrayList<Especie> getEspecies() { return especies; }
    public void setEspecies(ArrayList<Especie> especies) { this.especies = especies; }
}

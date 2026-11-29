package modelo;

public abstract class Especie {
    protected String nombreEspecie;
    protected String tipoEspecie;
    protected int numeroEjemplares;
    protected String tamano;
    protected String estadoAmenaza;

    public Especie(String nombreEspecie, String tipoEspecie, int numeroEjemplares, String tamano, String estadoAmenaza) {
        this.nombreEspecie = nombreEspecie;
        this.tipoEspecie = tipoEspecie;
        this.numeroEjemplares = numeroEjemplares;
        this.tamano = tamano;
        this.estadoAmenaza = estadoAmenaza;
    }

    public void actualizarAmenaza(String nuevoEstado) {
        this.estadoAmenaza = nuevoEstado;
    }

    public String obtenerResumen() {
        return tipoEspecie + ": " + nombreEspecie + " | Cantidad: " + numeroEjemplares + " | Tamaño: " + tamano + " | Amenaza: " + estadoAmenaza;
    }

    public abstract String guardarEnTexto();

    public String getNombreEspecie() {
        return nombreEspecie;
    }

    public void setNombreEspecie(String nombreEspecie) {
        this.nombreEspecie = nombreEspecie;
    }

    public String getTipoEspecie() {
        return tipoEspecie;
    }

    public void setTipoEspecie(String tipoEspecie) {
        this.tipoEspecie = tipoEspecie;
    }

    public int getNumeroEjemplares() {
        return numeroEjemplares;
    }

    public void setNumeroEjemplares(int numeroEjemplares) {
        this.numeroEjemplares = numeroEjemplares;
    }

    public String getTamano() {
        return tamano;
    }

    public void setTamano(String tamano) {
        this.tamano = tamano;
    }

    public String getEstadoAmenaza() {
        return estadoAmenaza;
    }

    public void setEstadoAmenaza(String estadoAmenaza) {
        this.estadoAmenaza = estadoAmenaza;
    }
}

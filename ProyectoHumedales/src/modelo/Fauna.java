package modelo;

public class Fauna extends Especie {
    private String claseAnimal;
    private String dieta;
    private String habitoActividad;
    private boolean esPeligrosa;

    public Fauna(String nombreEspecie, int numeroEjemplares, String tamano, String estadoAmenaza,
                 String claseAnimal, String dieta, String habitoActividad, boolean esPeligrosa) {
        super(nombreEspecie, "Fauna", numeroEjemplares, tamano, estadoAmenaza);
        this.claseAnimal = claseAnimal;
        this.dieta = dieta;
        this.habitoActividad = habitoActividad;
        this.esPeligrosa = esPeligrosa;
    }

    public boolean verificarRiesgo() {
        return esPeligrosa;
    }

    @Override
    public String obtenerResumen() {
        return super.obtenerResumen() + " | Clase: " + claseAnimal + " | Dieta: " + dieta + " | Peligrosa: " + esPeligrosa;
    }

    @Override
    public String guardarEnTexto() {
        return "FAUNA," + nombreEspecie + "," + numeroEjemplares + "," + tamano + "," + estadoAmenaza + "," +
               claseAnimal + "," + dieta + "," + habitoActividad + "," + esPeligrosa;
    }

    public String getClaseAnimal() {
        return claseAnimal;
    }

    public void setClaseAnimal(String claseAnimal) {
        this.claseAnimal = claseAnimal;
    }

    public String getDieta() {
        return dieta;
    }

    public void setDieta(String dieta) {
        this.dieta = dieta;
    }

    public String getHabitoActividad() {
        return habitoActividad;
    }

    public void setHabitoActividad(String habitoActividad) {
        this.habitoActividad = habitoActividad;
    }

    public boolean isEsPeligrosa() {
        return esPeligrosa;
    }

    public void setEsPeligrosa(boolean esPeligrosa) {
        this.esPeligrosa = esPeligrosa;
    }
}

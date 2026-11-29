package modelo;

public class Flora extends Especie {
    private String tipoPlanta;
    private boolean esNativa;
    private double alturaPromedio;
    private String usoEcologico;

    public Flora(String nombreEspecie, int numeroEjemplares, String tamano, String estadoAmenaza,
                 String tipoPlanta, boolean esNativa, double alturaPromedio, String usoEcologico) {
        super(nombreEspecie, "Flora", numeroEjemplares, tamano, estadoAmenaza);
        this.tipoPlanta = tipoPlanta;
        this.esNativa = esNativa;
        this.alturaPromedio = alturaPromedio;
        this.usoEcologico = usoEcologico;
    }

    public boolean esEspecieInvasora() {
        if (esNativa == false) {
            return true;
        } else {
            return false;
        }
    }

    @Override
    public String obtenerResumen() {
        return super.obtenerResumen() + " | Tipo: " + tipoPlanta + " | Nativa: " + esNativa + " | Altura: " + alturaPromedio + "m";
    }

    @Override
    public String guardarEnTexto() {
        return "FLORA," + nombreEspecie + "," + numeroEjemplares + "," + tamano + "," + estadoAmenaza + "," +
               tipoPlanta + "," + esNativa + "," + alturaPromedio + "," + usoEcologico;
    }

    public String getTipoPlanta() {
        return tipoPlanta;
    }

    public void setTipoPlanta(String tipoPlanta) {
        this.tipoPlanta = tipoPlanta;
    }

    public boolean isEsNativa() {
        return esNativa;
    }

    public void setEsNativa(boolean esNativa) {
        this.esNativa = esNativa;
    }

    public double getAlturaPromedio() {
        return alturaPromedio;
    }

    public void setAlturaPromedio(double alturaPromedio) {
        this.alturaPromedio = alturaPromedio;
    }

    public String getUsoEcologico() {
        return usoEcologico;
    }

    public void setUsoEcologico(String usoEcologico) {
        this.usoEcologico = usoEcologico;
    }
}


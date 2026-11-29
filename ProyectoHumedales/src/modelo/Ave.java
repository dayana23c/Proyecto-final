package modelo;

public class Ave extends Especie {
    private String colorPlumaje;
    private boolean esMigratoria;
    private String tipoAlimentacion;
    private String habitatAnidacion;

    public Ave(String nombreEspecie, int numeroEjemplares, String tamano, String estadoAmenaza,
               String colorPlumaje, boolean esMigratoria, String tipoAlimentacion, String habitatAnidacion) {
        super(nombreEspecie, "Ave", numeroEjemplares, tamano, estadoAmenaza);
        this.colorPlumaje = colorPlumaje;
        this.esMigratoria = esMigratoria;
        this.tipoAlimentacion = tipoAlimentacion;
        this.habitatAnidacion = habitatAnidacion;
    }

    @Override
    public String obtenerResumen() {
        return super.obtenerResumen() + " | Color: " + colorPlumaje + " | Migratoria: " + esMigratoria + " | Alimentación: " + tipoAlimentacion;
    }

    @Override
    public String guardarEnTexto() {
        return "AVE," + nombreEspecie + "," + numeroEjemplares + "," + tamano + "," + estadoAmenaza + "," +
               colorPlumaje + "," + esMigratoria + "," + tipoAlimentacion + "," + habitatAnidacion;
    }

    public String getColorPlumaje() {
        return colorPlumaje;
    }

    public void setColorPlumaje(String colorPlumaje) {
        this.colorPlumaje = colorPlumaje;
    }

    public boolean isEsMigratoria() {
        return esMigratoria;
    }

    public void setEsMigratoria(boolean esMigratoria) {
        this.esMigratoria = esMigratoria;
    }

    public String getTipoAlimentacion() {
        return tipoAlimentacion;
    }

    public void setTipoAlimentacion(String tipoAlimentacion) {
        this.tipoAlimentacion = tipoAlimentacion;
    }

    public String getHabitatAnidacion() {
        return habitatAnidacion;
    }

    public void setHabitatAnidacion(String habitatAnidacion) {
        this.habitatAnidacion = habitatAnidacion;
    }
}


package modelo;

import java.util.ArrayList;

public class GestorHumedales {
    private ArrayList<Humedal> humedales;
    private String rutaArchivo;
    private String ciudad;
    private int totalEspeciesRegistradas;
    private PersistenciaArchivo persistencia;

    public GestorHumedales(String rutaArchivo) {
        this.rutaArchivo = rutaArchivo;
        this.ciudad = "Santiago de Cali";
        this.humedales = new ArrayList<Humedal>();
        this.persistencia = new PersistenciaArchivo();
        this.totalEspeciesRegistradas = 0;
    }

    public void agregarHumedal(Humedal h) throws HumedalException {
        if (buscarHumedal(h.getNombre()) != null) {
            throw new HumedalException("Ese humedal ya existe.");
        }
        humedales.add(h);
    }

    public void modificarHumedal(String nombre, String nuevaDir, String nuevoEstado) throws HumedalException {
        Humedal h = buscarHumedal(nombre);
        if (h == null) {
            throw new HumedalException("No se encontró el humedal.");
        }
        h.setDireccion(nuevaDir);
        h.actualizarEstado(nuevoEstado);
    }

    public Humedal buscarHumedal(String nombre) {
        for (int i = 0; i < humedales.size(); i++) {
            Humedal h = humedales.get(i);
            if (h.getNombre().equalsIgnoreCase(nombre)) {
                return h;
            }
        }
        return null;
    }

    public void agregarEspecieAHumedal(String nombreHumedal, Especie e) throws HumedalException {
        Humedal h = buscarHumedal(nombreHumedal);
        if (h == null) {
            throw new HumedalException("No se encontró el humedal.");
        }
        h.agregarEspecie(e);
        totalEspeciesRegistradas = totalEspeciesRegistradas + 1;
    }

    public int contarTotalEspecieGlobal(String nombreEspecie) {
        int total = 0;
        for (int i = 0; i < humedales.size(); i++) {
            total = total + humedales.get(i).contarEjemplaresDeEspecie(nombreEspecie);
        }
        return total;
    }

    public int contarEspeciePorHumedal(String nombreHumedal, String nombreEspecie) throws HumedalException {
        Humedal h = buscarHumedal(nombreHumedal);
        if (h == null) {
            throw new HumedalException("No se encontró el humedal.");
        }
        return h.contarEjemplaresDeEspecie(nombreEspecie);
    }

    public String consultarEstadoConservacion(String nombreHumedal) throws HumedalException {
        Humedal h = buscarHumedal(nombreHumedal);
        if (h == null) {
            throw new HumedalException("No se encontró el humedal.");
        }
        return h.getEstadoConservacion();
    }

    public void cargarDesdeArchivo() throws HumedalException {
        humedales = persistencia.cargarHumedales(rutaArchivo);
    }

    public void guardarEnArchivo() throws HumedalException {
        persistencia.guardarHumedales(rutaArchivo, humedales);
    }

    public ArrayList<Humedal> getHumedales() {
        return humedales;
    }

    public void setHumedales(ArrayList<Humedal> humedales) {
        this.humedales = humedales;
    }

    public String getRutaArchivo() {
        return rutaArchivo;
    }

    public void setRutaArchivo(String rutaArchivo) {
        this.rutaArchivo = rutaArchivo;
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    public int getTotalEspeciesRegistradas() {
        return totalEspeciesRegistradas;
    }

    public void setTotalEspeciesRegistradas(int totalEspeciesRegistradas) {
        this.totalEspeciesRegistradas = totalEspeciesRegistradas;
    }

    public PersistenciaArchivo getPersistencia() {
        return persistencia;
    }

    public void setPersistencia(PersistenciaArchivo persistencia) {
        this.persistencia = persistencia;
    }
}

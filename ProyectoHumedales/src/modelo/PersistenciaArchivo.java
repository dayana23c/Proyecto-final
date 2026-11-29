package modelo;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class PersistenciaArchivo {

    public ArrayList<Humedal> cargarHumedales(String ruta) throws HumedalException {
        ArrayList<Humedal> lista = new ArrayList<Humedal>();
        BufferedReader br = null;

        try {
            br = new BufferedReader(new FileReader(ruta));
            String linea = br.readLine();
            Humedal humedalActual = null;

            while (linea != null) {
                if (!linea.trim().isEmpty()) {
                    Scanner lectorLinea = new Scanner(linea);
                    lectorLinea.useDelimiter(",");
                    String tipo = lectorLinea.next().trim();

                    if (tipo.equals("HUMEDAL")) {
                        String nombre = lectorLinea.next().trim();
                        String direccion = lectorLinea.next().trim();
                        String estado = lectorLinea.next().trim();
                        humedalActual = new Humedal(nombre, direccion, estado);
                        lista.add(humedalActual);
                    } else if (tipo.equals("AVE")) {
                        String nombre = lectorLinea.next().trim();
                        int cant = Integer.parseInt(lectorLinea.next().trim());
                        String tam = lectorLinea.next().trim();
                        String amenaza = lectorLinea.next().trim();
                        String color = lectorLinea.next().trim();
                        boolean mig = Boolean.parseBoolean(lectorLinea.next().trim());
                        String alim = lectorLinea.next().trim();
                        String hab = lectorLinea.next().trim();

                        Ave a = new Ave(nombre, cant, tam, amenaza, color, mig, alim, hab);
                        if (humedalActual != null) {
                            humedalActual.agregarEspecie(a);
                        }
                    } else if (tipo.equals("FAUNA")) {
                        String nombre = lectorLinea.next().trim();
                        int cant = Integer.parseInt(lectorLinea.next().trim());
                        String tam = lectorLinea.next().trim();
                        String amenaza = lectorLinea.next().trim();
                        String clase = lectorLinea.next().trim();
                        String dieta = lectorLinea.next().trim();
                        String act = lectorLinea.next().trim();
                        boolean pel = Boolean.parseBoolean(lectorLinea.next().trim());

                        Fauna f = new Fauna(nombre, cant, tam, amenaza, clase, dieta, act, pel);
                        if (humedalActual != null) {
                            humedalActual.agregarEspecie(f);
                        }
                    } else if (tipo.equals("FLORA")) {
                        String nombre = lectorLinea.next().trim();
                        int cant = Integer.parseInt(lectorLinea.next().trim());
                        String tam = lectorLinea.next().trim();
                        String amenaza = lectorLinea.next().trim();
                        String tipoP = lectorLinea.next().trim();
                        boolean nat = Boolean.parseBoolean(lectorLinea.next().trim());
                        double alt = Double.parseDouble(lectorLinea.next().trim());
                        String uso = lectorLinea.next().trim();

                        Flora fl = new Flora(nombre, cant, tam, amenaza, tipoP, nat, alt, uso);
                        if (humedalActual != null) {
                            humedalActual.agregarEspecie(fl);
                        }
                    }
                    lectorLinea.close();
                }
                linea = br.readLine();
            }
        } catch (Exception e) {
            throw new HumedalException("Error al leer el archivo: " + e.getMessage());
        } finally {
            try {
                if (br != null) {
                    br.close();
                }
            } catch (IOException e) {
                System.out.println("Error cerrando lectura.");
            }
        }
        return lista;
    }

    public void guardarHumedales(String ruta, ArrayList<Humedal> humedales) throws HumedalException {
        FileWriter fw = null;
        try {
            fw = new FileWriter(ruta);
            for (int i = 0; i < humedales.size(); i++) {
                Humedal h = humedales.get(i);
                fw.write("HUMEDAL," + h.getNombre() + "," + h.getDireccion() + "," + h.getEstadoConservacion() + "\n");

                ArrayList<Especie> listaEsp = h.getEspecies();
                for (int j = 0; j < listaEsp.size(); j++) {
                    fw.write(listaEsp.get(j).guardarEnTexto() + "\n");
                }
            }
        } catch (IOException e) {
            throw new HumedalException("Error al guardar el archivo: " + e.getMessage());
        } finally {
            try {
                if (fw != null) {
                    fw.close();
                }
            } catch (IOException e) {
                System.out.println("Error cerrando escritura.");
            }
        }
    }
}

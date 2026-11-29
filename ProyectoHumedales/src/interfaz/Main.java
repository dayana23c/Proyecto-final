// Integrantes: Dayana Castillo Homen y Santiago Avila
package interfaz;

import java.util.Scanner;
import modelo.*;

public class Main {
    private static GestorHumedales gestor;
    private static Scanner scanner;

    public static void main(String[] args) {
        scanner = new Scanner(System.in);
        gestor = new GestorHumedales("humedales_cali.csv");

        try {
            gestor.cargarDesdeArchivo();
            System.out.println("Se cargaron " + gestor.getHumedales().size() + " humedales correctamente.");
        } catch (HumedalException e) {
            System.out.println("Error al cargar: " + e.getMessage());
        } finally {
            System.out.println("Bienvenido al sistema.");
        }

        mostrarMenu();
    }

    public static void mostrarMenu() {
        int opcion = -1;
        while (opcion != 0) {
            try {
                System.out.println("\n--- MENU HUMEDALES CALI ---");
                System.out.println("1. Ver humedales y especies");
                System.out.println("2. Agregar humedal");
                System.out.println("3. Modificar humedal");
                System.out.println("4. Agregar especie (Ave, Fauna, Flora)");
                System.out.println("5. Contar ejemplares de una especie");
                System.out.println("6. Ver estado de conservación de un humedal");
                System.out.println("7. Guardar cambios");
                System.out.println("0. Guardar y salir");
                System.out.print("Elija una opción: ");

                opcion = Integer.parseInt(scanner.nextLine());

                if (opcion == 1) {
                    if (gestor.getHumedales().size() == 0) {
                        System.out.println("No hay humedales cargados en la lista.");
                    } else {
                        for (int i = 0; i < gestor.getHumedales().size(); i++) {
                            System.out.println(gestor.getHumedales().get(i).obtenerResumen());
                        }
                    }
                } else if (opcion == 2) {
                    menuAgregarHumedal();
                } else if (opcion == 3) {
                    menuModificarHumedal();
                } else if (opcion == 4) {
                    menuAgregarEspecie();
                } else if (opcion == 5) {
                    menuConsultasYConteos();
                } else if (opcion == 6) {
                    System.out.print("Nombre del humedal: ");
                    String nom = scanner.nextLine();
                    System.out.println("Estado: " + gestor.consultarEstadoConservacion(nom));
                } else if (opcion == 7) {
                    gestor.guardarEnArchivo();
                    System.out.println("Datos guardados.");
                } else if (opcion == 0) {
                    gestor.guardarEnArchivo();
                    System.out.println("Guardado. ¡Chao!");
                } else {
                    System.out.println("Opción no válida.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Debe escribir un número.");
            } catch (HumedalException e) {
                System.out.println("Aviso: " + e.getMessage());
            } finally {
                // Fin de la operación
            }
        }
    }

    private static void menuAgregarHumedal() throws HumedalException {
        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();
        System.out.print("Dirección: ");
        String dir = scanner.nextLine();
        System.out.print("Estado (Bueno/Regular/Critico): ");
        String estado = scanner.nextLine();
        Humedal h = new Humedal(nombre, dir, estado);
        gestor.agregarHumedal(h);
        System.out.println("Humedal agregado.");
    }

    private static void menuModificarHumedal() throws HumedalException {
        System.out.print("Nombre del humedal a modificar: ");
        String nombre = scanner.nextLine();
        System.out.print("Nueva dirección: ");
        String dir = scanner.nextLine();
        System.out.print("Nuevo estado: ");
        String estado = scanner.nextLine();
        gestor.modificarHumedal(nombre, dir, estado);
        System.out.println("Humedal modificado.");
    }

    private static void menuAgregarEspecie() throws HumedalException {
        System.out.print("Nombre del humedal: ");
        String humedal = scanner.nextLine();
        System.out.print("Tipo (1. Ave, 2. Fauna, 3. Flora): ");
        int tipo = Integer.parseInt(scanner.nextLine());

        System.out.print("Nombre de la especie: ");
        String nom = scanner.nextLine();
        System.out.print("Cantidad de ejemplares: ");
        int cant = Integer.parseInt(scanner.nextLine());
        System.out.print("Tamaño: ");
        String tam = scanner.nextLine();
        System.out.print("Estado de amenaza: ");
        String ame = scanner.nextLine();

        if (tipo == 1) {
            System.out.print("Color de plumaje: ");
            String col = scanner.nextLine();
            System.out.print("¿Es migratoria? (true/false): ");
            boolean mig = Boolean.parseBoolean(scanner.nextLine());
            System.out.print("Alimentación: ");
            String ali = scanner.nextLine();
            System.out.print("Hábitat de anidación: ");
            String hab = scanner.nextLine();
            Ave a = new Ave(nom, cant, tam, ame, col, mig, ali, hab);
            gestor.agregarEspecieAHumedal(humedal, a);
        } else if (tipo == 2) {
            System.out.print("Clase animal: ");
            String cla = scanner.nextLine();
            System.out.print("Dieta: ");
            String die = scanner.nextLine();
            System.out.print("Actividad (Diurno/Nocturno): ");
            String act = scanner.nextLine();
            System.out.print("¿Es peligrosa? (true/false): ");
            boolean pel = Boolean.parseBoolean(scanner.nextLine());
            Fauna f = new Fauna(nom, cant, tam, ame, cla, die, act, pel);
            gestor.agregarEspecieAHumedal(humedal, f);
        } else if (tipo == 3) {
            System.out.print("Tipo de planta: ");
            String tp = scanner.nextLine();
            System.out.print("¿Es nativa? (true/false): ");
            boolean nat = Boolean.parseBoolean(scanner.nextLine());
            System.out.print("Altura promedio (metros): ");
            double alt = Double.parseDouble(scanner.nextLine());
            System.out.print("Uso ecológico: ");
            String uso = scanner.nextLine();
            Flora fl = new Flora(nom, cant, tam, ame, tp, nat, alt, uso);
            gestor.agregarEspecieAHumedal(humedal, fl);
        } else {
            throw new HumedalException("Tipo no válido.");
        }
        System.out.println("Especie agregada.");
    }

    private static void menuConsultasYConteos() throws HumedalException {
        System.out.print("Nombre de la especie: ");
        String esp = scanner.nextLine();
        int global = gestor.contarTotalEspecieGlobal(esp);
        System.out.println("Total en todos los humedales: " + global);

        System.out.print("¿Buscar en un humedal específico? (s/n): ");
        String resp = scanner.nextLine();
        if (resp.equalsIgnoreCase("s")) {
            System.out.print("Nombre del humedal: ");
            String hum = scanner.nextLine();
            int local = gestor.contarEspeciePorHumedal(hum, esp);
            System.out.println("Total en " + hum + ": " + local);
        }
    }
}

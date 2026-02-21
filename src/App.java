import java.util.ArrayList;
import java.util.Scanner;
import java.io.*;

public class App {

    public static void guardarTareas(ArrayList<String> tareas) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("tareas.txt"))) {
            for (String tarea : tareas) {
                writer.write(tarea);
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Error al guardar las tareas.");
        }
    }

    public static void cargarTareas(ArrayList<String> tareas) {
        File archivo = new File("tareas.txt");
        if (!archivo.exists()) return;

        try (BufferedReader reader = new BufferedReader(new FileReader(archivo))) {
            String linea;
            while ((linea = reader.readLine()) != null) {
                tareas.add(linea);
            }
        } catch (IOException e) {
            System.out.println("Error al cargar las tareas.");
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<String> tareas = new ArrayList<>();

        // Cargar tareas al iniciar
        cargarTareas(tareas);

        while (true) {
            System.out.println("\n=== To-Do List ===");
            System.out.println("1. Agregar tarea");
            System.out.println("2. Listar tareas");
            System.out.println("4. Eliminar tarea");
            System.out.println("5. Salir");
            System.out.print("Elige una opción: ");

            String op = sc.nextLine();

            switch (op) {

                case "1":
                    System.out.print("Escribe tu tarea: ");
                    String act = sc.nextLine();
                    tareas.add(act);
                    System.out.println("Tarea agregada");
                    break;

                case "2":
                    if (tareas.isEmpty()) {
                        System.out.println("No hay tareas aún.");
                    } else {
                        System.out.println("Lista de tareas:");
                        for (int i = 0; i < tareas.size(); i++) {
                            System.out.println((i + 1) + ". " + tareas.get(i));
                        }
                    }
                    break;

                case "4":
                    if (tareas.isEmpty()) {
                        System.out.println("No hay tareas para eliminar");
                        break;
                    }

                    System.out.println("Elige una tarea a eliminar:");
                    for (int i = 0; i < tareas.size(); i++) {
                        System.out.println((i + 1) + ". " + tareas.get(i));
                    }

                    try {
                        int num = Integer.parseInt(sc.nextLine());
                        if (num > 0 && num <= tareas.size()) {
                            tareas.remove(num - 1);
                            System.out.println("Tarea eliminada");
                        } else {
                            System.out.println("Número inválido");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Debes ingresar un número");
                    }
                    break;

                case "5":
                    guardarTareas(tareas);
                    System.out.println("Tareas guardadas");
                    sc.close();
                    return;

                default:
                    System.out.println("Opción no válida.");
            }
        }
    }
}
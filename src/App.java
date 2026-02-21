import java.util.ArrayList;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        
    Scanner sc = new Scanner(System.in);
    ArrayList<String> tarea = new ArrayList<>();


        while (true) {
            System.out.println("\n===To-Do List===\n");
            System.out.println("1. Agregar Tarea");
            System.out.println("2. Listar Tareas");
            System.out.println("4. Eliminar Tarea");
            System.out.println("5. Salir");

            System.out.println("Elige tu opción: ");
            String op = sc.nextLine();

            switch (op) {
                case "1":
                    System.out.println("Escribe tu tarea a agregar: ");
                    String act = sc.nextLine();
                    tarea.add(act);     
                    break;
                case "2":
                    System.out.println("Lista de cosas por hacer: ");
                    for (int i = 0; i < tarea.size(); i++) {
                        System.out.println((i + 1) + ". " + tarea.get(i));
                    }    
                    break;
                case "3":
                    break;
                case "4":
                    System.out.println("Elige una tarea a eliminar: ");
                    int num = sc.nextInt();
                    sc.nextLine(); 
                    tarea.remove(num - 1);
                    break;
                case "5":
                    sc.close();
                    return;
            }
        }
    }
}

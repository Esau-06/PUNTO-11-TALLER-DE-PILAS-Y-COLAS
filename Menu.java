import java.util.Scanner;
import java.util.Stack;
import java.util.Queue;
import java.util.LinkedList;

public class Menu {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Metodos m = new Metodos();

        Stack<ObjSiniestro> pila = new Stack<>();
        Queue<ObjSiniestro> cola = new LinkedList<>();

        boolean seguir = true;

        while (seguir) {
            System.out.println("\n--- MENU PUNTO 11 ---");
            System.out.println("1) Llenar pila de siniestros");
            System.out.println("2) Mostrar pila");
            System.out.println("3) Pasar a cola y mostrar");
            System.out.println("4) Mostrar siniestro con mayor ingreso");
            System.out.println("5) Salir");

            int opt = sc.nextInt();

            switch (opt) {
                case 1:
                    pila = m.llenarPilaSiniestros(pila, sc);
                    break;

                case 2:
                    m.mostrarPilaSiniestros(pila);
                    break;

                case 3:
                    cola = m.pasarPilaACola(pila);
                    System.out.println("Cola de siniestros:");
                    m.mostrarColaSiniestros(cola);
                    break;

                case 4:
                    m.mayorIngreso(pila);
                    break;

                case 5:
                    seguir = false;
                    System.out.println("Fin del programa");
                    break;

                default:
                    System.out.println("Opcion invalida");
                    break;
            }
        }

        sc.close();
    }
}
import java.util.Scanner;
import java.util.Stack;
import java.util.Queue;
import java.util.LinkedList;

public class Metodos {

    public Stack<ObjSiniestro> llenarPilaSiniestros(Stack<ObjSiniestro> p, Scanner sc) {
        boolean continuar = true;

        sc.nextLine();

        while (continuar) {
            ObjSiniestro o = new ObjSiniestro();

            System.out.println("Ingrese el nombre del siniestro:");
            o.setNombre(sc.nextLine());

            System.out.println("Ingrese la cantidad o ingreso del siniestro:");
            o.setCantidad(sc.nextInt());
            sc.nextLine();

            p.push(o);

            System.out.println("Desea ingresar otro siniestro? 1) si 2) no");
            int opt = sc.nextInt();
            sc.nextLine();

            if (opt == 2) {
                continuar = false;
            }
        }

        return p;
    }

    public void mostrarPilaSiniestros(Stack<ObjSiniestro> p) {
        for (ObjSiniestro o : p) {
            System.out.println("Siniestro: " + o.getNombre() + " | Cantidad: " + o.getCantidad());
        }
    }

    public Queue<ObjSiniestro> pasarPilaACola(Stack<ObjSiniestro> p) {
        Stack<ObjSiniestro> aux = new Stack<>();
        Queue<ObjSiniestro> cola = new LinkedList<>();

        // Vaciar pila en auxiliar
        while (!p.isEmpty()) {
            aux.push(p.pop());
        }

        // Pasar de auxiliar a pila y a cola
        while (!aux.isEmpty()) {
            ObjSiniestro o = aux.pop();
            p.push(o);
            cola.offer(o);
        }

        return cola;
    }

    public void mostrarColaSiniestros(Queue<ObjSiniestro> c) {
        for (ObjSiniestro o : c) {
            System.out.println("Siniestro: " + o.getNombre() + " | Cantidad: " + o.getCantidad());
        }
    }

    public void mayorIngreso(Stack<ObjSiniestro> p) {
        if (p.isEmpty()) {
            System.out.println("La pila esta vacia");
            return;
        }

        Stack<ObjSiniestro> aux = new Stack<>();
        ObjSiniestro mayor = null;

        while (!p.isEmpty()) {
            ObjSiniestro o = p.pop();

            if (mayor == null || o.getCantidad() > mayor.getCantidad()) {
                mayor = o;
            }

            aux.push(o);
        }

        while (!aux.isEmpty()) {
            p.push(aux.pop());
        }

        System.out.println("El siniestro con mayor ingreso es: " 
                + mayor.getNombre() + " con cantidad: " + mayor.getCantidad());
    }
}
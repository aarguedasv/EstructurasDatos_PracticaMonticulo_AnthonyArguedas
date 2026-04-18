import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;
import java.util.ArrayList;

public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader entrada = new BufferedReader(new InputStreamReader(System.in));
        Minheap monticulo = new Minheap();

        menu(entrada, monticulo);
    }

    public static void menu(BufferedReader entrada, Minheap monticulo) throws IOException {
        int opcion = 0;

        do {
            System.out.println("\n--- MENU MINHEAP ---");
            System.out.println("1. Insertar valor");
            System.out.println("2. Retirar raiz");
            System.out.println("3. Mostrar monticulo");
            System.out.println("4. Heapify de un arreglo");
            System.out.println("5. Salir");
            System.out.print("Seleccione una opcion: ");

            opcion = Integer.parseInt(entrada.readLine());

            switch (opcion) {
                case 1:
                    System.out.print("Digite el valor a insertar: ");
                    int valor = Integer.parseInt(entrada.readLine());
                    monticulo.insertar(valor);
                    System.out.println("Valor insertado correctamente.");
                    break;

                case 2:
                    int eliminado = monticulo.retirar();
                    if (eliminado != -1) {
                        System.out.println("Se elimino la raiz: " + eliminado);
                    }
                    break;

                case 3:
                    System.out.println("Contenido actual del monticulo:");
                    monticulo.mostrar();
                    break;

                case 4:
                    System.out.print("¿Cuantos elementos desea ingresar? ");
                    int cantidad = Integer.parseInt(entrada.readLine());

                    ArrayList<Integer> datos = new ArrayList<>();

                    for (int i = 0; i < cantidad; i++) {
                        System.out.print("Digite el valor " + (i + 1) + ": ");
                        int numero = Integer.parseInt(entrada.readLine());
                        datos.add(numero);
                    }

                    monticulo.heapify(datos);
                    System.out.println("Heapify realizado correctamente.");
                    break;

                case 5:
                    System.out.println("Saliendo del programa...");
                    break;

                default:
                    System.out.println("Opcion invalida.");
                    break;
            }

        } while (opcion != 5);
    }
}
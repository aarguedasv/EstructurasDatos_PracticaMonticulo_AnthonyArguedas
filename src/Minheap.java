import java.util.ArrayList;

public class Minheap {

    // Atributos
    private ArrayList<Integer> monticulo;

    // Constructor
    public Minheap() {
        this.monticulo = new ArrayList<>();
    }

    // Inserta un valor al final y lo acomoda hacia arriba
    public void insertar(int valor) {
        monticulo.add(valor);
        upheapify(monticulo.size() - 1);
    }

    // Reordena hacia arriba
    private void upheapify(int casilla) {
        int i = casilla;
        boolean desordenado = true;

        while (desordenado && i > 0) {
            if (monticulo.get(i) < monticulo.get((i - 1) / 2)) {
                int temp = monticulo.get(i);
                monticulo.set(i, monticulo.get((i - 1) / 2));
                monticulo.set((i - 1) / 2, temp);
                i = (i - 1) / 2;
                continue;
            }
            desordenado = false;
        }
    }

    // Elimina la raíz del montículo
    public int retirar() {
        if (monticulo.isEmpty()) {
            System.out.println("El monticulo está vacío.");
            return -1;
        }

        int eliminado = monticulo.get(0);

        if (monticulo.size() == 1) {
            monticulo.remove(0);
            return eliminado;
        }

        monticulo.set(0, monticulo.get(monticulo.size() - 1));
        monticulo.remove(monticulo.size() - 1);

        downheapify(0);

        return eliminado;
    }

    // Reordena hacia abajo
    private void downheapify(int casilla) {
        int i = casilla;
        boolean desordenado = true;

        while (desordenado) {
            int hijoIzquierdo = 2 * i + 1;
            int hijoDerecho = 2 * i + 2;
            int menor = i;

            if (hijoIzquierdo < monticulo.size() && monticulo.get(hijoIzquierdo) < monticulo.get(menor)) {
                menor = hijoIzquierdo;
            }

            if (hijoDerecho < monticulo.size() && monticulo.get(hijoDerecho) < monticulo.get(menor)) {
                menor = hijoDerecho;
            }

            if (menor != i) {
                int temp = monticulo.get(i);
                monticulo.set(i, monticulo.get(menor));
                monticulo.set(menor, temp);
                i = menor;
                continue;
            }

            desordenado = false;
        }
    }

    // Convierte un arreglo cualquiera en montículo mínimo
    public void heapify(ArrayList<Integer> arreglo) {
        this.monticulo = new ArrayList<>(arreglo);

        int ultimaCasillaNoHoja = (monticulo.size() / 2) - 1;

        for (int i = ultimaCasillaNoHoja; i >= 0; i--) {
            downheapify(i);
        }
    }

    // Muestra el contenido del montículo
    public void mostrar() {
        for (int i = 0; i < monticulo.size(); i++) {
            System.out.print(monticulo.get(i) + " ");
        }
        System.out.println();
    }
}
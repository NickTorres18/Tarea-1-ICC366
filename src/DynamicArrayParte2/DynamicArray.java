package DynamicArrayParte2;

public class DynamicArray {

    private int[] arregloInterno; // Ayudará a guardar los elementos
    private int tamanio;           // Cantidad de elementos que tine el arreglo
    private int capacidad;         // Capacidad máxima del arreglo antes de redimensionar

    // Constructor
    public DynamicArray() {
        this.capacidad = 1;
        this.tamanio = 0;
        this.arregloInterno = new int[this.capacidad];
    }

    //Sirve para agregar un elemento especificaemente en el final del arreglo
    public void insertarElemento(int item) {
        // Si el arreglo no tiene mas espacio debe aumentar su capacidad
        if (this.tamanio == this.capacidad) {
            redimencionar();
        }
        // Añade un elemento e incrementa el tamaño
        this.arregloInterno[this.tamanio] = item;
        this.tamanio++;
    }


    //Da otro tamaño al arreglo duplicando la capacidad de este
    private void redimencionar() {
        int nuevaCapacidad = this.capacidad * 2;
        int[] nuevoArray = new int[nuevaCapacidad];
        // Copia los  elementos del arreglo antiguo al nuevo
        for (int i = 0; i < this.tamanio; i++) {
            nuevoArray[i] = this.arregloInterno[i];
        }
        this.arregloInterno = nuevoArray;
        this.capacidad = nuevaCapacidad;
    }


    //Elimina el último elemento, disminuyendo el tamaño del arreglo
    public void eliminarUltimoElemento() {
        // Se asegura de que existan elementos para eliminar
        if (this.tamanio > 0) {
            this.tamanio--; // Reduce el tamaño del arreglo
        }
    }


    //Obtiene un elemento según el indice solicitado
    public int obtenerElemento(int index) {
        // Manejar errores de índice fuera de rango
        if (index < 0 || index >= this.tamanio) {
            throw new IndexOutOfBoundsException("El índice " + index + " está fuera de rango.");
        }
        return this.arregloInterno[index];
    }


    //Muestra todos los elementos de un arreglo
    public void mostrartArreglo() {
        System.out.print("[");
        for (int i = 0; i < this.tamanio; i++) {
            System.out.print(this.arregloInterno[i]);
            if (i < this.tamanio - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("]");
    }

    // Devuelve la cantidad actual de elementos
    public int getTamanio() {
        return this.tamanio;
    }

    // Devuelve la capacidad máxima del arreglo
    public int getCapacidad() {
        return this.capacidad;
    }


    public static void main(String[] args) {
        DynamicArray arr = new DynamicArray();
        System.out.println("Capacidad inicial: " + arr.getCapacidad());
        System.out.println("Tamaño inicial: " + arr.getTamanio());

        // Insertar elementos
        System.out.println("\nInsertando 5 elementos...");
        arr.insertarElemento(3);
        arr.insertarElemento(7);
        arr.insertarElemento(9);
        arr.insertarElemento(13);
        arr.insertarElemento(15);
        arr.mostrartArreglo();
        System.out.println("Nuevo tamaño: " + arr.getTamanio());
        System.out.println("Nueva capacidad: " + arr.getCapacidad());

        // Eliminar el último elemento
        System.out.println("\nEliminando el último elemento...");
        arr.eliminarUltimoElemento();
        arr.mostrartArreglo();
        System.out.println("Tamaño actual: " + arr.getTamanio());

        // Obtener un elemento por su índice
        System.out.println("\nObteniendo el elemento en el índice 2: " + arr.obtenerElemento(2));
    }
}

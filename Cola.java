public class Cola extends ListaLigada {

    public void enqueue(int dato) {
        insertarFinal(dato); // Insertar al final
    }

    public int dequeue() {
        return eliminarInicio(); // Eliminar al inicio
    }

    public int peek() {
        if (cabeza == null) {
            System.out.println("La cola está vacía");
            return -1;
        }
        return cabeza.dato;
    }
}

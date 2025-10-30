public class Pila extends ListaLigada {

    public void push(int dato) {
        insertarInicio(dato); // Insertar al inicio
    }

    public int pop() {
        return eliminarInicio(); // Eliminar al inicio
    }

    public int peek() {
        if (cabeza == null) {
            System.out.println("La pila está vacía");
            return -1;
        }
        return cabeza.dato;
    }
}
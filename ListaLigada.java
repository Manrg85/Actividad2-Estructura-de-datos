public class ListaLigada {
    protected Nodo cabeza;

    public ListaLigada() {
        cabeza = null;
    }

    // Insertar al inicio
    public void insertarInicio(int dato) {
        Nodo nuevo = new Nodo(dato);
        nuevo.siguiente = cabeza;
        cabeza = nuevo;
    }

    // Insertar al final
    public void insertarFinal(int dato) {
        Nodo nuevo = new Nodo(dato);
        if (cabeza == null) {
            cabeza = nuevo;
        } else {
            Nodo temp = cabeza;
            while (temp.siguiente != null) {
                temp = temp.siguiente;
            }
            temp.siguiente = nuevo;
        }
    }

    // Eliminar el primer nodo
    public int eliminarInicio() {
        if (cabeza == null) {
            System.out.println("La lista está vacía");
            return -1;
        }
        int valor = cabeza.dato;
        cabeza = cabeza.siguiente;
        return valor;
    }

    // Mostrar lista
    public void mostrar() {
        Nodo temp = cabeza;
        while (temp != null) {
            System.out.print(temp.dato + " -> ");
            temp = temp.siguiente;
        }
        System.out.println("null");
    }

    // Ver si está vacía
    public boolean estaVacia() {
        return cabeza == null;
    }
}
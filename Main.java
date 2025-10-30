public class Main {
    public static void main(String[] args) {
        System.out.println("=== PRUEBAS CON PILA ===");
        Pila pila = new Pila();
        pila.push(10);
        pila.push(20);
        pila.push(30);
        pila.mostrar();
        System.out.println("Tope: " + pila.peek());
        pila.pop();
        pila.mostrar();

        System.out.println("\n=== PRUEBAS CON COLA ===");
        Cola cola = new Cola();
        cola.enqueue(1);
        cola.enqueue(2);
        cola.enqueue(3);
        cola.mostrar();
        System.out.println("Frente: " + cola.peek());
        cola.dequeue();
        cola.mostrar();
    }
}
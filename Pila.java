//GARCÍA CRUZ RAÚL OSMAR
public class Pila<T> {
    private T[] pila;
    private int tope;

    public Pila(){
        pila = (T[]) new Object[10];
        tope = -1;
    }

    public Pila(int cantidad){
        pila = (T[]) new Object[cantidad];
        tope = -1;
    }

    public boolean pilaVacia() {
        return tope == -1;
    }

    public boolean pilaLlena() {
        return tope == pila.length - 1;
    }

    public void push(T dato){
        if (pilaLlena()){
            System.out.println("Pila llena");
        } else {
            tope++;
            pila[tope] = dato;
        }
    }

    public T pop() {
        if (pilaVacia()) {
            System.out.println("Pila vacía");
            return null;
        } else {
            T dato = pila[tope];
            tope--;
            return dato;
        }
    }

    public String invierteCadena(String cadena) {
        Pila<Character> pila = new Pila<>(cadena.length());

        for (int i = 0; i < cadena.length(); i++) {
            pila.push(cadena.charAt(i));
        }

        StringBuilder invertida = new StringBuilder();
        while (!pila.pilaVacia()) {
            invertida.append(pila.pop());
        }

        return invertida.toString();
    }

    public boolean revisarSintaxis(String cadena) {
        Pila<Character> pila = new Pila<>(cadena.length());

        for (int i = 0; i < cadena.length(); i++) {
            char caracter = cadena.charAt(i);
            if (caracter == '(' || caracter == '[' || caracter == '{') {
                pila.push(caracter);
            }
            else if (caracter == ')' || caracter == ']' || caracter == '}') {

                if (pila.pilaVacia()) {
                    return false;
                }
                char tope = pila.pop();
                if ((caracter == ')' && tope != '(') ||
                        (caracter == ']' && tope != '[') ||
                        (caracter == '}' && tope != '{')) {
                    return false;
                }
            }
        }
        return pila.pilaVacia();
    }

    public static Pila<Integer> ordenarVector(int[] vector) {
        Pila<Integer> pilaOrdenada = new Pila<>(vector.length);
        Pila<Integer> pilaAuxiliar = new Pila<>(vector.length);

        for (int i = 0; i < vector.length; i++) {
            int actual = vector[i];
            while (!pilaOrdenada.pilaVacia()) {
                int elementoTope = pilaOrdenada.pop();

                if (elementoTope < actual) {
                    pilaAuxiliar.push(elementoTope);
                } else {
                    pilaOrdenada.push(elementoTope);
                    break;
                }
            }
            pilaOrdenada.push(actual);
            while (!pilaAuxiliar.pilaVacia()) {
                pilaOrdenada.push(pilaAuxiliar.pop());
            }
        }
        return pilaOrdenada;
    }

}
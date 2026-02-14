//GARCÍA CRUZ RAÚL OSMAR
public class Main {

    public static void main(String[] args) {

        Pila<String> metodosPila = new Pila<>();

        System.out.println("Invertir cadena");
        System.out.println("Hola a " + metodosPila.invierteCadena("Hola"));
        System.out.println("Java a " + metodosPila.invierteCadena("Java"));

        System.out.println("\nRevisar sintaxis");
        String sintaxisCorrecta = "{[()]}";
        String sintaxisIncorrecta = "{ [ ( ] } ]";

        System.out.println(sintaxisCorrecta + " a " + metodosPila.revisarSintaxis(sintaxisCorrecta));
        System.out.println(sintaxisIncorrecta + " a " + metodosPila.revisarSintaxis(sintaxisIncorrecta));

        System.out.println("\nOrdenar Vector");
        int[] vector1 = {3, 1, 2};
        int[] vector2 = {10, 5, 8};

        Pila<Integer> pilaOrdenada1 = Pila.ordenarVector(vector1);
        Pila<Integer> pilaOrdenada2 = Pila.ordenarVector(vector2);

        System.out.print("Vector {3, 1, 2} ordenado:\n ");
        while (!pilaOrdenada1.pilaVacia()) {
            System.out.print(pilaOrdenada1.pop() + " ");
        }
        System.out.println();

        System.out.print("Vector {10, 5, 8} ordenado: \n ");
        while (!pilaOrdenada2.pilaVacia()) {
            System.out.print(pilaOrdenada2.pop() + " ");
        }
        System.out.println();
    }
}
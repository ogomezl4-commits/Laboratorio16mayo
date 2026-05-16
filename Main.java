import java.util.Scanner;

class Termino {
    double coeficiente;
    int exponente;
    Termino siguiente;

    public Termino(double coeficiente, int exponente) {
        this.coeficiente = coeficiente;
        this.exponente = exponente;
        this.siguiente = null;
    }
}

class Polinomio {
    Termino cabeza;

    public void insertarFinal(double coeficiente, int exponente) {
        Termino nuevo = new Termino(coeficiente, exponente);

        if (cabeza == null) {
            cabeza = nuevo;
        } else {
            Termino actual = cabeza;

            while (actual.siguiente != null) {
                actual = actual.siguiente;
            }

            actual.siguiente = nuevo;
        }
    }

    public double evaluar(double x) {
        double resultado = 0;
        Termino actual = cabeza;

        while (actual != null) {
            resultado += actual.coeficiente * Math.pow(x, actual.exponente);
            actual = actual.siguiente;
        }

        return resultado;
    }

    public void mostrarPolinomio() {
        Termino actual = cabeza;

        while (actual != null) {
            System.out.print(actual.coeficiente + "x^" + actual.exponente);

            if (actual.siguiente != null) {
                System.out.print(" + ");
            }

            actual = actual.siguiente;
        }

        System.out.println();
    }
}

public class Main {
    public static void main(String[] args) {

        Scanner entrada = new Scanner(System.in);
        Polinomio polinomio = new Polinomio();

        System.out.print("Ingrese la cantidad de términos del polinomio: ");
        int cantidad = entrada.nextInt();

        for (int i = 1; i <= cantidad; i++) {
            System.out.println("\nTérmino " + i);

            System.out.print("Ingrese el coeficiente: ");
            double coeficiente = entrada.nextDouble();

            System.out.print("Ingrese el exponente: ");
            int exponente = entrada.nextInt();

            polinomio.insertarFinal(coeficiente, exponente);
        }

        System.out.println("\nPolinomio ingresado:");
        polinomio.mostrarPolinomio();

        System.out.println("\nTabla de valores:");
        System.out.println("x\tP(x)");

        for (double x = 0.0; x <= 5.0; x += 0.5) {
            double resultado = polinomio.evaluar(x);
            System.out.printf("%.1f\t%.2f%n", x, resultado);
        }

        entrada.close();
    }
}

import java.util.List;
import java.util.LinkedList;
import java.util.Arrays;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== PRUEBAS DE LA CLASE POLYNOMIALS ===");

        
        Polynomial p1 = new Polynomial(new double[]{1.0, 2.0, 3.0}); // 1 + 2x + 3x^2
        Polynomial p2 = new Polynomial(new double[]{4.0, 0.0, 5.0}); // 4 + 5x^2

        List<Polynomial> listaPolinomios = new LinkedList<>();
        listaPolinomios.add(p1);
        listaPolinomios.add(p2);

        
        Polynomials coleccion = new Polynomials(listaPolinomios);

        
        double[] resultadosEval = coleccion.evaluacionPorPolynomial(2.0);
        System.out.println("Evaluación en x = 2.0: " + Arrays.toString(resultadosEval));

        
        Polynomials derivadas = coleccion.derivadaPorPolynomial();
        System.out.println("\nCoeficientes de las derivadas:");
        for (double[] c : derivadas.getListaCoefficientsPorPolynomial()) {
            System.out.println(Arrays.toString(c));
        }

        
        System.out.println("\nMatriz de coeficientes originales:");
        double[][] matrizCoefs = coleccion.getArrayCoefficientsPorPolynomial();
        for (int i = 0; i < matrizCoefs.length; i++) {
            System.out.println("Polinomio " + i + ": " + Arrays.toString(matrizCoefs[i]));
        }
    }
}
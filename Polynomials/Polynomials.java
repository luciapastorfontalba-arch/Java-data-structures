import java.util.List;
import java.util.LinkedList;
import java.util.Iterator;
import java.io.PrintWriter;
import java.io.IOException;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.Scanner;
public class Polynomials {
    private List<Polynomial> lista = new LinkedList<Polynomial>();

    public Polynomials(List<Polynomial> lista) {
        Iterator<Polynomial> it = lista.iterator();
        while (it.hasNext()) {
            Polynomial p = it.next();
            Polynomial r = new Polynomial(p);
            this.lista.add(r);
        }
    }
    public List<Polynomial> getListaPolynomials() {
        return this.lista;
    }
    public double[] evaluacionPorPolynomial(double x) {
        double[] evaluados = new double[this.lista.size()];
        Iterator<Polynomial> it = this.lista.iterator();
        int i = 0;
        while (it.hasNext()) {
            Polynomial p = it.next();
            evaluados[i] = p.evaluar(x);
            i++;
        }
        return evaluados;
    }
    public Polynomials derivadaPorPolynomial() {
        List<Polynomial> ps = new LinkedList<Polynomial>();
        Iterator<Polynomial> it = this.lista.iterator();
        while (it.hasNext()) {
            Polynomial p = it.next();
            Polynomial q = p.derivada();
            ps.add(q);
        }
        Polynomials ss = new Polynomials(ps);
        return ss;
    }
    public List<double[]> getListaCoefficientsPorPolynomial() {
        List<double[]> coefs = new LinkedList<double[]>();
        Iterator<Polynomial> it = this.lista.iterator();
        while (it.hasNext()) {
            Polynomial p = it.next();
            coefs.add(p.getCoeficients());
        }
        return coefs;
    }
    public double[][] getArrayCoefficientsPorPolynomial() {
        double[][] coefss = new double[this.lista.size()][];
        Iterator<Polynomial> it = this.lista.iterator();
        int i = 0;
        while (it.hasNext()) {
            Polynomial p = it.next();
            coefss[i] = p.getCoeficients();
            i++;
        }
        return coefss;
    }
    public Polynomials(String archivo) throws IOException {
        File f = new File(archivo);
        FileReader fr = new FileReader(f);
        BufferedReader br = new BufferedReader(fr);

        br.readLine(); 
        String linea;

        while ((linea = br.readLine()) != null) {
            Scanner sc1 = new Scanner(linea);
            sc1.useDelimiter(";");
            List<Double> listaDoubles = new LinkedList<Double>();


            while (sc1.hasNextDouble()) {
                listaDoubles.add(sc1.nextDouble());
            }
            sc1.close();

            
            if (!listaDoubles.isEmpty()) {
                double[] coefs = new double[listaDoubles.size()];
                int i = 0;
                for (Double d : listaDoubles) {
                    coefs[i] = d;
                    i++;
                }
                Polynomial p = new Polynomial(coefs);
                this.lista.add(p);
            }
        }
        br.close(); 
    }
}






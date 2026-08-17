
import java.util.List;
import java.util.LinkedList;
import java.util.Iterator;
import java.util.ListIterator;

public class Polynomial {
    private List<Term> lista = new LinkedList<Term>();
    public Polynomial() {
        List<Term> lista = new LinkedList<Term>();
        this.lista = lista;
    }
    public Polynomial(double coef, int exp) {
        Term t = new Term(coef, exp);
    this.lista.add(t);
    }
    public Polynomial(Polynomial p) {
        Iterator<Term> it = p.lista.iterator();
        while (it.hasNext()) {
            Term t = it.next();
            Term tt = new Term(t);
            this.lista.add(tt);
        }
    }
    public Polynomial(double[] a) {
        for (int i = 0; i < a.length; i++) {
            Term t = new Term(a[i], i);
            this.lista.add(t);
        }
    }
    public int grado() {
        if(this.lista.isEmpty()){
            return -1;
        }
        int max=0;
        
        for(Term t: this.lista){
           if (max< t.getExp()){
               max=t.getExp();
           } 
        }
        
        return max ;
    }
    
    public boolean isCero() {
        return this.lista.isEmpty();
    }
    
    public Polynomial addition(Polynomial p) {
        if (this.isCero()) {
            return new Polynomial(p);
        }
        if (p.isCero()) {
            return new Polynomial(this);
        }
        
        Polynomial addition = new Polynomial();
        ListIterator<Term> list1 = this.lista.listIterator();
        ListIterator<Term> list2 = p.lista.listIterator();
        while (list1.hasNext() && list2.hasNext()) {
            Term t1 = list1.next();
            Term t2 = list2.next();
            if (t1.getExp() == t2.getExp()) {
                double coefaddition = t1.getCoef() + t2.getCoef();
                if (coefaddition != 0) {
                    addition.lista.add(new Term(coefaddition, t1.getExp()));
                }
                
            } else if (t1.getExp() > t2.getExp()) {
                addition.lista.add(t2);
                list1.previous();
            } else {
                addition.lista.add(t1);
                list2.previous();
            }
        }
        while (list1.hasNext() && !(list2.hasNext())) {
            Term t1 = list1.next();
            
            addition.lista.add(t1);
        }
        while (!(list1.hasNext()) && list2.hasNext()) {
            Term t2 = list2.next();
            addition.lista.add(t2);
        }
        return addition;
    }
    public Polynomial subtraction(Polynomial p) {
        Polynomial subtraction = new Polynomial();
        ListIterator<Term> l2 = p.lista.listIterator();
        ListIterator<Term> l1 = this.lista.listIterator();
        if (this.isCero()) {
            return new Polynomial(p.multiplicacion(-1));
        }
        if (p.isCero()) {
            return new Polynomial(this);
        }
        while (l1.hasNext() && l2.hasNext()) {
            Term t1 = l1.next();
            Term t2 = l2.next();
            if (t1.getExp() == t2.getExp()) {
                double coefsubtraction = t1.getCoef() - t2.getCoef();
                if (coefsubtraction != 0) {
                    subtraction.lista.add(new Term(coefsubtraction, t1.getExp()));
                }
            } else if (t1.getExp() > t2.getExp()) {
                l1.previous();
                subtraction.lista.add(new Term(-t2.getCoef(),t2.getExp()));
            } else {
                l2.previous();
                subtraction.lista.add(new Term(t1));
            }
        }
        while (l1.hasNext() && !(l2.hasNext())) {
            Term t1 = l1.next();
            subtraction.lista.add(new Term(t1));
        }
        while (!(l1.hasNext()) && l2.hasNext()) {
            Term t2 = l2.next();
            subtraction.lista.add(new Term(-t2.getCoef(),t2.getExp()));
        }
        return subtraction;
    }
    public Polynomial multiplicacion(double x) {
        Polynomial m = new Polynomial();
        Iterator<Term> it = this.lista.iterator();
        while (it.hasNext()) {
            Term t = it.next();
            Term p = new Term(t.getCoef() * x, t.getExp());
            m.lista.add(p);
        }
        return m;
    }
    public double evaluar(double x) {
        double evaluado = 0;
        Iterator<Term> it = this.lista.iterator();
        while (it.hasNext()) {
            Term t = it.next();
            evaluado += t.getCoef() * Math.pow(x, t.getExp());
        }
        return evaluado;
    }
    public double[] getCoeficients() {
        if(this.isCero() || this.grado() < 0){
            return new double[0];
        }
        
        double[] coefs = new double[this.grado()+1];
        for(Term t : this.lista){
            coefs[t.getExp()]= t.getCoef();
        }
        return coefs;
    }
    public Polynomial derivada() {
        Polynomial p = new Polynomial();
        for (Term t : this.lista) {
            if (t.getExp() > 0) {
                p.lista.add(new Term(t.getCoef() * t.getExp(), t.getExp() - 1));
            }
        }
        return p;
    }
    
    @Override
    public boolean equals(Object o) {
        boolean iguales = true;
        if (this == o) {
            return true;
        }
        if (o == null || !(o instanceof Polynomial)) {
            return false;
        }
        Polynomial p = (Polynomial) o;
        return this.lista.equals(p.lista);
    }
}



package sn.badaradev.app.model;

public class Duo <A, B> {
    private final A a;
    private final B b;

    public Duo(A a, B b) {
        if (a == null) {
            throw new IllegalArgumentException("A ne peut pas être nul");
        }
        if (b == null) {
            throw new IllegalArgumentException("B ne peut pas être nul");
        }
        this.a = a;
        this.b = b;
    }
    public A getA() {
        return a;
    }
    public B getB() {
        return b;
    }   
    public String toString() {
        return "Duo{" +
                "a=" + a +
                ", b=" + b +
                '}';
    }
    @Override
    public boolean equals(Object o){
        if (this == o) return true;
        if(!(o instanceof Duo)) return false;
        Duo<?, ?> duo = (Duo<?, ?>) o;
        return a.equals(duo.a) && b.equals(duo.b);
    }
    @Override
    public int hashCode(){
        return java.util.Objects.hash(a,b);
    } 

}
import java.util.Scanner;

public class Retangulo {
    private double base; // base > 0
    private double altura; // altura > 0
    public Retangulo() {
        this.base = 1;
        this.altura = 1;

    }
    public double getBase() {
        return base;
    
    }
    public void setBase(double base) {
        if (base > 0.0) {

        
        this.base = base;
    }
    public double getAltura() {
        return altura;
    }
    public void setAltura() {
        if altura > 0.0) {
            this.altura
    }

    }
    public double calcArea() {
        return base * altura;

    
    }
    public double calcDiagonal() {
        return Math.sqrt(base*base+altura*altura);
    }
}



/*
    Retangulo r1 = new Retangulo(4.0, 5.0);
    Retangulo r2 = new Retangulo();
    double area = r1.calcArea();
    double diagonal - r1.calcDiagonal();
    IO.println(r1.base);
/* */

 
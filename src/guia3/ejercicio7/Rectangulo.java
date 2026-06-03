package guia3.ejercicio7;

public class Rectangulo extends Figura {

    private double base;
    private double altura;

    public Rectangulo(double base, double altura, String color) {
        super(color);
        this.base = base;
        this.altura = altura;
    }

    @Override
    public double area() {
        return base * altura;
    }

    @Override
    public double perimetro() {
        return 2*base + 2*altura;
    }

    @Override
    public String toString() {
        return "Rectangulo " + "base=" + base + ", altura=" + altura + ' ';
    }
}
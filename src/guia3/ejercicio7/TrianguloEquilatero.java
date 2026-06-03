package guia3.ejercicio7;

public class TrianguloEquilatero extends Figura {

    private double lado;

    public TrianguloEquilatero(double lado, String color) {
        super(color);
        this.lado = lado;
    }

    @Override
    public double area() {
        return (Math.sqrt(3)/4)*Math.pow(lado, 2);
    }

    @Override
    public double perimetro() {
        return 3*lado;
    }

    @Override
    public String toString() {
        return "TrianguloEquilatero " + "lado=" + lado + ' ';
    }
}
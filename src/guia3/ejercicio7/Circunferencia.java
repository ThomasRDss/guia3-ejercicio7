package guia3.ejercicio7;

public class Circunferencia extends Figura {

    private double radio;

    public Circunferencia(double radio, String color) {
        super(color);
        this.radio = radio;
    }
    
    @Override
    public double area() {
        return Math.PI*Math.pow(radio, 2);
    }

    @Override
    public double perimetro() {
        return 2*Math.PI*radio;
    }

    @Override
    public String toString() {
        return "Circunferencia " + "radio=" + radio + ' ';
    }
}
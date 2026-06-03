package guia3.ejercicio7;

public abstract class Figura {

    private String color;

    public Figura(String color) {
        this.color = color;
    }
    
    public abstract double area();

    public abstract double perimetro();

    public void mostrarInfoDeFigura() {
        System.out.println(color + " area= " + area() + " perimetro= " + perimetro());
    }

    @Override
    public String toString() {
        return "Figura{" + "color=" + color + '}';
    }
}
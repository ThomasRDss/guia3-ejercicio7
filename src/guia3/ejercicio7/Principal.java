package guia3.ejercicio7;

public class Principal {

    public static void main(String[] args) {
        
        // 1. Instanciamos las distintas figuras (Polimorfismo: el tipo de referencia es Figura)
        Figura miCirculo = new Circunferencia(5.0, "Rojo");
        Figura miRectangulo = new Rectangulo(4.0, 6.0, "Azul");
        Figura miTriangulo = new TrianguloEquilatero(3.0, "Verde");

        System.out.println("=== B) EXPLOTACIÓN DE MÉTODOS AREA Y PERIMETRO ===");
        // Demostramos el uso individual de los métodos en una figura específica
        System.out.println("Área del rectángulo: " + miRectangulo.area());
        System.out.println("Perímetro del círculo: " + miCirculo.perimetro());
        System.out.println("Área del triángulo: " + miTriangulo.area());
        System.out.println();
        
        
        // 2. Instanciamos el grupo y agregamos las figuras
        GrupoDeFiguras miGrupo = new GrupoDeFiguras();
        miGrupo.agregarFiguras(miCirculo);
        miGrupo.agregarFiguras(miRectangulo);
        miGrupo.agregarFiguras(miTriangulo);

        System.out.println("=== C) EXPLOTACIÓN DEL MÉTODO mostrarInfoDeFiguras ===");
        // Al llamar a este método, la clase GrupoDeFiguras recorre la lista 
        // y ejecuta el método correspondiente según el tipo de objeto en tiempo de ejecución.
        miGrupo.mostrarInfoDeFiguras();
    }
}
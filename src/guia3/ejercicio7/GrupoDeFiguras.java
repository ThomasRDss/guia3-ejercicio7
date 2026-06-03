package guia3.ejercicio7;

import java.util.ArrayList;

public class GrupoDeFiguras {

    private ArrayList<Figura> figuras;

    public GrupoDeFiguras() {
        this.figuras = new ArrayList<Figura>();
    }
    
    public void agregarFiguras(Figura figura){
        figuras.add(figura);
    }
    
    public void mostrarInfoDeFiguras() {
        for (Figura figura : figuras) {
            System.out.print(figura);
            figura.mostrarInfoDeFigura();
        }
    }

    @Override
    public String toString() {
        return "GrupoDeFiguras{" + "figuras=" + figuras + '}';
    }
}
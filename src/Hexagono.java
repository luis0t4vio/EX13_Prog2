public class Hexagono extends FiguraGeometrica implements IFigura2D {
    
    private double lado;
    
    public Hexagono(double lado, String cor) {
        super("HEXAGONO", cor);
        this.lado = lado;
    }
    
    @Override
    public float perimetro() {
        return (float) (6 * lado);
    }
    
    @Override
    public float area() {
        // Fórmula: (3 * raiz(3) * lado²) / 2
        double areaCalculada = (3 * Math.sqrt(3) * Math.pow(lado, 2)) / 2;
        return (float) areaCalculada;
    }
    
    @Override
    public void desenha() {
        System.out.println("Desenhando Hexágono: " + this.toString());
    }
    
    @Override
    public String toString() {
        return super.toString() + " | Lado: " + lado + 
               " | Área: " + String.format("%.2f", area()) + 
               " | Perímetro: " + String.format("%.2f", perimetro());
    }
}
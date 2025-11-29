public class Quadrado extends FiguraGeometrica implements IFigura2D {
    
    private double lado;
    
    public Quadrado(double lado, String cor) {
        super("QUADRADO", cor);
        this.lado = lado;
    }
    
    @Override
    public float perimetro() {
        return (float) (4 * lado);
    }
    
    @Override
    public float area() {
        return (float) (lado * lado);
    }
    
    @Override
    public void desenha() {
        System.out.println("Desenhando Quadrado: " + this.toString());
    }
    
    @Override
    public String toString() {
        return super.toString() + " | Lado: " + lado + " | Área: " + area() + " | Perímetro: " + perimetro();
    }
}
public class Circulo extends FiguraGeometrica implements IFigura2D {
    
    private double raio;
    
    public Circulo(double raio, String cor) {
        super("CIRCULO", cor);
        this.raio = raio;
    }
    
    @Override
    public float perimetro() {
        // 2 * PI * R
        return (float) (2 * Math.PI * raio);
    }
    
    @Override
    public float area() {
        // PI * R²
        return (float) (Math.PI * Math.pow(raio, 2));
    }
    
    @Override
    public void desenha() {
        System.out.println("Desenhando Círculo: " + this.toString());
    }
    
    @Override
    public String toString() {
        // Formatamos para 2 casas decimais pois PI gera dízimas longas
        return super.toString() + " | Raio: " + raio + 
               " | Área: " + String.format("%.2f", area()) + 
               " | Perímetro: " + String.format("%.2f", perimetro());
    }
}
public class Triangulo extends FiguraGeometrica implements IFigura2D {
    
    private int lado1, lado2, lado3;
    
    public Triangulo(int l1, int l2, int l3, String cor) {
        super("TRIANGULO", cor);
        this.lado1 = l1;
        this.lado2 = l2;
        this.lado3 = l3;
    }
    
    // o que acontecerá se excluir esse método?
    @Override
    public float perimetro() {
        return lado1 + lado2 + lado3;
    }
    
    // o que acontecerá se excluir esse método?
    @Override
    public float area() {
        float s = perimetro() / 2;
        double areaCalculada = Math.sqrt(s * (s - lado1) * (s - lado2) * (s - lado3));
        return (float) areaCalculada;
    }
    
    // o que acontecerá se excluir esse método?
    @Override
    public void desenha() {
        System.out.println("Desenhando Triângulo: " + this.toString());
    }

    @Override
    public String toString() {
        return super.toString() + " Área: " + String.format("%.2f", this.area()) + "\n Perímetro: " + this.perimetro();
    }    
}
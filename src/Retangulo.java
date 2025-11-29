public class Retangulo extends FiguraGeometrica implements IFigura2D {
    
    private int comprimento, largura;
    
    public Retangulo(int comprimento, int largura, String cor) {
        super("RETANGULO", cor);
        this.comprimento = comprimento;
        this.largura = largura;
    }
    
    // o que acontecerá se excluir esse método?
    @Override
    public float perimetro() {
        return 2 * this.comprimento + 2 * this.largura;
    }
    
    // o que acontecerá se excluir esse método?
    @Override
    public float area() {
        return (float) this.comprimento * this.largura;
    }
    
    // o que acontecerá se excluir esse método?
    @Override
    public void desenha() {
        System.out.println("Desenhando retangulo " + this.toString());
    }

    @Override
    public String toString() {
        return super.toString() + "Área: " + this.area() + "\nPerímetro: " + this.perimetro();
    }
}
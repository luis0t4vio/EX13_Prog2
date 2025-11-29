public class Cilindro extends FiguraGeometrica implements Fig3D {
    
    private double raio;
    private double altura;
    
    public Cilindro(double raio, double altura, String cor) {
        super("CILINDRO", cor);
        this.raio = raio;
        this.altura = altura;
    }
    
    @Override
    public float volume() {
        return (float) (Math.PI * Math.pow(raio, 2) * altura);
    }
    
    @Override
    public float areaSuperficial() {
        return (float) (2 * Math.PI * raio * (raio + altura));
    }
    
    @Override
    public String toString() {
        return super.toString() + 
               " | Raio: " + raio + ", Alt: " + altura +
               " | Vol: " + String.format("%.2f", volume()) + 
               " | Área Sup: " + String.format("%.2f", areaSuperficial());
    }
}
public class Cubo extends FiguraGeometrica implements Fig3D {
    
    private double aresta;
    
    public Cubo(double aresta, String cor) {
        super("CUBO", cor);
        this.aresta = aresta;
    }
    
    @Override
    public float volume() {
        return (float) Math.pow(aresta, 3);
    }
    
    @Override
    public float areaSuperficial() {
        return (float) (6 * Math.pow(aresta, 2));
    }
    
    @Override
    public String toString() {
        return super.toString() + 
               " | Aresta: " + aresta +
               " | Vol: " + String.format("%.2f", volume()) + 
               " | Área Sup: " + String.format("%.2f", areaSuperficial());
    }
}
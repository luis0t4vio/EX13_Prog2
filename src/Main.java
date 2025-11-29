public class Main {
    
    public static void main(String args[]) {

        FiguraGeometrica figuras[] = new FiguraGeometrica[10];
        
        figuras[0] = new Retangulo(5, 3, "azul");
        figuras[1] = new Retangulo(5, 10, "amarelo");
        figuras[2] = new Retangulo(15, 3, "verde");
        figuras[3] = new Triangulo(5, 6, 8, "preto");
        figuras[4] = new Triangulo(3, 8, 3, "vermelho");
        figuras[5] = new Quadrado(4, "roxo");
        figuras[6] = new Circulo(2.5, "laranja");
        figuras[7] = new Hexagono(6, "cinza");
        figuras[8] = new Cubo(3, "dourado");
        figuras[9] = new Cilindro(4, 7, "prateado");

        for (int i = 0; i < figuras.length; i++) {
            if (figuras[i] != null) {
                FiguraGeometrica fig = figuras[i];
                System.out.println(fig.toString());

                if (fig instanceof Fig3D) {
                    Fig3D fig3d = (Fig3D) fig;
                    System.out.println("[INFO] Esta é uma forma Tridimensional.");
                    System.out.printf("       Volume: %.2f\n", fig3d.volume());
                }
                
                if (fig instanceof IFigura2D) {
                    IFigura2D fig2d = (IFigura2D) fig;
                    System.out.println("[INFO] Esta é uma forma Bidimensional.");
                    System.out.print("       Ação: ");
                    fig2d.desenha();
                }
            }
        }
    }
    
    public static void imprimeListaDeFiguras(FiguraGeometrica listaFiguras[]) { 
        testarFiguras(listaFiguras);
    }
    
    public static void testarFiguras(FiguraGeometrica listaFiguras[]) {
        System.out.println(" RELATÓRIO GERAL ");
        
        for (int i = 0; i < listaFiguras.length; i++) {
            if (listaFiguras[i] != null) {
                FiguraGeometrica fig = listaFiguras[i];
                System.out.println("Objeto na posição [" + i + "]: " + fig.getTipo());

                if (fig instanceof IFigura2D) {
                    IFigura2D f2D = (IFigura2D) fig;
                    
                    System.out.println("ID: " + fig.getID() + " | Cor: " + fig.getCor());
                    System.out.printf("Área: %.2f\n", f2D.area());
                    System.out.printf("Perímetro: %.2f\n", f2D.perimetro());
                    System.out.print("Ação Visual: ");
                    f2D.desenha();
                }
            }
        }
    }
}
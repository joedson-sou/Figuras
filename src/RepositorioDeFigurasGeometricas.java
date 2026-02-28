import java.util.ArrayList;
import java.util.List;

public class RepositorioDeFigurasGeometricas {

    private List<FigurasGeometricas2D> figuras =  new ArrayList<>();

    public boolean adiconarFiguras(FigurasGeometricas2D figura){
        return figuras.add(figura);

    }

    public FigurasGeometricas2D removerFiguras(int posicao){
        return figuras.remove(posicao);
    }

    public void recuperarArea(int posicao){
        System.out.println(figuras.get(posicao).Area());
    }

    public void recuperarPerimetro(int posicao){
        System.out.println(figuras.get(posicao).Perimetro());
    }

    public void recuperarTipo(int posicao){
        System.out.println(figuras.get(posicao).descricao());
    }

    public void recuperaFig(int posicao){
        recuperarTipo(posicao);
        recuperarArea(posicao);
        recuperarPerimetro(posicao);

    }

    public String listaFiguras(){
        String str = "";
        int posicao = 1;
        for (FigurasGeometricas2D fig : figuras) {
            str += "Posição: " + posicao + "\n";
            str += fig.toString() + "\n";
            posicao++;
        }
        return str;
    }
}

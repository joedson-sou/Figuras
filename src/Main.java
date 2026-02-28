import java.sql.PreparedStatement;
import java.util.Scanner;

public class Main {
    static void main(String[] args) throws Exception {

        RepositorioDeFigurasGeometricas repositorio = new RepositorioDeFigurasGeometricas();
        Scanner sc = new Scanner(System.in);
        int op = -1;

        do{
            imprimeMenu();
            op = receberOpcao(sc);

            switch(op){
                case 1:
                    adionarFiguras(sc, repositorio);
                    break;
                case 2:
                    removerFig(sc, repositorio);
                    break;
                case 3:
                    recuperarFig(sc, repositorio);
                    break;
                case 4:
                    listarFig(repositorio);
                        break;
            }
            System.out.println("Op: " + op);
        }while(op!=5);
        System.out.println("fim do programa");

    }

    private static void listarFig(RepositorioDeFigurasGeometricas repositorio) {
        System.out.println(repositorio.listaFiguras());
    }

    private static void recuperarFig(Scanner sc, RepositorioDeFigurasGeometricas repositorio) {
        System.out.println(repositorio.listaFiguras());
        System.out.println("Digite qual figura deseja recuperar pela posição:");
        int posicao = sc.nextInt();
        repositorio.recuperaFig(posicao);
    }

    private static void removerFig(Scanner sc, RepositorioDeFigurasGeometricas repositorio) {
        repositorio.listaFiguras();
        System.out.println("Qual figura que deseja remover? \nDigite sua posição");
        int posicao = sc.nextInt();
        repositorio.removerFiguras(posicao);
    }

    private static void adionarFiguras(Scanner sc, RepositorioDeFigurasGeometricas repositorio) {
        System.out.println("Qual tipo de figura deseja adicionar? \n1: Círculo \n2: Quadrado");

        int opcao = sc.nextInt();

        if (opcao == 1){
            System.out.println("Digite o raio do Círculo");
            double raio = sc.nextDouble();
            repositorio.adiconarFiguras(new circulo(raio));
        }
        else if (opcao == 2){
            System.out.println("Digite o lado do Quadrado");
            double lado = sc.nextDouble();
            repositorio.adiconarFiguras(new quadrado(lado));
        }
    }

    private static int receberOpcao(Scanner sc) throws Exception{
        int op = sc.nextInt();
        try{
            if(op < 1 || op > 5)
                throw new Exception("Digite um número que corresponda a uma das opções");
        }
        catch (Exception e){
            receberOpcao(sc);
        }

        return op;
    }

    private static void imprimeMenu() {
        System.out.println("1: ADICIONAR FIGURA \n2: REMOVER FIGURA \n3: RECUPERAR AREA, PERIMETRO E TIPO DE FIGURA \n4: LISTAR FIGURAS \n5: SAIR");
    }
}

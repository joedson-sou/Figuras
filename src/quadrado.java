public class quadrado implements FigurasGeometricas2D{

    private double lado;

    public quadrado(double lado) {
        this.lado = lado;
    }

    public double getLado() {
        return lado;
    }

    public void setLado(double lado) {
        this.lado = lado;
    }

    @Override
    public double Area() {
        return lado*lado;
    }

    @Override
    public String descricao() {
        return "Quadrado";
    }

    @Override
    public double Perimetro() {
        return lado*4;
    }

    @Override
    public String toString() {
        return "Quadrado:\n" +
                "\nÁrea: " + Area() +
                "\nPerimetro: " + Perimetro() + "\n";
    }

    @Override
    public int compareTo(FigurasGeometricas2D o) {
        return Double.compare(Area(), o.Area());
    }
}

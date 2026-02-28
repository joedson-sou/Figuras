public class circulo implements FigurasGeometricas2D{

    private double raio;

    public circulo(double raio) {
        this.raio = raio;
    }

    public double getRaio() {
        return raio;
    }

    public void setRaio(double raio) {
        this.raio = raio;
    }

    @Override
    public double Area() {
        return Math.PI * Math.pow(raio, 2);
    }

    @Override
    public double Perimetro() {
        return 2 *(Math.PI * raio);
    }

    @Override
    public String descricao() {
        return "Círculo";
    }

    @Override
    public String toString() {
        return "Círculo:\n " +
                "\nÁrea: " + Area() +
                "\nPerimetro: "  + Perimetro() + "\n";
    }
    @Override
    public int compareTo(FigurasGeometricas2D o) {
        return Double.compare(Area(), o.Area());
    }
}

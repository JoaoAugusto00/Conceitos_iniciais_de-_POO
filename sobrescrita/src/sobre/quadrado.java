package sobre;

public class quadrado extends Geometrica {

    private int lado;

    public quadrado(String nome, int lado) {
        super(nome);
        this.lado = lado;
    }

    public int getLado() {
        return lado;
    }

    public void setLado(int lado) {
        this.lado = lado;
    }

    @Override
    public int calcula() {

        return lado * lado;
    }
}

package sobre;

public class Triangulo extends quadrado {

    private int altura;

    public Triangulo(String nome, int lado, int altura) {
        super(nome, lado);
        this.altura = altura;
    }

    public int getAltura() {
        return altura;
    }

    public void setAltura(int altura) {
        this.altura = altura;
    }

    @Override
    public int calcula() {

        return (getLado() * altura) / 2;

    }

}

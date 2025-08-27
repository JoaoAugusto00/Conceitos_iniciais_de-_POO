package heranca;

public class Terrestre extends Veiculo {

    private int qtdRodas;

    public Terrestre(String motor, int qtdPassageiros, int qtdRodas) {
        super(motor, qtdPassageiros);
        this.qtdRodas = qtdRodas;
    }

    public int getQtdRodas() {
        return qtdRodas;
    }

    public void setQtdRodas(int qtdRodas) {
        this.qtdRodas = qtdRodas;
    }

}

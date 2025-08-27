package heranca;

public class Aquatico extends Veiculo {

    private String Tipo_casco;

    public Aquatico(String motor, int qtdPassageiros, String tipo_casco) {
        super(motor, qtdPassageiros);
        Tipo_casco = tipo_casco;
    }

    public String getTipo_casco() {
        return Tipo_casco;
    }

    public void setTipo_casco(String tipo_casco) {
        Tipo_casco = tipo_casco;
    }

}

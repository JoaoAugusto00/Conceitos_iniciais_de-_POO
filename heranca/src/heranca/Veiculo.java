package heranca;

import java.security.PublicKey;

public class Veiculo {

    public String motor;
    public int qtdPassageiros;

    public Veiculo(String motor, int qtdPassageiros) {
        super();
        this.motor = motor;
        this.qtdPassageiros = qtdPassageiros;
    }

    public String getMotor() {
        return motor;
    }

    public void setMotor(String motor) {
        this.motor = motor;
    }

    public int getQtdPassageiros() {
        return qtdPassageiros;
    }

    public void setQtdPassageiros(int qtdPassageiros) {
        this.qtdPassageiros = qtdPassageiros;
    }

}

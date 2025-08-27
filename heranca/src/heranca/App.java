package heranca;

import java.util.Scanner;

public class App {
    public static void main(String[] args) {

        int qtdRodas;
        String motor;
        int qtdPassageiros;
        String Tipo_casco;
        Scanner teclado = new Scanner(System.in);
        System.out.println("Terrestre : quantidade de rodas");
        qtdRodas = teclado.nextInt();
        System.out.println("Terrestre : tipo de Motor :");
        motor = teclado.next();
        System.out.println("Terrestre : quantidade de passageiros ");
        qtdPassageiros = teclado.nextInt();

        Terrestre t = new Terrestre(motor, qtdRodas, qtdPassageiros);

        System.out.println("Aquatico : Tipo de casco");
        Tipo_casco = teclado.next();
        System.out.println("Aquatico : tipo de Motor :");
        motor = teclado.next();
        System.out.println("Aquatico : quantidade de passageiros ");
        qtdPassageiros = teclado.nextInt();

        Aquatico A = new Aquatico(motor, qtdPassageiros, Tipo_casco);

        System.out.println(
                "Motor" + t.getMotor() + "\nPassageiros " + t.getQtdPassageiros() + "\nRodas:" + t.getQtdRodas());

        System.out.println("Motor" + A.getMotor() + "\nPassageiros " + A.getQtdPassageiros() + "\nTipo casco:"
                + A.getTipo_casco());

    }
}

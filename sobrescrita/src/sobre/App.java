package sobre;

public class App {
    public static void main(String[] args) {

        quadrado q = new quadrado("quad", 20);
        Triangulo t = new Triangulo("tri", 20, 50);

        int result;

        result = q.calcula();
        System.out.println("area do quadrado:" + result);
        result = t.calcula();
        System.out.println("area do triangulo:" + result);

    }
}

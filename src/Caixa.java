public class Caixa {

    public static void main(String[] args) {

        double comprimento = 5;
        double largura = 4;
        double altura = 3;

        double area = 2 * (
                comprimento * largura +
                comprimento * altura +
                largura * altura
        );

        System.out.println("Área da caixa: " + area);
    }
}
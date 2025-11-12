import java.util.Scanner;

public class App {
    public static void main(String[] args) {



    int dolar;
    dolar = 5;
    int euro;
    euro = 6;
    int libra;
    libra = 7;

    Scanner dinheiroScanner = new Scanner(System.in);

    System.out.println("Digite a quantidade de dinheiro que você possui em reais:");
    int valorReal = dinheiroScanner.nextShort();
    System.out.println("Escolha a moeda para conversão: 1 - Dólar, 2 - Euro, 3 - Libra");
    int escolhaMoeda = dinheiroScanner.nextShort();
    int valorConvertido;
    switch (escolhaMoeda) {
        case 1:
            valorConvertido = (int) (valorReal / dolar);
            System.out.println("Você possui " + valorConvertido + " dólares.");
            break;
        case 2:
            valorConvertido = (int) (valorReal / euro);
            System.out.println("Você possui " + valorConvertido + " euros.");
            break;
        case 3:
            valorConvertido = (int) (valorReal / libra);
            System.out.println("Você possui " + valorConvertido + " libras.");
            break;
        default:
            System.out.println("Opção inválida.");
            break;  
       
    }

    dinheiroScanner.close();
}
}
// File: CalculaDesconto.java
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class CalculaDesconto {
    public static void main(String[] args) {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        try {
            System.out.print("Digite o valor do produto: ");
            double valorProduto = Double.parseDouble(br.readLine());

            System.out.print("Digite o percentual de desconto: ");
            double percentualDesconto = Double.parseDouble(br.readLine());

            double valorDesconto = valorProduto * percentualDesconto / 100;
            double valorComDesconto = valorProduto - valorDesconto;

            System.out.printf("\nValor do desconto: R$ %.2f\n", valorDesconto);
            System.out.printf("Valor com desconto: R$ %.2f\n", valorComDesconto);

        } catch (IOException | NumberFormatException e) {
            System.out.println("Erro: " + e.getMessage());
        }
    }
}
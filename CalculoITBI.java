import javax.swing.JOptionPane;

public class CalculoITBI {
    public static void main(String[] args) {
        try {
            // Entrada de dados
            String valorTransacaoStr = JOptionPane.showInputDialog("Digite o valor da transação do imóvel:");
            String valorVenalStr = JOptionPane.showInputDialog("Digite o valor venal de referência:");
            String percentualStr = JOptionPane.showInputDialog("Digite o percentual do ITBI (%):");

            double valorTransacao = Double.parseDouble(valorTransacaoStr);
            double valorVenal = Double.parseDouble(valorVenalStr);
            double percentual = Double.parseDouble(percentualStr);

            // Determinar o maior valor
            double baseCalculo = Math.max(valorTransacao, valorVenal);

            // Calcular o imposto
            double valorImposto = baseCalculo * percentual / 100;

            // Exibir o resultado
            JOptionPane.showMessageDialog(null,
                    String.format("Base de cálculo: R$ %.2f\nValor do ITBI a pagar: R$ %.2f",
                            baseCalculo, valorImposto),
                    "Cálculo do ITBI",
                    JOptionPane.INFORMATION_MESSAGE);

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null,
                    "Erro: Digite apenas números válidos.",
                    "Entrada inválida",
                    JOptionPane.ERROR_MESSAGE);
        }
    }
}
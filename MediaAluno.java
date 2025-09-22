import javax.swing.JOptionPane;

public class MediaAluno {
    public static void main(String[] args) {
        try {
            // Entrada das notas
            String prova1Str = JOptionPane.showInputDialog("Digite a nota da Prova 1:");
            String prova2Str = JOptionPane.showInputDialog("Digite a nota da Prova 2:");
            String trabalhoStr = JOptionPane.showInputDialog("Digite a nota do Trabalho:");

            double prova1 = Double.parseDouble(prova1Str);
            double prova2 = Double.parseDouble(prova2Str);
            double trabalho = Double.parseDouble(trabalhoStr);

            // Calculando a média
            double media = (prova1 + prova2 + trabalho) / 3;

            // Verificando resultado
            String resultado;
            if (media >= 6.0) {
                resultado = "Aprovado";
            } else {
                resultado = "Reprovado";
            }

            // Exibindo a média e o resultado
            JOptionPane.showMessageDialog(null,
                    String.format("Média: %.2f\nResultado: %s", media, resultado),
                    "Resultado Final",
                    JOptionPane.INFORMATION_MESSAGE);

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null,
                    "Por favor, digite apenas números válidos para as notas.",
                    "Erro de entrada",
                    JOptionPane.ERROR_MESSAGE);
        }
    }
}
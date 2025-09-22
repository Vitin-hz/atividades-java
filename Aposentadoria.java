import javax.swing.JOptionPane;

public class Aposentadoria {
    public static void main(String[] args) {
        try {
            // Entrada de dados
            String idadeStr = JOptionPane.showInputDialog("Digite sua idade:");
            String sexo = JOptionPane.showInputDialog("Digite seu sexo (M/F):");
            String contribStr = JOptionPane.showInputDialog("Digite o tempo de contribuição (em anos):");

            int idade = Integer.parseInt(idadeStr);
            int contribuicao = Integer.parseInt(contribStr);
            sexo = sexo.trim().toUpperCase(); // normaliza para M/F

            boolean direito = false;
            int falta = 0;

            if (sexo.equals("F")) { // mulher
                if (idade >= 60 || contribuicao >= 30) {
                    direito = true;
                } else {
                    falta = 30 - contribuicao;
                }
            } else if (sexo.equals("M")) { // homem
                if (idade >= 65 || contribuicao >= 35) {
                    direito = true;
                } else {
                    falta = 35 - contribuicao;
                }
            } else {
                JOptionPane.showMessageDialog(null,
                        "Sexo inválido! Digite M para masculino ou F para feminino.",
                        "Erro",
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            // Saída
            if (direito) {
                JOptionPane.showMessageDialog(null,
                        "Você já tem o direito à aposentadoria.",
                        "Resultado",
                        JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(null,
                        "Faltam " + falta + " ano(s) de contribuição para você se aposentar.",
                        "Resultado",
                        JOptionPane.INFORMATION_MESSAGE);
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(null,
                    "Digite apenas números válidos para idade e tempo de contribuição.",
                    "Erro de entrada",
                    JOptionPane.ERROR_MESSAGE);
        }
    }
}
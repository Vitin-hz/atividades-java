import java.util.Scanner;

public class VitoriasNecessarias {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite os pontos do líder: ");
        int pontosLider = sc.nextInt();

        System.out.print("Digite os pontos do lanterna: ");
        int pontosLanterna = sc.nextInt();

        sc.close();

        if (pontosLanterna >= pontosLider) {
            System.out.println("Vitórias necessárias para alcançar o líder: 0");
            return;
        }

        int diferenca = pontosLider - pontosLanterna;
        // arredondamento para cima sem usar Math.ceil: (diferenca + 2) / 3
        int vitorias = (diferenca + 2) / 3;

        System.out.println("Vitórias necessárias para alcançar o líder: " + vitorias);
    }
}
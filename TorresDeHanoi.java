public class TorresDeHanoi {

    static long movimentos = 0;

    public static void mover(int n, char origem, char destino, char auxiliar) {
        if (n == 1) {
            movimentos++;
            return;
        }
        mover(n - 1, origem, auxiliar, destino);
        movimentos++;
        mover(n - 1, auxiliar, destino, origem);
    }

    public static void testarInstancia(int n) {
        movimentos = 0;

        if (n > 30) {
            System.out.printf("\nAtenção! A instância de %d discos vai demorar muito para terminar.\n", n);
            System.out.println("Deixe o programa rodando no fundo para ver o resultado final...");
        }

        long inicio = System.currentTimeMillis();

        mover(n, 'A', 'C', 'B');

        long fim = System.currentTimeMillis();
        long tempoTotal = fim - inicio;

        long horas = (tempoTotal / (1000 * 60 * 60)) % 24;
        long minutos = (tempoTotal / (1000 * 60)) % 60;
        long segundos = (tempoTotal / 1000) % 60;
        long milisseg = tempoTotal % 1000;

        System.out.printf("\nInstância: %d discos\n", n);
        System.out.printf("Movimentos realizados: %d\n", movimentos);
        System.out.printf("Tempo de execução: %02d:%02d:%02d:%03d\n",
                horas, minutos, segundos, milisseg);
    }

    public static void main(String[] args) {
        int[] instancias = {1, 10, 20, 30, 40, 41};
        for (int n : instancias) {
            System.out.printf("\nExecutando instância de %d discos...\n", n);
            testarInstancia(n);
        }
    }
}

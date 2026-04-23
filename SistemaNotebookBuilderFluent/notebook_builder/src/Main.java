import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("=== Monte seu Notebook ===");

        System.out.print("Processador: ");
        String processador = sc.nextLine();

        System.out.print("Memória RAM: ");
        String ram = sc.nextLine();

        System.out.print("Armazenamento: ");
        String armazenamento = sc.nextLine();

        System.out.print("Placa de Vídeo: ");
        String placa = sc.nextLine();

        System.out.print("Sistema Operacional: ");
        String so = sc.nextLine();

        Notebook notebook = new Notebook.Builder()
                .comProcessador(processador)
                .comMemoriaRAM(ram)
                .comArmazenamento(armazenamento)
                .comPlacaDeVideo(placa)
                .comSistemaOperacional(so)
                .build();

        System.out.println("\n=== Notebook Montado ===");
        System.out.println(notebook);

        sc.close();
    }
}
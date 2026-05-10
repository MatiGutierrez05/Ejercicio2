import java.util.Scanner;

public class MainIP {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final int MAX = 3;
        RegistroIP[] registros = new RegistroIP[MAX];

        System.out.println("INGRESO DE LOGS DE RED");
        for (int i = 0; i < registros.length; i++) {
            System.out.print("Ingrese la dirección IP: ");
            String ip = sc.nextLine();
            System.out.print("Ingrese hora de acceso:");
            String hora = sc.nextLine();
            System.out.print("¿Es una IP permitida?: ");
            boolean acceso = Boolean.parseBoolean(sc.nextLine());

            registros[i] = new RegistroIP(ip, hora, acceso);
        }

        System.out.println("\nESTADO DE CONEXIONES");
        for (int i = 0; i < registros.length; i++) {
            registros[i].mostrarEstado();
        }
    }
}
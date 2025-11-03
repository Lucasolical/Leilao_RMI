import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;
import java.util.Scanner;

public class Cliente {
    public static void main(String[] args){
        try {
            int valueR = 2;
            Scanner scanner = new Scanner(System.in);
            Registry registro = LocateRegistry.getRegistry("localhost", 1099);
            
            LeilaoInterface leilo = (LeilaoInterface) registro.lookup("interface");
            System.out.println("escolha uma opção: registrar, consultar, ofertar ou sair");
            String teclado = scanner.nextLine();
            while (!teclado.equals("sair")) {
                System.out.println("Você escolheu: " + teclado);
                switch (teclado) {
                    case "registrar":
                    while (valueR != 1) {
                            System.out.println("Digite seu nome:");
                            String nome = scanner.nextLine();
                            valueR = leilo.RegistrarCliente(nome,0);
                        }
                        break;
                    case "consultar":
                        leilo.ConsultarLance();
                        break;
                    case "ofertar":
                        leilo.OfertarLance();
                        break;
                    default:
                        System.out.println("Comando inválido");
                        break;
                }
                System.out.println("escolha mais uma opção: registrar, consultar, ofertar ou sair");
                teclado = scanner.nextLine();
            }

            scanner.close();
            
        } catch (Exception e) {
            System.err.println("Erro durante a execução do Cliente RMI:");
            e.printStackTrace();
            // TODO: handle exception
        }finally {
            System.out.println("Cliente finalizado.");
        }


    }
}

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class Servidor {
    public static void main(String[] args){
        try {
            LeilaoInterface leilo = new Leilao();
            Registry registro = LocateRegistry.createRegistry(1099);
            registro.rebind("interface", leilo);
            
        } catch (Exception e) {
            // TODO: handle exception
        }

    }

}

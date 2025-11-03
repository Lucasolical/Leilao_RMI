import java.rmi.server.UnicastRemoteObject;
import java.util.HashMap;
import java.util.Map;

public class Leilao extends UnicastRemoteObject implements LeilaoInterface {
    private Map<String, Double> clientes = new HashMap<>();

    protected Leilao() throws Exception {
        super();
        // TODO Auto-generated constructor stub
    }

    @Override
    public int RegistrarCliente(String cliente, double oferta) throws Exception {
        // TODO Auto-generated method stub
        if(clientes.isEmpty()){
            clientes.put(cliente,oferta);
            System.out.println("Registrando cliente...");
            System.out.println("Bem Vindo " + cliente + " ao leilão!");
            return 1;
        }
        else{
            for(String c: clientes.keySet()){
                if(c.equals(cliente)){
                    System.out.println("Cliente já registrado.");
                    return 0;
                }
            }
        }
        System.out.println("Registrando cliente...");
        System.out.println("Bem Vindo " + cliente + " ao leilão!");
        clientes.put(cliente,oferta);
        return 1;

    }

    @Override
    public void ConsultarLance() throws Exception {
        // TODO Auto-generated method stub
        System.out.println("Consultando lance...");
    }

    @Override
    public void OfertarLance() throws Exception {
        // TODO Auto-generated method stub
        System.out.println("Ofertando lance...");
    }

    @Override
    public void Sair() throws Exception {
        // TODO Auto-generated method stub
        System.out.println("Saindo...");
    }
    
}

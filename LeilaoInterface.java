import java.rmi.Remote;

public interface LeilaoInterface extends Remote {
    int RegistrarCliente(String cliente, double oferta)throws Exception;

    void ConsultarLance()throws Exception;

    void OfertarLance()throws Exception;

    void Sair()throws Exception;

}


import java.rmi.Remote;
import java.rmi.RemoteException;


public interface Menssagens extends Remote{

    public void lerMenssagem() throws RemoteException; 
    public void enviarMenssagem(String menssagem) throws RemoteException;
}
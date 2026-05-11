import java.rmi.*;
public interface ServerInterface extends Remote{

    public String Concat(String a, String b) throws RemoteException;

}
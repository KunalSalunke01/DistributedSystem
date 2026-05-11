import java.rmi.*;
import java.rmi.server.UnicastRemoteObject;

public class ServerImpl extends UnicastRemoteObject implements ServerInterface{

    public ServerImpl() throws RemoteException {
        super();
    }
    public String Concat(String a,String b) throws RemoteException{
        return a+b;
    }
}
import java.rmi.*;
import java.rmi.registry.LocateRegistry;

public class Server{
    public static void main(String args[]){
        
        try {
            LocateRegistry.createRegistry(1099);
            ServerImpl stub = new ServerImpl();
            Naming.rebind("rmi://localhost/server", stub);
            System.out.println("Server Running...");

        } catch (Exception e) {
            System.out.println(e);
        }        
    }
}
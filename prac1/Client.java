import java.rmi.*;
import java.util.Scanner;

public class Client {
    public static void main(String[] args) {
        try{
            Scanner sc = new Scanner(System.in);
            ServerInterface stub = (ServerInterface) Naming.lookup("rmi://localhost/server");
            
            System.out.println("Enter String 1:");
            String a = sc.nextLine();
            System.out.println("Enter String 2:");
            String b = sc.nextLine();
            System.out.println("Concate String:"+ stub.Concat(a, b));
        }catch(Exception e){
            System.out.println(e);
        }
    }
}

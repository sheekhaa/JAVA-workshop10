package rmiworkshop;

import java.rmi.Naming;
import java.rmi.registry.LocateRegistry;

public class RMIServer {

    public static void main(String[] args) {
        try {
            try {
                LocateRegistry.createRegistry(1099);
                System.out.println("RMI Registry started");
            } catch (Exception e) {
                System.out.println("RMI Registry already running");
            }

            RMIServices service = new RMIServicesImplement();
            Naming.rebind("rmi://localhost/RMIServices", service);

            System.out.println("RMI Server is running...");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}


package rmiServer;

import java.rmi.Naming;
import java.rmi.registry.LocateRegistry;

import rmiService.ConversionImpl;

public class ConversionServer {
    public static void main(String[] args) {
        try {
            LocateRegistry.createRegistry(1099);
            System.out.println("RMIRegistry démarré sur le port 1099");
            ConversionImpl service = new ConversionImpl();
            Naming.rebind("rmi://localhost:1099/ConversionService", service);
            System.out.println("Service de conversion publié. En attente des clients...");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

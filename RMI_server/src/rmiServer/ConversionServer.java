package rmiServer;

import rmiService.ConversionImpl;
import rmiService.IConversion;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class ConversionServer {

    public static void main(String[] args) {
        try {
            Registry registry = LocateRegistry.createRegistry(1099);
            System.out.println(">>> RMI Registry est actif sur le port 1099...");

            IConversion obj = new ConversionImpl();

            registry.rebind("conversionService", obj);

            System.out.println(">>> Service de conversion publié avec succès !");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

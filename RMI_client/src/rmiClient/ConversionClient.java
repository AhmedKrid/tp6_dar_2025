package rmiClient;

import rmiService.IConversion;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class ConversionClient {

    public static void main(String[] args) {
        try {
            Registry registry = LocateRegistry.getRegistry("localhost", 1099);

            IConversion stub = (IConversion) registry.lookup("conversionService");

            double euro = 500;
            double dinar = stub.convertirMontant(euro);

            System.out.println("---- Client RMI ----");
            System.out.println(euro + " € = " + dinar + " DT");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

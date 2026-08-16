import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class RMIServer {

    public static void main(String[] args) {

        try {
            Registry registry =
                    LocateRegistry.createRegistry(1099);

            TemperatureConverter converter =
                    new TemperatureConverterImpl();

            registry.rebind(
                    "TemperatureConverter",
                    converter
            );

            System.out.println("RMI Server is running...");
            System.out.println("Waiting for client requests...");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
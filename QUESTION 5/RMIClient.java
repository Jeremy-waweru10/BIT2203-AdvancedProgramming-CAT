import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class RMIClient {

    public static void main(String[] args) {

        try {
            Registry registry =
                    LocateRegistry.getRegistry(
                            "localhost",
                            1099
                    );

            TemperatureConverter converter =
                    (TemperatureConverter)
                    registry.lookup(
                            "TemperatureConverter"
                    );

            double celsius = 25;

            double fahrenheit =
                    converter.celsiusToFahrenheit(celsius);

            System.out.println(
                    celsius + " Celsius = "
                    + fahrenheit + " Fahrenheit"
            );

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
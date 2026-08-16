import java.net.URL;

public class URLParser {

    public static void main(String[] args) {

        try {
            String urlString =
                    "https://api.techstore.com:8443/products/category/electronics"
                    + "?sort=price&limit=20#reviews";

            URL url = new URL(urlString);

            // Display basic URL components
            System.out.println("Protocol: " + url.getProtocol());
            System.out.println("Host: " + url.getHost());
            System.out.println("Port: " + url.getPort());
            System.out.println("Path: " + url.getPath());

            // Display query parameters
            String query = url.getQuery();

            System.out.println("Query Parameters:");

            if (query != null) {
                String[] parameters = query.split("&");

                for (String parameter : parameters) {
                    String[] keyValue = parameter.split("=", 2);

                    if (keyValue.length == 2) {
                        System.out.println(
                                "  " + keyValue[0] + " = " + keyValue[1]
                        );
                    }
                }
            }

            // Display fragment
            System.out.println("Fragment: " + url.getRef());

        } catch (Exception e) {
            System.out.println("Invalid URL: " + e.getMessage());
        }
    }
}

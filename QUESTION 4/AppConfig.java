public class AppConfig {

    public UserRepository userRepository() {
        return new UserRepository();
    }

    public UserService userService() {
        return new UserService(userRepository());
    }

    public static void main(String[] args) {

        AppConfig config = new AppConfig();

        UserService service = config.userService();

        System.out.println(service.getUser(101));
    }
}
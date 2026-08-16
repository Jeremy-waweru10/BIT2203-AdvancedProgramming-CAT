public class UserService {

    private final UserRepository repository;

    public UserService(UserRepository repository) {
        this.repository = repository;
    }

    public String getUser(int id) {
        return repository.findUserById(id);
    }

    public static void main(String[] args) {

        UserRepository repository = new UserRepository();

        UserService service = new UserService(repository);

        System.out.println(service.getUser(101));
    }
}
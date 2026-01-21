package dengandi.notifier;

// Kelas UserService
public class UserService {
    private Notifier notifier;

    public UserService(Notifier notifier) {
        this.notifier = notifier;
    }

    public void registerUser(String name) {
        System.out.println("Registering user: " + name);
        notifier.notify(name);
    }
}


package tanpadi.notifier;

class UserService {
    public void registerUser(String name) {
        System.out.println("User registered: " + name);

        // Hardcoded: kirim email
        System.out.println("Sending email to " + name);
    }
}
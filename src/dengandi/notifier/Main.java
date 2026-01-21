package dengandi.notifier;

// Kelas Main untuk demonstrasi
public class Main {
    public static void main(String[] args) {
        // Menggunakan EmailNotifier
        UserService emailUserService = new UserService(new EmailNotifier());
        emailUserService.registerUser("John Doe");

        // Menggunakan SmsNotifier
        UserService smsUserService = new UserService(new SmsNotifier());
        smsUserService.registerUser("Jane Smith");

        // Menggunakan MultiNotifier dengan email dan SMS
        Notifier[] notifiers = {new EmailNotifier(), new SmsNotifier()};
        UserService multiUserService = new UserService(new MultiNotifier(notifiers));
        multiUserService.registerUser("Alice Johnson");
    }
}

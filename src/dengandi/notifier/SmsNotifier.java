package dengandi.notifier;

// Implementasi SmsNotifier
public class SmsNotifier implements Notifier {
    @Override
    public void notify(String name) {
        System.out.println("Sending SMS notification to " + name);
    }
}

package dengandi.notifier;

// Implementasi EmailNotifier
public class EmailNotifier implements Notifier {
    @Override
    public void notify(String name) {
        System.out.println("Sending email notification to " + name);
    }
}


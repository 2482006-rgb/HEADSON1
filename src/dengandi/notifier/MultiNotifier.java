package dengandi.notifier;

// Implementasi MultiNotifier
public class MultiNotifier implements Notifier {
    private Notifier[] notifiers;

    public MultiNotifier(Notifier[] notifiers) {
        this.notifiers = notifiers;
    }

    @Override
    public void notify(String name) {
        for (Notifier notifier : notifiers) {
            notifier.notify(name);
        }
    }
}

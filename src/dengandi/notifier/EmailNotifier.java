package dengandi.notifier;

// Implementasi 1: Email notification
class EmailNotifier implements Notifier {
    public void notify(String name) {
        System.out.println("Sending email to " + name);
    }
}
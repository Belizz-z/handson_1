package dengandi.notifier;

// Implementasi 3: Email & SMS
class MultiNotifier implements Notifier {
    public void notify(String name) {
        System.out.println("Sending email to " + name);
        System.out.println("Sending SMS to " + name);
    }
}
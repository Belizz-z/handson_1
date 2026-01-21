package dengandi.messagesender;

// Step 5: Penggunaan
public class Main {
    public static void main(String[] args) {

        // Pakai WhatsApp
        Messenger whatsapp = new WhatsAppMessenger();
        messageSender sender1 = new messageSender(whatsapp);
        sender1.sendMessage("Hello via WhatsApp!");

        // Ganti ke Telegram (tanpa ubah MessageSender!)
        Messenger telegram = new TelegramMessenger();
        messageSender sender2 = new messageSender(telegram);
        sender2.sendMessage("Hello via Telegram!");
    }
}
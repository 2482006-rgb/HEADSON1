package dengandi.messagesender;

// Step 3: Buat implementasi Telegram
class TelegramMessenger implements Messenger {
    public void send(String message) {
        System.out.println("[Telegram] Sending: " + message);
    }
}

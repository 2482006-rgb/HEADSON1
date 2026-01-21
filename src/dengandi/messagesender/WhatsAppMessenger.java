package dengandi.messagesender;

// Step 2: Buat implementasi WhatsApp
class WhatsAppMessenger implements Messenger {
    public void send(String message) {
        System.out.println("[WhatsApp] Sending: " + message);
    }
}

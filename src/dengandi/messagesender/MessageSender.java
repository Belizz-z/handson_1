package dengandi.messagesender;

class messageSender {
    private Messenger messenger;

    public messageSender(Messenger messenger) {
        this.messenger = messenger;
    }

    public void sendMessage(String message) {
        messenger.send(message);
    }
}
/*
 * Mediator Pattern
 * Centralizes communication between multiple objects.
 */
interface ChatMediator {
    void sendMessage(String message, User sender);
}

class ChatRoom implements ChatMediator {

    public void sendMessage(String message, User sender) {

        System.out.println(sender.name + ": " + message);
    }
}

class User {

    String name;
    ChatMediator mediator;

    User(String name, ChatMediator mediator) {
        this.name = name;
        this.mediator = mediator;
    }

    void send(String message) {
        mediator.sendMessage(message, this);
    }
}

public class MediatorPattern {
    public static void main(String[] args) {

        ChatMediator chatRoom = new ChatRoom();

        User user1 = new User("Rahul", chatRoom);
        User user2 = new User("Priya", chatRoom);

        user1.send("Hello everyone!");
        user2.send("Hi Rahul!");
    }
}
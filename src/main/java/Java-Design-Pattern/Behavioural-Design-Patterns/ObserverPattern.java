/*
 * Observer Pattern
 * Automatically notifies registered observers
 * whenever the subject's state changes.
 */
import java.util.ArrayList;
import java.util.List;

interface Observer {
    void update(String message);
}

class Subscriber implements Observer {

    String name;

    Subscriber(String name) {
        this.name = name;
    }

    public void update(String message) {
        System.out.println(name + " received: " + message);
    }
}

class YouTubeChannel {

    List<Observer> subscribers = new ArrayList<>();

    void subscribe(Observer observer) {
        subscribers.add(observer);
    }

    void uploadVideo(String video) {

        System.out.println("New video uploaded: " + video);

        // Notify all subscribers
        for (Observer observer : subscribers) {
            observer.update(video);
        }
    }
}

public class ObserverPattern {
    public static void main(String[] args) {

        YouTubeChannel channel = new YouTubeChannel();

        Observer s1 = new Subscriber("Rahul");
        Observer s2 = new Subscriber("Priya");

        channel.subscribe(s1);
        channel.subscribe(s2);

        channel.uploadVideo("Java Design Patterns");
    }
}
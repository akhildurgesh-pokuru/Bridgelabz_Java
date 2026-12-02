/*
 * Template Method Pattern
 * Defines the overall algorithm structure in a parent class.
 * Subclasses implement specific steps.
 */
abstract class Game {

    // Template method defines the sequence
    final void startGame() {
        start();
        play();
        end();
    }

    void start() {
        System.out.println("Game started.");
    }

    abstract void play();

    void end() {
        System.out.println("Game finished.");
    }
}

class Cricket extends Game {

    void play() {
        System.out.println("Playing Cricket.");
    }
}

class Football extends Game {

    void play() {
        System.out.println("Playing Football.");
    }
}

public class TemplateMethodPattern {
    public static void main(String[] args) {

        Game cricket = new Cricket();
        cricket.startGame();

        System.out.println();

        Game football = new Football();
        football.startGame();
    }
}
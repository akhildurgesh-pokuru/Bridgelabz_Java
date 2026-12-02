/*
 * Command Pattern
 * Encapsulates a request inside an object.
 */
interface Command {
    void execute();
}

class Light {

    void turnOn() {
        System.out.println("Light ON");
    }

    void turnOff() {
        System.out.println("Light OFF");
    }
}

class LightOnCommand implements Command {

    Light light;

    LightOnCommand(Light light) {
        this.light = light;
    }

    public void execute() {
        light.turnOn();
    }
}

class LightOffCommand implements Command {

    Light light;

    LightOffCommand(Light light) {
        this.light = light;
    }

    public void execute() {
        light.turnOff();
    }
}

class RemoteControl {

    void pressButton(Command command) {
        command.execute();
    }
}

public class CommandPattern {
    public static void main(String[] args) {

        Light light = new Light();

        Command on = new LightOnCommand(light);
        Command off = new LightOffCommand(light);

        RemoteControl remote = new RemoteControl();

        remote.pressButton(on);
        remote.pressButton(off);
    }
}
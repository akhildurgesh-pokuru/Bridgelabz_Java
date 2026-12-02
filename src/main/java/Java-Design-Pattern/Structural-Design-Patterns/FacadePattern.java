/*
 * Facade Pattern
 * Provides a simple interface to a complex subsystem.
 */
class CPU {
    void start() {
        System.out.println("CPU started.");
    }
}

class Memory {
    void load() {
        System.out.println("Memory loaded.");
    }
}

class HardDrive {
    void readData() {
        System.out.println("Hard drive reading data.");
    }
}

// Facade provides one simple operation
class ComputerFacade {

    CPU cpu = new CPU();
    Memory memory = new Memory();
    HardDrive hardDrive = new HardDrive();

    void startComputer() {
        cpu.start();
        memory.load();
        hardDrive.readData();

        System.out.println("Computer is ready.");
    }
}

public class FacadePattern {
    public static void main(String[] args) {

        ComputerFacade computer = new ComputerFacade();

        // One method performs multiple operations
        computer.startComputer();
    }
}
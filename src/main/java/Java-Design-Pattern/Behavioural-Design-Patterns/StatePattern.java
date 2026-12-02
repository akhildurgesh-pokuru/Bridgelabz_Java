/*
 * State Pattern
 * Changes an object's behavior depending on its current state.
 */
interface VendingState {
    void insertMoney();
    void selectProduct();
}

class NoMoneyState implements VendingState {

    public void insertMoney() {
        System.out.println("Money received.");
    }

    public void selectProduct() {
        System.out.println("Please insert money first.");
    }
}

class HasMoneyState implements VendingState {

    public void insertMoney() {
        System.out.println("Money already inserted.");
    }

    public void selectProduct() {
        System.out.println("Product selected. Dispensing product.");
    }
}

class VendingMachine {

    VendingState state;

    VendingMachine() {
        state = new NoMoneyState();
    }

    void setState(VendingState state) {
        this.state = state;
    }

    void insertMoney() {
        state.insertMoney();
    }

    void selectProduct() {
        state.selectProduct();
    }
}

public class StatePattern {
    public static void main(String[] args) {

        VendingMachine machine = new VendingMachine();

        machine.selectProduct();

        machine.insertMoney();

        // Machine changes to a new state
        machine.setState(new HasMoneyState());

        machine.selectProduct();
    }
}
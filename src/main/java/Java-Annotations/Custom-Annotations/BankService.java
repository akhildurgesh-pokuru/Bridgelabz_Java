/*
 * Demonstrates applying a custom annotation to methods.
 * The annotation stores a message describing each operation.
 */

public class BankService {

    @LogExecution(message = "Money deposited successfully")
    public void deposit() {
        System.out.println("Deposit operation completed");
    }

    @LogExecution(message = "Balance checked successfully")
    public void checkBalance() {
        System.out.println("Balance: Rs. 50000");
    }

    public void logout() {
        System.out.println("User logged out");
    }
}
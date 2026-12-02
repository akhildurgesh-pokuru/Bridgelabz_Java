/*
 * Chain of Responsibility Pattern
 * Passes a request through a chain of handlers.
 */
abstract class LeaveHandler {

    protected LeaveHandler next;

    void setNext(LeaveHandler next) {
        this.next = next;
    }

    abstract void handleRequest(int days);
}

class TeamLeader extends LeaveHandler {

    void handleRequest(int days) {

        if (days <= 2) {
            System.out.println("Team Leader approved leave.");
        } else if (next != null) {
            next.handleRequest(days);
        }
    }
}

class Manager extends LeaveHandler {

    void handleRequest(int days) {

        if (days <= 5) {
            System.out.println("Manager approved leave.");
        } else if (next != null) {
            next.handleRequest(days);
        }
    }
}

class Director extends LeaveHandler {

    void handleRequest(int days) {

        if (days <= 10) {
            System.out.println("Director approved leave.");
        } else {
            System.out.println("Leave request rejected.");
        }
    }
}

public class ChainOfResponsibilityPattern {
    public static void main(String[] args) {

        LeaveHandler teamLeader = new TeamLeader();
        LeaveHandler manager = new Manager();
        LeaveHandler director = new Director();

        // Create the chain
        teamLeader.setNext(manager);
        manager.setNext(director);

        teamLeader.handleRequest(7);
    }
}
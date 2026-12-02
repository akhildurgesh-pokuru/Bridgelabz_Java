/*
 * Proxy Pattern
 * Controls access to another object.
 */
interface Document {
    void open();
}

class RealDocument implements Document {

    public void open() {
        System.out.println("Document opened.");
    }
}

// Proxy controls access to the real document
class DocumentProxy implements Document {

    RealDocument document = new RealDocument();

    String userRole;

    DocumentProxy(String userRole) {
        this.userRole = userRole;
    }

    public void open() {

        if (userRole.equals("ADMIN")) {
            document.open();
        } else {
            System.out.println("Access denied.");
        }
    }
}

public class ProxyPattern {
    public static void main(String[] args) {

        Document adminDocument = new DocumentProxy("ADMIN");
        Document userDocument = new DocumentProxy("USER");

        adminDocument.open();
        userDocument.open();
    }
}
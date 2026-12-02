/*
 * Flyweight Pattern
 * Saves memory by sharing common object data.
 */
import java.util.HashMap;
import java.util.Map;

class TreeType {

    String name;
    String color;

    TreeType(String name, String color) {
        this.name = name;
        this.color = color;
    }

    void display(int x, int y) {
        System.out.println(name + " " + color
                + " tree at (" + x + "," + y + ")");
    }
}

class TreeFactory {

    private static Map<String, TreeType> treeTypes = new HashMap<>();

    static TreeType getTreeType(String name, String color) {

        String key = name + "-" + color;

        // Reuse existing object if available
        if (!treeTypes.containsKey(key)) {
            treeTypes.put(key, new TreeType(name, color));
        }

        return treeTypes.get(key);
    }
}

public class FlyweightPattern {
    public static void main(String[] args) {

        TreeType t1 = TreeFactory.getTreeType("Oak", "Green");
        TreeType t2 = TreeFactory.getTreeType("Oak", "Green");

        t1.display(10, 20);
        t2.display(30, 40);

        System.out.println(t1 == t2);
    }
}
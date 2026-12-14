
import java.util.LinkedList;

public class m5q6 {
    public static void main(String[] args) {

        // Create a LinkedList
        LinkedList<String> list = new LinkedList<>();

        // Insert elements
        list.add("Apple");
        list.add("Banana");
        list.add("Mango");
        list.add("Orange");

        System.out.println("Original LinkedList: " + list);

        // Insert an element
        list.add(2, "Grapes");
        System.out.println("After Insertion: " + list);

        // Delete an element
        list.remove("Banana");
        System.out.println("After Deletion: " + list);

        // Traverse the LinkedList
        System.out.println("Traversing LinkedList:");

        for (String fruit : list) {
            System.out.println(fruit);
        }
    }
}

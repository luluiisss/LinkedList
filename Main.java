// Main.java (Test the Linked List)
public class Main {
    public static void main(String[] args) {
        LinkedList list = new LinkedList();

        list.insertAtBeginning(10);
        list.insertAtEnd(20);
        list.insertAtEnd(30);
        list.insertAtPosition(1, 15);
        list.display(); // 10 -> 15 -> 20 -> 30 -> null

        System.out.println(list.search(20)); // true
        System.out.println(list.search(40)); // false

        list.deleteValue(15);
        list.display(); // 10 -> 20 -> 30 -> null

        list.deleteValue(10);
        list.display(); // 20 -> 30 -> null

        list.deleteValue(100); // Value not found
    }
}

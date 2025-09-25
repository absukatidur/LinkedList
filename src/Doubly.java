public class Doubly {
    static class Node {
        String name;
        double price;
        Node prev;
        Node next;

        Node(String name, double price) {
            this.name = name;
            this.price = price;
            this.prev = null;
            this.next = null;
        }
    }

    private Node head;
    private Node tail;

    public void addDrink(String name, double price) {
        Node newNode = new Node(name, price);
        if (head == null) {
            head = tail = newNode;
        } else {
            tail.next = newNode;
            newNode.prev = tail;
            tail = newNode;
        }
    }

    public void printDrinksForward() {
        Node curr = head;
        while (curr != null) {
            System.out.println("Drink: " + curr.name + ", Price: " + curr.price);
            curr = curr.next;
        }
    }

    public void printDrinksBackward() {
        Node curr = tail;
        while (curr != null) {
            System.out.println("Drink: " + curr.name + ", Price: " + curr.price);
            curr = curr.prev;
        }
    }
}
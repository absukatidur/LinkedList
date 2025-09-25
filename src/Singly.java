public class Singly {
    static class Node {
        String name;
        double price;
        Node next;

        Node(String name, double price) {
            this.name = name;
            this.price = price;
            this.next = null;
        }
    }
    private Node head;
    public void addDrink(String name, double price) {
        Node newNode = new Node(name, price);
        if (head == null) {
            head = newNode;
            return;
        }
        Node curr = head;
        while (curr.next != null) {
            curr = curr.next;
        }
        curr.next = newNode;
    }
    public void printDrinks() {
        Node curr = head;
        while (curr != null) {
            System.out.println("Drink: " + curr.name + ", Price: " + curr.price);
            curr = curr.next;
        }
    }
}


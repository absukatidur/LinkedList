public class Circular {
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
            newNode.next = head;
        } else {
            Node curr = head;
            while (curr.next != head) {
                curr = curr.next;
            }
            curr.next = newNode;
            newNode.next = head;
        }
    }

    public void printDrinks() {
        if (head == null) return;
        Node curr = head;
        do {
            System.out.println("Drink: " + curr.name + ", Price: " + curr.price);
            curr = curr.next;
        } while (curr != head);
    }

    public void printDrinksDoubleRound() {
        if (head == null) return;
        Node curr = head.next;
        int count = 0;
        do {
            System.out.println("Drink: " + curr.name + ", Price: " + curr.price);
            curr = curr.next;
            if (curr == head) count++;
        } while (count < 2);
    }

    public void printDoubleRoundStartFrom(String startName) {
        if (head == null) return;

        // Cari node dengan nama startName
        Node start = head;
        boolean found = false;
        do {
            if (start.name.equals(startName)) {
                found = true;
                break;
            }
            start = start.next;
        } while (start != head);

        if (!found) {
            System.out.println("Node with name '" + startName + "' not found.");
            return;
        }

        // Putaran pertama: mulai dari head
        Node curr = head;
        System.out.println("Start From Head:");
        do {
            System.out.println("Drink: " + curr.name + ", Price: " + curr.price);
            curr = curr.next;
        } while (curr != head);

        // Putaran kedua: mulai dari node startName
        curr = start;
        System.out.println("Start From " + startName + ":");
        do {
            System.out.println("Drink: " + curr.name + ", Price: " + curr.price);
            curr = curr.next;
        } while (curr != start);
    }
}

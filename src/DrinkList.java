public class DrinkList {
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
}

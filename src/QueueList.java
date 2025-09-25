public class QueueList extends DrinkList {
    private Node front, rear;

    public void enqueue(String name, double price) {
        Node newNode = new Node(name, price);
        if (rear == null) {
            front = rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
    }

    public void printQueue() {
        Node curr = front;
        while (curr != null) {
            System.out.println("Drink: " + curr.name + ", Price: " + curr.price);
            curr = curr.next;
        }
    }
}

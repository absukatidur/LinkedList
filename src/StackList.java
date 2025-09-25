public class StackList extends DrinkList {
    private Node top;

    public void push(String name, double price) {
        Node newNode = new Node(name, price);
        newNode.next = top;
        top = newNode;
    }

    public void printStack() {
        Node curr = top;
        while (curr != null) {
            System.out.println("Drink: " + curr.name + ", Price: " + curr.price);
            curr = curr.next;
        }
    }
}

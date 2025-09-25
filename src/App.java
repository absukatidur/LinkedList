public class App {
    public static void main(String[] args) {
        Singly drinksSingly = new Singly();
        drinksSingly.addDrink("Tea", 5000);
        drinksSingly.addDrink("Coffee", 7000);
        drinksSingly.addDrink("Juice", 8000);
        System.out.println("Singly Linked List:");
        drinksSingly.printDrinks();


        Doubly drinksDoubly = new Doubly();
        drinksDoubly.addDrink("Tea", 5000);
        drinksDoubly.addDrink("Coffee", 7000);
        drinksDoubly.addDrink("Juice", 8000);

        System.out.println("\nDoubly Linked List (Forward):");
        drinksDoubly.printDrinksForward();

        System.out.println("Doubly Linked List (Backward):");
        drinksDoubly.printDrinksBackward();


        Circular drinksCircular = new Circular();
        drinksCircular.addDrink("Tea", 5000);
        drinksCircular.addDrink("Coffee", 7000);
        drinksCircular.addDrink("Juice", 8000);

        System.out.println("\nCircular Linked List:");
        drinksCircular.printDrinks();

        System.out.println("\nCircular Linked List Double Round (start second round from Coffee):");
        drinksCircular.printDoubleRoundStartFrom("Coffee");


        StackList drinksStack = new StackList();
        drinksStack.push("Tea", 5000);
        drinksStack.push("Coffee", 7000);
        drinksStack.push("Juice", 8000);

        System.out.println("\nStack (LIFO):");
        drinksStack.printStack();


        QueueList drinksQueue = new QueueList();
        drinksQueue.enqueue("Tea", 5000);
        drinksQueue.enqueue("Coffee", 7000);
        drinksQueue.enqueue("Juice", 8000);

        System.out.println("\nQueue (FIFO):");
        drinksQueue.printQueue();
    }
}

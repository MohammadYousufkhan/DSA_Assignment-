public class Main {
    public static void main(String[] args) {

        Stack s = new Stack();

        System.out.println("Test 1: Empty Stack");
        System.out.println("isEmpty: " + s.isEmpty());
        System.out.println("Size: " + s.size());
        System.out.println("Peek: " + s.peek());
        s.display();

        System.out.println("\nTest 2: Push Elements");
        s.push(10);
        s.push(20);
        s.push(30);
        s.display();

        System.out.println("\nTest 3: Peek");
        System.out.println("Top: " + s.peek());

        System.out.println("\nTest 4: Size");
        System.out.println("Size: " + s.size());

        System.out.println("\nTest 5: Pop");
        System.out.println("Removed: " + s.pop());
        s.display();

        System.out.println("\nTest 6: Pop All");
        System.out.println("Removed: " + s.pop());
        System.out.println("Removed: " + s.pop());

        System.out.println("\nTest 7: Underflow");
        System.out.println("Removed: " + s.pop());

        System.out.println("\nTest 8: Final State");
        System.out.println("isEmpty: " + s.isEmpty());
        System.out.println("Size: " + s.size());
        s.display();

    }
}
